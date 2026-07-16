package com.code.task.service;

import com.code.task.dtos.ProductRequestDto;
import com.code.task.dtos.ProductResponseDto;
import com.code.task.entity.ProductEntity;
import com.code.task.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    private static final Logger logger= LoggerFactory.getLogger(ProductService.class);

    //add a product
    @CacheEvict(value = "products",allEntries = true)
    public ProductResponseDto addProduct(ProductRequestDto productRequestDto){

        //map user data into entity object
        ProductEntity productEntity=new ProductEntity();

        productEntity.setProductName(productRequestDto.getProductName());
        productEntity.setProductPrice(productRequestDto.getProductPrice());
        productEntity.setAppliedOn(LocalDateTime.now());
        productEntity.setAvlQuantity(productRequestDto.getAvlQuantity());

        productRepository.save(productEntity);

        logger.info("Product Added Successfully");

        //return necessary data to the user
        return new ProductResponseDto(productRequestDto.getProductName(),productRequestDto.getProductPrice(),LocalDateTime.now(), productRequestDto.getAvlQuantity());

    }

    //get products
    @Cacheable(value = "products")
    public List<ProductResponseDto> getAllProducts(){

        List<ProductEntity> products = productRepository.findAll();
        if(products.isEmpty()){
            logger.warn("Products is empty");
            throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not available");
        }
        logger.info("Products return from database");
        //map entity data to the products response object as List
        return products.stream().map(p->{
            ProductResponseDto response=new ProductResponseDto(p.getProductName(),p.getProductPrice(),p.getAppliedOn(),p.getAvlQuantity());
            return response;
        }).toList();
    }
    //get specific products by name
    @Cacheable(value = "products",key = "#productName")
    public ProductResponseDto getProductByName(String productName){
        ProductEntity product = productRepository.findByProductName(productName);
        ProductResponseDto responseDto=new ProductResponseDto(product.getProductName(),product.getProductPrice(),product.getAppliedOn(),product.getAvlQuantity());
        logger.info("Product return from database");
        return responseDto;
    }
}
