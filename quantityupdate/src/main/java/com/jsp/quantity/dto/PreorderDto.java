package com.jsp.quantity.dto;

public class PreorderDto {

    private long id;
    private int quantity;

    public PreorderDto() {
    }

    public PreorderDto(long id, int quantity) {
        this.id = id;
        this.quantity = quantity;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}