package com.code.task.dtos;

import java.time.LocalDateTime;

public class ProductResponseDto {

    private String productName;

    private Double productPrice;

    private LocalDateTime addedDate;

    private Integer avlQuantity;

    public Integer getAvlQuantity() {
        return avlQuantity;
    }

    public void setAvlQuantity(Integer avlQuantity) {
        this.avlQuantity = avlQuantity;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }

    public LocalDateTime getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(LocalDateTime addedDate) {
        this.addedDate = addedDate;
    }

    public ProductResponseDto(String productName, Double productPrice, LocalDateTime addedDate,Integer avlQuantity) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.addedDate = addedDate;
        this.avlQuantity=avlQuantity;
    }
}
