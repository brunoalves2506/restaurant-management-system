package com.sabordacasa.restaurante.model;

//Proprietário

import java.math.BigDecimal;

public class Owner extends Employee{

    public Owner(int id, String name) {
        super(id, name);
    }

    //Methods

    public void applyDiscount(Service service, BigDecimal discount){
        requireActive();
        service.applyDiscount(discount);
    }

    public void cancelOrderItem (OrderItem orderItem){
        requireActive();
        orderItem.cancelOderItem(this);
    }

}
