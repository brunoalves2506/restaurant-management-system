package com.sabordacasa.restaurante.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//Pedido

public class Order {

    private final int id;
    private Waiter waiter;
    private final List<OrderItem> orderItens = new ArrayList<>();
    private LocalDateTime dateTime;
    private boolean sendToKitchen;

    //Constructor

    public Order(int id, Waiter waiter) {
        this.id = id;
        setWaiter(waiter);
        this.dateTime = LocalDateTime.now();
    }

    //Getters and setters

    public int getId() {
        return id;
    }

    public Waiter getWaiter(){
        return waiter;
    }

    public void setWaiter(Waiter waiter){
        if (waiter == null){
            throw new IllegalArgumentException("Waiter cannot be null");
        }
        this.waiter = waiter;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public boolean isSendToKitchen() {
        return sendToKitchen;
    }

    //Methods

    public void sendToKitchen(){
        if (orderItens.isEmpty()){
            throw new IllegalArgumentException("Order cannot be empty");
        }
        if (sendToKitchen){
            throw new IllegalArgumentException("Order" + id + "was already sent");
        }
        for (OrderItem o : orderItens) {
            if (o.getItemStatus() != OrderItem.ItemStatus.PENDING) {
                throw new IllegalStateException("The item " + o.getId() + " is not pending");
            }
        }
        for (OrderItem o : orderItens){
            o.markSent();
            o.getMenuItem().consumeIngredients(o.getQuantity());
        }
        this.sendToKitchen = true;
    }

    public void addItem(OrderItem item) {
        if (orderItens.contains(item)){
            throw new IllegalArgumentException("The item " + item.getId() + " already exists");
        }
        if (this.sendToKitchen == true){
            throw new IllegalStateException("Order" + id + "was already sent");
        }
        if (item== null){
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (item.getItemStatus() == OrderItem.ItemStatus.FINISHED){
            throw new IllegalArgumentException("Item is already finished");
        }
        if (item.getItemStatus() == OrderItem.ItemStatus.CANCELED){
            throw new IllegalArgumentException("Item is already cancelled");
        }
        if (item.getItemStatus() == OrderItem.ItemStatus.SENT){
            throw new IllegalArgumentException("Item is already sent");
        }
        orderItens.add(item);
    }

    public void removeCanceledItem(){
        orderItens.removeIf(item -> item.getItemStatus() == OrderItem.ItemStatus.CANCELED);
    }

    public BigDecimal getTotalPrice(){
        BigDecimal orderTotalPrice = BigDecimal.ZERO;
        for (OrderItem o : orderItens){
            orderTotalPrice = orderTotalPrice.add(o.getTotalPrice());
        }
        return orderTotalPrice.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return "Order{" +
                ", waiter=" + waiter.getName() +
                ", orderItens=" + orderItens +
                ", dateTime=" + dateTime +
                ", sendToKitchen=" + sendToKitchen +
                '}';
    }
}
