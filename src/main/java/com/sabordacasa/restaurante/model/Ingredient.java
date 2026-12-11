package com.sabordacasa.restaurante.model;

//Ingrediente

import java.math.BigDecimal;

public class Ingredient {

    private final int id;
    private String name;
    private Boolean perishable;
    private BigDecimal price;
    private int quantity;
    private int minimumQuantity;
    private boolean lowStock;

    //Constructor

    public Ingredient(int id, String name, Boolean perishable, BigDecimal price, int quantity, int minimumQuantity) {
        this.id = id;
        this.name = name;
        this.perishable = perishable;
        this.price = price;
        setQuantity(quantity);
        setMinimumQuantity(minimumQuantity);
        if (quantity >= minimumQuantity){
            lowStock = true;
        }
    }

    //Getters and setters

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getPerishable() {
        return perishable;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw  new IllegalArgumentException("Quantity cannot be zero or negative");
        }
        this.quantity = quantity;
    }

    public int getMinimumQuantity() {
        return minimumQuantity;
    }

    public void setMinimumQuantity(int minimumQuantity) {
        if (minimumQuantity <= 10) {
            throw  new IllegalArgumentException("Minimum quantity cannot be less than 10");
        }
    }

    //Methods

    public void removeQuantity(int quantity) {
        if (quantity <= 0) {
            throw  new IllegalArgumentException("Quantity cannot be zero or negative");
        }
        if (quantity > this.quantity) {
            throw  new IllegalArgumentException("Insufficient stock");
        }
        this.quantity -= quantity;
    }

}
