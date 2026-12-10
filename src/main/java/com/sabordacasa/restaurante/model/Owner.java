package com.sabordacasa.restaurante.model;

//Proprietário

import java.math.BigDecimal;

public class Owner extends Employee{

    public Owner(int id, String name) {
        super(id, name);
    }

    //Methods

    public void applyDiscount(Owner owner, Service service, BigDecimal discount){
        requireActive();
        if (owner != this){
            throw new IllegalArgumentException("The cashier is not the same.");
        }
        service.applyDiscount(discount);
    }

    public void cancelOrderItem (OrderItem orderItem){
        requireActive();
        orderItem.cancelOderItem(this);
    }

}
