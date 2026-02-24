package com.in28minutes.oops;

class Package {
    private double weight;
    private char shippingMethod;
    protected double shippingCost;

    // Constructor for Package class
    public Package(double weight, char shippingMethod) {
        this.weight = weight;
        this.shippingMethod = shippingMethod;
        calculateCost(); // Call to calculate shipping cost
    }

    // Method to calculate shipping cost (private)
    private void calculateCost() {
        if (shippingMethod == 'A') {
            if (weight >= 1 && weight <= 8) {
                shippingCost = 2.00;
            } else if (weight >= 9 && weight <= 16) {
                shippingCost = 3.00;
            } else {
                shippingCost = 4.50;
            }
        } else if (shippingMethod == 'T') {
            if (weight >= 1 && weight <= 8) {
                shippingCost = 1.50;
            } else if (weight >= 9 && weight <= 16) {
                shippingCost = 2.35;
            } else {
                shippingCost = 3.25;
            }
        } else if (shippingMethod == 'M') {
            if (weight >= 1 && weight <= 8) {
                shippingCost = 0.50;
            } else if (weight >= 9 && weight <= 16) {
                shippingCost = 1.50;
            } else {
                shippingCost = 2.15;
            }
        } else {
            System.out.println("Invalid shipping method");
        }
    }

    // Method to display the package details
    public void display() {
        System.out.println("Package Weight: " + weight + " ounces");
        System.out.println("Shipping Method: " + shippingMethod);
        System.out.println("Shipping Cost: $" + shippingCost);
    }
}


