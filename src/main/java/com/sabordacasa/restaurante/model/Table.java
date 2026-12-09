package com.sabordacasa.restaurante.model;

//Mesa

public class Table {

    public enum TableStatus {
        FREE,
        OCCUPIED,
        JOINT,
        OUT_OF_USE
    }

    public enum Area {
        SALON,
        BALCONY,
        BOTTOM
    }

    private final int id;
    private int number;
    private int accents;
    private Area area;
    private TableStatus status;

    //Constructor

    public Table (int id, int number, int accents, Area area){
        this.id = id;
        this.number = number;
        this.accents = accents;
        this.area = area;
        this.status = TableStatus.FREE;
    }

    //Getters and setters

    public int getId() {
        return id;
    }

    public TableStatus getStatus() {
        return status;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        if (area == this.area){
            throw new IllegalArgumentException("This table already allocated in " + this.area);
        }
        this.area = area;
    }

    public int getAccents() {
        return accents;
    }

    public void setAccents(int accents) {
        if (accents <= 0){
            throw  new IllegalArgumentException("accents can't be less than zero");
        }
        if (this.accents == accents){
            throw new IllegalArgumentException("This table already heave " + this.accents + " accents.");
        }
        this.accents = accents;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        if (number <= 0){
            throw  new IllegalArgumentException("number can't be less than zero");
        }
        if (this.number == number){
            throw new IllegalArgumentException("This table already is the number " + this.number);
        }
        this.number = number;
    }

    //Methods

    public boolean isFree(){
        return status == TableStatus.FREE;
    }

    public boolean isOccupied(){
        return status == TableStatus.OCCUPIED;
    }

    public boolean isJointed(){
        return status == TableStatus.JOINT;
    }

    public boolean isOutOfUse(){
        return status == TableStatus.OUT_OF_USE;
    }

    public void release(){
        if (status != TableStatus.OCCUPIED && status != TableStatus.JOINT){
            throw  new IllegalStateException("The table must to be occupied to release.");
        }
        this.status = TableStatus.FREE;
    }

    public void markOccupied(){
        if (!isFree()){
            throw  new IllegalStateException("The table must to be free.");
        }
        this.status = TableStatus.OCCUPIED;
    }

    public void markJointed(){
        if (status != TableStatus.OCCUPIED){
            throw  new IllegalStateException("The table must to be Occupied to joint.");
        }
        this.status = TableStatus.JOINT;
    }

    public void markOutOfUse(){
        if (status == TableStatus.OCCUPIED || status == TableStatus.JOINT){
            throw  new IllegalStateException("The table must to be free to mark out of use.");
        }
        if (status == TableStatus.OUT_OF_USE){
            throw new IllegalStateException("The table already marked out of use.");
        }
        this.status = TableStatus.OUT_OF_USE;
    }

    public void returnToUse(){
        if (status != TableStatus.OUT_OF_USE){
            throw  new IllegalStateException("The table " + this.number  + " is not Out of Use.");
        }
        this.status = TableStatus.FREE;
    }

    public boolean acceptOrder(){
        return status == TableStatus.OCCUPIED || status == TableStatus.JOINT;
    }

    @Override
    public String toString() {
        return "Table{" +
                ", number=" + number +
                ", accents=" + accents +
                ", area=" + area +
                ", status=" + status +
                '}';
    }

}
