package com.in28minutes.oops;

class InsuredPackage extends Package {
    private double insuranceCost;

    // Constructor for InsuredPackage class
    public InsuredPackage(double weight, char shippingMethod) {
        super(weight, shippingMethod); // Call the Package class constructor
        calculateInsurance(); // Method to calculate insurance cost
    }

    // Method to calculate insurance cost based on shipping cost
    private void calculateInsurance() {
        double shippingCost = super.shippingCost;

        if (shippingCost > 0 && shippingCost <= 1.00) {
            insuranceCost = 2.45;
        } else if (shippingCost > 1.00 && shippingCost <= 3.00) {
            insuranceCost = 3.95;
        } else {
            insuranceCost = 5.55;
        }
    }

    // Override display to show insurance cost
    @Override
    public void display() {
        super.display();
        System.out.println("Insurance Cost: $" + insuranceCost);
        System.out.println("Total Cost: $" + (super.shippingCost + insuranceCost));
    }
}

