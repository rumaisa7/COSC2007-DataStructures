package com.in28minutes.firstjavaproject;

import java.util.Date;

public class TestProgram {
    public static void main(String[] args) {
        Car car1 = new Car("Red", new Date(), "ModelX", 120);
        Car car2 = new Car("Blue", new Date(), "ModelY", 100);
        Car car3 = new Car("Green", new Date(), "ModelX", 130);

        System.out.println("Car 1 Details:");
        System.out.println("Color: " + car1.getColor());
        System.out.println("Model: " + car1.getModel());
        System.out.println("Speed: " + car1.getSpeed());
        System.out.println("Date Made: " + car1.getDateMade());
        
        car1.steer();
        System.out.println("How to drive car 1: " + car1.howToDrive());

        System.out.println("\nAre car1 and car3 equal? " + car1.equals(car3));

        System.out.println("\nComparing car1 and car2 by speed: " + car1.compareTo(car2));
        System.out.println("Comparing car2 and car3 by speed: " + car2.compareTo(car3)); 
    }
}
