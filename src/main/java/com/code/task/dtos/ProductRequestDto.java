package com.code.task.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class ProductRequestDto {
    @NotBlank(message = "Product name cannot be empty")
    private String productName;
    @NotNull(message = "price cannot be empty")
    @Min(value = 200,message = "Product must be above 200")
    @Max(value = 2000,message = "Price is too exceeds")
    private Double productPrice;
    @NotNull(message = "Quantity cannot be empty")
    @Min(value = 1, message = "Quantity must be at least 1")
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


}
