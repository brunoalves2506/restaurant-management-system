package com.sabordacasa.restaurante.model;

//Garçom

public class Waiter extends Employee{

    //Constructor

    public Waiter(int id, String name) {
        super(id, name);
    }

    //Methods

    public void submitOrder(Order order){
        order.sendToKitchen();
    }

    public void requestClosure(Service service){
        service.requestClosure();
    }

}
