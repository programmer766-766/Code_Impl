package com.code.task.service;

import com.code.task.entity.ProductEntity;
import com.code.task.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class LockingService {

    @Autowired
    private ProductRepository productRepository;

    @CacheEvict(value = "products",allEntries = true)
   public String storeProduct(){

        ProductEntity prod1=new ProductEntity(1,"Phone",1);
        ProductEntity prod2=new ProductEntity(2,"Laptop",3);

        productRepository.saveAll(List.of(prod1,prod2));

        return "Product saved";
   }

    public synchronized String bookProduct(int productId){
        try {
            ProductEntity product =productRepository.findById(productId).get();
            if(product.getAvlQuantity()<1){
                return Thread.currentThread().getName()+" Product Sold";
            }
            product.setAvlQuantity(product.getAvlQuantity() - 1);
            return Thread.currentThread().getName()+" Booking completed";
        }
        catch(IndexOutOfBoundsException e){
            return e.getMessage();
        }
    }

    public String multiBooking(int productId){

      Thread t1=new Thread(()->{
          System.out.println(bookProduct(productId));
      });

        Thread t2=new Thread(()->{
            System.out.println(bookProduct(productId));
        });

        Thread t3=new Thread(()->{
            System.out.println(bookProduct(productId));
        });

        t1.start();
        t2.start();
        t3.start();



        return "Booking completed";
    }

    public String safeBooking(int productId){
        Thread t1 = new Thread(() -> {
            System.out.println(bookProduct(productId));
        });

        Thread t2 = new Thread(() -> {
            System.out.println(bookProduct(productId));
        });

        Thread t3 = new Thread(() -> {
            System.out.println(bookProduct(productId));
        });

        t1.start();
        t2.start();
        t3.start();

        return "Booking completed";
    }
    @Autowired
    private CacheManager cacheManager;
    private final static Logger logger=LoggerFactory.getLogger(LockingService.class);

    @Cacheable(value = "products")
    public List<ProductEntity> getAllProducts() {
        logger.info("Fetching From Database");
        List<ProductEntity> products = productRepository.findAll();
        if(products.isEmpty()){
            logger.warn("No Products Available");
        }
        return products;
    }

    @Caching(
            put = {
                    @CachePut(value = "products",key = "#productId")
            },
            evict = {
                    @CacheEvict(value = "products",allEntries = true)
            }
    )
    @Transactional
    public String updateProduct(int productId,int updateQuantity){
        ProductEntity productEntity = productRepository.findById(productId).get();
        productEntity.setAvlQuantity(productEntity.getAvlQuantity()+updateQuantity);
        logger.info("Updation completed");
        return "Product Updated";
    }
    @Cacheable  (value = "products",key = "#productId")
    public ProductEntity getProductById(int productId){
        System.out.println("Fetch from db");
        return productRepository.findById(productId).orElseThrow();
    }
}


