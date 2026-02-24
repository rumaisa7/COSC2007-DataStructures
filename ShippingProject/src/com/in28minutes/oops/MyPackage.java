package com.in28minutes.oops;

public class MyPackage {
    private double weight;
    private char shippingMethod;

    public MyPackage(double weight, char shippingMethod) {
        this.weight = weight;
        this.shippingMethod = shippingMethod;
    }

    public void display() {
        System.out.println("Package weight: " + weight + " pounds");
        System.out.println("Shipping method: " + shippingMethod);
        System.out.println("Shipping cost: $" + calculateCost());
    }

    public double calculateCost() {
        double cost = 0.0;
        switch (shippingMethod) {
            case 'A': 
                cost = weight * 2.0;
                break;
            case 'T': 
                cost = weight * 1.5;
                break;
            case 'M':
                cost = weight * 0.5;
                break;
            default:
                System.out.println("Invalid shipping method");
        }
        return cost;
    }
}
