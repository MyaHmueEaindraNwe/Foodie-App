package org.example.foodieapi.dto;

import org.example.foodieapi.entity.OrderedDish;

public class OrderedDishDto {

    private String name;
    private double price;
    private int quantity;
    public OrderedDishDto(){

    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
