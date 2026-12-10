package com.sabordacasa.restaurante.model;

//Caixa

import java.math.BigDecimal;

public class Cashier extends Employee{

    //Constructor

    public Cashier(int id, String name) {
        super(id, name);
    }

    //Methods

    public void receivePayment (Cashier cashier, Payment payment, BigDecimal amountPaid){
        requireActive();
        if (payment == null){
            throw new IllegalArgumentException("The payment cannot be null.");
        }
        if (payment.getCashier() != this){
            throw new IllegalArgumentException("The payment cashier is not the same.");
        }
        payment.registerPayment(cashier, amountPaid);
    }

    public void applyDiscount(Cashier cashier, Service service, BigDecimal discount){
        requireActive();
        if (cashier != this){
            throw new IllegalArgumentException("The cashier is not the same.");
        }
        service.applyDiscount(discount);
    }

}
