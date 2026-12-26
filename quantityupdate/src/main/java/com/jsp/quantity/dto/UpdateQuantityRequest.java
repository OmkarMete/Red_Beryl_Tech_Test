package com.jsp.quantity.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

public class UpdateQuantityRequest {

    @Min(1)
    @Max(10)
    private int quantity;

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }    
}