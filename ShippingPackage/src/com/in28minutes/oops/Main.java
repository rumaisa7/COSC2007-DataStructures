package com.in28minutes.oops;

public class Main {
    public static void main(String[] args) {
        // Creating Package objects with double values for weight
        Package p1 = new Package(5.0, 'A');
        Package p2 = new Package(12.0, 'T');
        Package p3 = new Package(18.0, 'M');

        System.out.println("Displaying Package details:");
        p1.display();
        p2.display();
        p3.display();

        System.out.println("\nDisplaying InsuredPackage details:");
        // Creating InsuredPackage objects
        InsuredPackage ip1 = new InsuredPackage(5.0, 'A');
        InsuredPackage ip2 = new InsuredPackage(12.0, 'T');
        InsuredPackage ip3 = new InsuredPackage(18.0, 'M');

        ip1.display();
        ip2.display();
        ip3.display();
    }
}

