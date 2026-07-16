package com.code.task.controller;

import com.code.task.dtos.ProductRequestDto;
import com.code.task.dtos.ProductResponseDto;
import com.code.task.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prod")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add-prod")
    public ResponseEntity<ProductResponseDto> addProductDto(@Valid@RequestBody ProductRequestDto requestDto){
        return ResponseEntity.status(201).body(productService.addProduct(requestDto));
    }

    @GetMapping("/listed")
    public ResponseEntity<List<ProductResponseDto>> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/prod/name")
    public ResponseEntity<ProductResponseDto> getProductByName(@RequestParam String productName){
        return ResponseEntity.ok(productService.getProductByName(productName));
    }

}
