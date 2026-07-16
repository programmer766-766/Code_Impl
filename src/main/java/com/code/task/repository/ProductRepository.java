package com.code.task.repository;

import com.code.task.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductEntity,Integer> {
    ProductEntity findByProductName(String productName);
}
