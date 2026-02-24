package com.in28minutes.firstjavaproject;

import java.util.Scanner;

public class TriangleTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter side1 of the triangle: ");
        double side1 = scanner.nextDouble();
        System.out.print("Enter side2 of the triangle: ");
        double side2 = scanner.nextDouble();
        System.out.print("Enter side3 of the triangle: ");
        double side3 = scanner.nextDouble();

        Triangle triangle = new Triangle(side1, side2, side3);

        System.out.print("Enter the color of the triangle: ");
        String color = scanner.next();

        System.out.print("Is the triangle filled (true/false)? ");
        boolean filled = scanner.nextBoolean();

        triangle.setColor(color);  
        triangle.setFilled(filled);

        System.out.println(triangle.toString());

        scanner.close();
    }
}

