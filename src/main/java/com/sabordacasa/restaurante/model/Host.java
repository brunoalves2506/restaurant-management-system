package com.sabordacasa.restaurante.model;

//Maitre

public class Host extends Employee{

    public Host(int id, String name) {
        super(id, name);
    }

    //Methods

    public void allocateClients(Table table){
        requireActive();
        if (!table.isFree()){
            throw new IllegalStateException("Only able to allocate clients on a free table.");
        }
        table.markOccupied();
    }

    @Override
    public String toString() {
        return "Maitre " + this.getName();
    }

}
