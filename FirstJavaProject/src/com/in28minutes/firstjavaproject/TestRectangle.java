package com.in28minutes.firstjavaproject;


public class TestRectangle {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle();
        System.out.println("Default Rectangle: " + rect1);

        Rectangle rect2 = new Rectangle(15, 16);
        System.out.println("Second Rectangle: " + rect2);

        rect1.setLength(13);
        rect1.setWidth(14);
        System.out.println("Updated Rectangle: " + rect1);

        Rectangle[] rectangles = new Rectangle[10];
        for (int i = 0; i < rectangles.length; i++) {
            rectangles[i] = new Rectangle(i + 1, i + 2); // Example values
        }

        System.out.println("Array of Rectangles:");
        for (Rectangle rect : rectangles) {
            System.out.println(rect);
        }

        Rectangle rect3 = new Rectangle(10, 20);
        Rectangle rect4 = new Rectangle(10, 20);
        System.out.println("rect3.equals(rect4): " + rect3.equals(rect4));
    }
}
