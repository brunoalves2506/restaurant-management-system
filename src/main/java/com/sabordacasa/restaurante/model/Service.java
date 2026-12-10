package com.sabordacasa.restaurante.model;

import java.math.RoundingMode;
import java.sql.Array;
import java.time.LocalDateTime;
import java.math.BigDecimal;

//Atendimento

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Service {

    private final int id;
    private LocalDateTime openingDate;
    private LocalDateTime closingDate;
    private boolean chargeAFee;
    private BigDecimal serviceTax;
    private BigDecimal discount = BigDecimal.ZERO;
    private Waiter waiter;
    private Table table;
    private List<Order> orders = new ArrayList<>();
    private List<Table> tables = new ArrayList<>();
    private boolean closureRequested;
    private boolean closed;

    //Constructor

    public Service(int id, Waiter waiter, Table table) {
        this.id = id;
        this.openingDate = LocalDateTime.now();
        this.serviceTax = new BigDecimal("0.10");
        this.chargeAFee = true;
        this.waiter = waiter;
        if (table.getStatus() != Table.TableStatus.OCCUPIED){
            throw new IllegalStateException("The table must to be Occupied.");
        }
        this.table = table;
    }

    //Getters and setters

    public int getId() {
        return id;
    }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public LocalDateTime getClosingDate() {
        return closingDate;
    }

    private void setClosingDate(){
        if (closed){
            throw new IllegalStateException("The attendance is already closed.");
        }
        this.closingDate = LocalDateTime.now();
    }

    public boolean isChargeAFee() {
        return chargeAFee;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        if (closed){
            throw new IllegalStateException("The attendance is already closed.");
        }
        if (closureRequested){
            throw new IllegalStateException("This service already is closure requested.");
        }
        if (discount == null
                || discount.compareTo(BigDecimal.ZERO) < 0
                || discount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("The discount must be between 0.0 and 1.0.");
        }
        this.discount = discount;
    }

    //Methods

    public void jointTable (Table tableX){
        if (!tableX.isOccupied()){
            throw new IllegalStateException("The table must to be occupied to joint.");
        }
        tableX.markJointed();
        tables.add(tableX);
    }

    public void separateTable (Table tableX){
        if (!tables.contains(tableX) || tableX == null){
            throw new IllegalStateException("The table is not jointed at this service.");
        }
        tableX.release();
        tables.remove(tableX);
    }

    public void separateAllTables(){
        for (Table t : tables){
            t.release();
        }
        tables.clear();
    }

    public void addOrder(Order order){
        if (closureRequested){
            throw new IllegalStateException("This service already is closure requested.");
        }
        if (order == null){
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (closed){
            throw new IllegalStateException("The attendance is already closed.");
        }
        orders.add(order);
        System.out.println("Order has been added.");
    }

    public BigDecimal getTotalPrice(){
        BigDecimal serviceTotalPrice = BigDecimal.ZERO;
        for (Order o : orders){
            serviceTotalPrice = serviceTotalPrice.add(o.getTotalPrice());
        }
        return serviceTotalPrice;
    }

    public BigDecimal calculateServiceTax(){
        if (!chargeAFee){
            return BigDecimal.ZERO;
        }
        return getTotalPrice().multiply(serviceTax);
    }

    public void removeFee(){
        if (closed){
            throw new IllegalStateException("The attendance is already closed.");
        }
        if (closureRequested){
            throw new IllegalStateException("This service already is closure requested.");
        }
        if (!chargeAFee){
            throw new IllegalStateException("The charge already removed.");
        }
        chargeAFee = false;
    }

    public void returnFee(){
        if (closed){
            throw new IllegalStateException("The attendance is already closed.");
        }
        if (closureRequested){
            throw new IllegalStateException("This service already is closure requested.");
        }
        if (chargeAFee){
            throw new IllegalStateException("The charge already being charged.");
        }
        chargeAFee = true;
    }

    public void applyDiscount(BigDecimal discount){
        if (closed){
            throw new IllegalStateException("The attendance is already closed.");
        }
        if (closureRequested){
            throw new IllegalStateException("This service already is closure requested.");
        }
        if (discount == null){
            throw new IllegalArgumentException("Discount cannot be null");
        }
        if (discount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("The discount must to be greater than zero.");
        }
        setDiscount(discount);
    }

    public BigDecimal calculateTotal(){
        if (!closureRequested){
            throw new IllegalStateException("The closure is not requested.");
        }
        BigDecimal discountValue = getTotalPrice().multiply(this.discount);
        BigDecimal total = getTotalPrice().subtract(discountValue).add(calculateServiceTax());
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public List<BigDecimal> splitOrder(int parts) {
        if (closed){
            throw new IllegalStateException("The attendance is already closed.");
        }
        if (!closureRequested) {
            throw new IllegalStateException("The closure is not requested.");
        }
        if (parts <= 0) {
            throw new IllegalArgumentException("The parts must be greater than zero.");
        }
        BigDecimal total = calculateTotal();
        BigDecimal share = total.divide(BigDecimal.valueOf(parts), 2, RoundingMode.DOWN);
        BigDecimal remainder = total.subtract(share.multiply(BigDecimal.valueOf(parts)));

        List<BigDecimal> shares = new ArrayList<>();
        for (int i = 0; i < parts; i++) {
            shares.add(share);
        }
        shares.set(0, share.add(remainder));
        return shares;
    }

    public void requestClosure(){
        if (closed){
            throw new IllegalStateException("The attendance is already closed.");
        }
        if (closureRequested){
            throw new IllegalStateException("The closure is already requested.");
        }
        closureRequested = true;
    }

    void closeService(){
        if (!closureRequested){
            throw new IllegalStateException("The closure is not requested.");
        }
        if (closed){
            throw new IllegalStateException("The Service is already closed.");
        }
        this.closed = true;
        setClosingDate();
    }

    @Override
    public String toString() {
        return "Service{" +
                ", openingDate=" + openingDate +
                ", waiter=" + waiter.getName() +
                ", table=" + table.getNumber() +
                ", closureRequested=" + closureRequested +
                ", closed=" + closed +
                '}';
    }

}
