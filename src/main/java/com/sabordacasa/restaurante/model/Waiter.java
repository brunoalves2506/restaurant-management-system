package com.sabordacasa.restaurante.model;

//Garçom

public class Waiter extends Employee{

    //Constructor

    public Waiter(int id, String name) {
        super(id, name);
    }

    //Methods

    public void submitOrder(Order order){
        if (order == null){
            throw new IllegalArgumentException("Order cannot be null");
        }
        order.sendToKitchen();
    }

    public void requestClosure(Service service){
        if (service == null){
            throw new IllegalArgumentException("Service cannot be null");
        }
        service.requestClosure();
    }

}
