package com.sabordacasa.restaurante.model;

//Caixa

import java.math.BigDecimal;

public class Cashier extends Employee{

    //Constructor

    public Cashier(int id, String name) {
        super(id, name);
    }

    //Methods

    public void receivePayment (Payment payment, BigDecimal amountPaid){
        requireActive();
        if (payment == null){
            throw new IllegalArgumentException("The payment cannot be null.");
        }
        payment.registerPayment(this, amountPaid);
    }

    public void applyDiscount(Service service, BigDecimal discount){
        requireActive();
        service.applyDiscount(discount);
    }

}
