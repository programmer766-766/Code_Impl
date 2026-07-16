package com.code.task.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class ProductEntity {
    @Id
    @GeneratedValue
    private Integer productId;
    private String productName;
    private Double productPrice;
    private Integer avlQuantity;
    private LocalDateTime appliedOn;

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }

    public LocalDateTime getAppliedOn() {
        return appliedOn;
    }

    public void setAppliedOn(LocalDateTime appliedOn) {
        this.appliedOn = appliedOn;
    }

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
