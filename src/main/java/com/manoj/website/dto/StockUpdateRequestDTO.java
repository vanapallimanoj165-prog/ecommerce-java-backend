package com.manoj.website.dto;

public class StockUpdateRequestDTO {
    private Integer firstId;
    private Integer firstQuantity;
    private Integer secondId;
    private Integer secondQuantity;

    public Integer getFirstId() {
        return firstId;
    }

    public void setFirstId(Integer firstId) {
        this.firstId = firstId;
    }

    public Integer getFirstQuantity() {
        return firstQuantity;
    }

    public void setFirstQuantity(Integer firstQuantity) {
        this.firstQuantity = firstQuantity;
    }

    public Integer getSecondId() {
        return secondId;
    }

    public void setSecondId(Integer secondId) {
        this.secondId = secondId;
    }

    public Integer getSecondQuantity() {
        return secondQuantity;
    }

    public void setSecondQuantity(Integer secondQuantity) {
        this.secondQuantity = secondQuantity;
    }
}
