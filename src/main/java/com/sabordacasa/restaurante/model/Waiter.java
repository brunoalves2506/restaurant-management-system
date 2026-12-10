package com.sabordacasa.restaurante.model;

//Garçom

public class Waiter extends Employee{

    //Constructor

    public Waiter(int id, String name) {
        super(id, name);
    }

    //Methods

    public void submitOrder(Order order){
        requireActive();
        if (order == null){
            throw new IllegalArgumentException("Order cannot be null.");
        }
        if (order.getWaiter() != this){
            throw new IllegalArgumentException("This is not te waiter of the order.");
        }
        order.sendToKitchen();
    }

    public void requestClosure(Service service){
        requireActive();
        if (service == null){
            throw new IllegalArgumentException("Service cannot be nul.");
        }
        service.requestClosure();
    }

}
