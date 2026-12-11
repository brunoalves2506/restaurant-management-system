package com.sabordacasa.restaurante.model;

//Item do pedido

import java.math.BigDecimal;
import com.sabordacasa.restaurante.model.MenuItem;

public class OrderItem {

    public enum SideDish{
        FRENCH_FRIES,
        SALAD
    }

    public enum ItemStatus{
        PENDING,
        FINISHED,
        CANCELED,
        SENT
    }

    private final int id;
    private final MenuItem menuItem;
    private int quantity;
    private String annotation;
    private SideDish sideDish;
    private BigDecimal unitPrice;
    private ItemStatus itemStatus;

    //Constructor


    public OrderItem(int id, MenuItem menuItem, int quantity, String annotation, SideDish sideDish) {
        this.id = id;
        if (!menuItem.availableToday()){
            throw new IllegalStateException("menuItem is not available today");
        }
        menuItem.consumeIngredients(quantity);
        this.menuItem = menuItem;
        setQuantity(quantity);
        this.annotation = annotation;
        this.sideDish = sideDish;
        this.unitPrice = menuItem.getPrice();
        this.itemStatus = ItemStatus.PENDING;
    }

    //Getters and setters

    public int getId() {
        return id;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0){
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        this.quantity = quantity;
    }

    public String getAnnotation() {
        return annotation;
    }

    public SideDish getSideDish() {
        return sideDish;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public ItemStatus getItemStatus() {
        return itemStatus;
    }

    //Methods

    void cancelOderItem(Owner owner){
        if (owner == null){
            throw new IllegalStateException("Owner cannot be null");
        }
        if (this.itemStatus == ItemStatus.FINISHED){
            throw new IllegalStateException("Cannot cancel an order after finished");
        }
        if (this.itemStatus == ItemStatus.CANCELED){
            throw new IllegalStateException("This Order Item already cancelled.");
        }
        this.itemStatus = ItemStatus.CANCELED;
    }

    void markSent(){
        if (itemStatus == ItemStatus.CANCELED) {
            throw new IllegalStateException("Item " + id + " was canceled");
        }
        if (itemStatus == ItemStatus.FINISHED) {
            throw new IllegalStateException("Item " + id + " is already finished");
        }
        if (itemStatus == ItemStatus.SENT) {
            throw new IllegalStateException("Item " + id + " already sent");
        }
        this.itemStatus = ItemStatus.SENT;
    }

    void markFinished() {
        if (itemStatus == ItemStatus.CANCELED) {
            throw new IllegalStateException("Item " + id + " was canceled");
        }
        if (itemStatus == ItemStatus.FINISHED) {
            throw new IllegalStateException("Item " + id + " is already finished");
        }
        if (itemStatus == ItemStatus.PENDING) {
            throw new IllegalStateException("Item " + id + " was pending");
        }
        this.itemStatus = ItemStatus.FINISHED;
    }

    public BigDecimal getTotalPrice(){
        if (itemStatus == ItemStatus.CANCELED){
            return BigDecimal.ZERO;
        }
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "id=" + id +
                ", menuItem=" + menuItem +
                ", quantity=" + quantity +
                ", annotation='" + annotation + '\'' +
                ", sideDish=" + sideDish +
                ", totalPrice=" + getTotalPrice() +
                ", itemStatus=" + itemStatus +
                '}';
    }

}

