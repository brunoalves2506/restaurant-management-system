package com.sabordacasa.restaurante.model;

//Quantidade de ingrediente

public class RecipeItem {

    private final int id;
    private Ingredient ingredient;
    private int quantity;

    //Constructor

    public RecipeItem(int id, Ingredient ingredient, int quantity) {
        if (ingredient == null) {
            throw new IllegalArgumentException("Ingredient cannot be null");
        }
        this.id = id;
        this.ingredient = ingredient;
        this.quantity = quantity;
    }

    //Getters and setters

    public int getId() {
        return id;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public int getQuantity() {
        return quantity;
    }
    public int getIngredientStock(){
        return ingredient.getQuantity();
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0){
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        this.quantity = quantity;
    }

}
