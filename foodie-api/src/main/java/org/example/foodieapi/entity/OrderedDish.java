package org.example.foodieapi.entity;

import jakarta.persistence.Entity;
/*
    id: number;
    name: string;
    price: number;
    quantity: number;
 */
@Entity
public class OrderedDish extends IdClass{
    private String name;
    private double price;
    private int quantity;
    public OrderedDish() {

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
