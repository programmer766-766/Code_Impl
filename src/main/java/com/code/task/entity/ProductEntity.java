package com.code.task.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ProductEntity {
    @Id
    private Integer productId;
    private String productName;
    private Integer avlQuantity;

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getAvlQuantity() {
        return avlQuantity;
    }

    public void setAvlQuantity(Integer avlQuantity) {
        this.avlQuantity = avlQuantity;
    }

    public ProductEntity(Integer productId, String productName, Integer avlQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.avlQuantity = avlQuantity;
    }
    public ProductEntity(){}
}
