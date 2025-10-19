package com.sensi.waterman;

public class Counter {
    private String number;
    private String owner;
    private String consumation;
    private String location;

    public Counter(String number, String owner, String consumation) {
        this.number = number;
        this.owner = owner;
        this.consumation = consumation;

    }
    public Counter(String number, String owner, String consumation, String location) {
        this.number = number;
        this.owner = owner;
        this.consumation = consumation;
        this.location = location;

    }

    public String getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public String getConsumation() {
        return consumation;
    }

    public String getLocation(){
        return location;
    }

}
