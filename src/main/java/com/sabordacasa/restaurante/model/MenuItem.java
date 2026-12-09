package com.sabordacasa.restaurante.model;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

//Item do Cardápio

public class MenuItem {

    public enum Category{
        APPETIZER,
        MAIN_COURSE,
        LUNCHBOX,
        DESSERT,
        DRINK
    }

    private final int id;
    private String name;
    private BigDecimal price;
    private Category category;
    private DayOfWeek restrictedDay;
    private boolean ingredientRunningOut;

    //Constructor

    public MenuItem(int id, String name, BigDecimal price, Category category, DayOfWeek restrictedDay){
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.restrictedDay = restrictedDay;
    }

    //Getters and setters

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public DayOfWeek getRestrictedDay() {
        return restrictedDay;
    }

    public void setRestrictedDay(DayOfWeek restrictedDay) {
        this.restrictedDay = restrictedDay;
    }

    public boolean isIngredientRunningOut() {
        return ingredientRunningOut;
    }

    //Methods

    public boolean availableToday(){
        if ((LocalDate.now().getDayOfWeek()).equals(this.restrictedDay) || this.restrictedDay == null){
            return true;
        }
        return false;
    }

    public void alterPice(BigDecimal newPrice){
        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price cannot be null or negative");
        }
        this.price = newPrice;
    }

    @Override
    public String toString() {
        return "MenuItem{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category=" + category +
                ", restrictedDay=" + restrictedDay +
                '}';
    }

}
