package com.code.task.controller;

import com.code.task.entity.ProductEntity;
import com.code.task.service.LockingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LockingController {
    @Autowired
    private LockingService lockingService;
    @GetMapping("/get")
    public List<ProductEntity> getProducts(){
        return lockingService.getAllProducts();
    }
    @GetMapping("/book/{productId}")
    public String bookProduct(@PathVariable int productId){
        return lockingService.multiBooking(productId);
    }

    @GetMapping("/store")
    public String addProduct(){
        return lockingService.storeProduct();
    }

    @GetMapping("/update/{productId}")
    public String  updateProduct(@PathVariable int productId, @RequestParam int quantity){
        return lockingService.updateProduct(productId, quantity);
    }

    @GetMapping("/get/{productId}")
    public ProductEntity getProductById(@PathVariable int productId){
        return lockingService.getProductById(productId);
    }
}
