package com.in28minutes.firstjavaproject;

import java.util.Date;

public class Car extends Vehicle implements Drivable, Comparable<Car> {
    private String model;
    private int speed;

    public Car(String color, Date dateMade, String model, int speed) {
        super(color, dateMade);
        this.model = model;
        this.speed = speed;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

	
	@Override
	public boolean equals(Object obj) {
        if (this == obj) {
			return true;
		}
        if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
        Car car = (Car) obj;
        return model.equals(car.model); 
    }

	
	@Override
	public void steer() {
        System.out.println("Turn steering wheel.");
    }
	
	@Override
	public String howToDrive() {
        return "Step on gas pedal.";
    }
	
	@Override
	public int compareTo(Car otherCar) {
        return Integer.compare(this.speed, otherCar.getSpeed());
    }
}

