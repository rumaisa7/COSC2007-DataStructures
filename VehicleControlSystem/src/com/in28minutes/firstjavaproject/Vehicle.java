package com.in28minutes.firstjavaproject;

import java.util.Date;

public abstract class Vehicle {
    private String color;
    private Date dateMade;

    public Vehicle(String color, Date dateMade) {
        this.color = color;
        this.dateMade = dateMade;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Date getDateMade() {
        return dateMade;
    }

    public void setDateMade(Date dateMade) {
        this.dateMade = dateMade;
    }

    public abstract void steer();
}

