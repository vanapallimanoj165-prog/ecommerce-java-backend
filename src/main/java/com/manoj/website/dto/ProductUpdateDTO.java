package com.manoj.website.dto;

import com.manoj.website.validation.ValidProductPrice;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ProductUpdateDTO {
    @Size(min = 2 ,max = 100,message = "product name must be between 2 and 100 characters")
    private String name;
    @ValidProductPrice
    private Double price;
    @Positive(message = "quantity must be positive")
    private Integer quantity;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
