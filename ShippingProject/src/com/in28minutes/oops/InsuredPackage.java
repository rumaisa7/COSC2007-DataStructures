package com.in28minutes.oops;

public class InsuredPackage extends MyPackage {

    public InsuredPackage(double weight, char shippingMethod) {
        super(weight, shippingMethod);
    }

    
    @Override
	public void display() {
        super.display();
        System.out.println("Insurance cost: $" + calculateInsuranceCost());
    }

    public double calculateInsuranceCost() {
        double shippingCost = calculateCost();
        if (shippingCost <= 10) {
            return 2.45;
        } else if (shippingCost <= 20) {
            return 3.95;
        } else {
            return 5.55;
        }
    }
}
