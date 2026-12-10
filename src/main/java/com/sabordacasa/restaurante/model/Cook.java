package com.sabordacasa.restaurante.model;

//Cozinheiro

public class Cook extends Employee{

    public enum Function{
        CHEF,
        ASSISTANT,
        DISHWASHER
    }

    private Function function;

    //Constructor

    public Cook(int id, String nome, Function function) {
        super(id, nome);
        this.function = function;
    }

    //Getters and setters

    public Function getFunction() {
        return function;
    }

    //Methods

    public void notifyFinished(OrderItem orderItem){
        requireActive();
        if (orderItem.getItemStatus() == OrderItem.ItemStatus.FINISHED){
            throw new IllegalStateException("This order item already finished.");
        }
        if (orderItem.getItemStatus() == OrderItem.ItemStatus.CANCELED){
            throw new IllegalStateException("This order item is cancelled.");
        }
        if (orderItem.getItemStatus() == OrderItem.ItemStatus.PENDING){
            throw new IllegalStateException("The order must to be sent to finish.");
        }
        orderItem.markFinished();
    }

}
