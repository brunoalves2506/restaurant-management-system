package com.sabordacasa.restaurante.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//Pagamento

public class Payment {

    public enum PaymentMethod{
        CASH,
        DEBIT_CARD,
        CREDIT_CARD,
        PIX
    }

    private final int id;
    private Cashier cashier;
    private Service service;
    private BigDecimal value;
    private PaymentMethod paymentMethod;
    private LocalDateTime dateTime;
    private boolean paymentRealized;

    //Constructor

    public Payment(int id, Cashier cashier, Service service, PaymentMethod paymentMethod) {
        this.id = id;
        this.cashier = cashier;
        this.service = service;
        this.value = service.calculateTotal();
        this.paymentMethod = paymentMethod;
    }

    //Getters and setters

    public int getId() {
        return id;
    }

    public Cashier getCashier() {
        return cashier;
    }

    public Service getService() {
        return service;
    }

    public BigDecimal getValue() {
        return value;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    private void setDateTime(){
        this.dateTime = LocalDateTime.now();
    }

    public boolean isPaymentRealized() {
        return this.paymentRealized;
    }

    //Methods

    void registerPayment(Cashier cashier, BigDecimal amountPaid){
        if (cashier != this.cashier){
            throw new IllegalArgumentException("This cashier is not the author of this payment.");
        }
        if (paymentRealized){
            throw new IllegalStateException("The payment was already registered.");
        }
        if (amountPaid == null){
            throw new IllegalArgumentException("The amount paid cannot be null.");
        }
        if (amountPaid.compareTo(getValue()) < 0){
            throw new IllegalStateException("The amount paid is not sufficient.");
        }
        this.paymentRealized = true;
        service.closeService();
        setDateTime();
    }

    @Override
    public String toString() {
        return "Payment{" +
                ", cashier=" + cashier.getName() +
                ", service=" + service +
                ", value=" + value +
                ", paymentMethod=" + paymentMethod +
                ", dateTime=" + dateTime +
                ", paymentRealized=" + paymentRealized +
                '}';
    }
}
