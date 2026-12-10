package com.sabordacasa.restaurante.model;

//Superclasse Funcionário

public class Employee {

    private final int id;
    private String name;
    private boolean active;

    //Constructor

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
        this.active = true;
    }

    //Getters and Setters


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public void requireActive() {
        if (!active){
            throw new IllegalStateException("Employee is not active.");
        }
    }

    //Methods

    public void activate(){
        if (this.active){
            throw new IllegalStateException("Employee is already active");
        }
        active = true;
    }

    public void deactivate(){
        if (!this.active){
            throw new IllegalStateException("Employee already deactivated");
        }
        active = false;
    }

}
