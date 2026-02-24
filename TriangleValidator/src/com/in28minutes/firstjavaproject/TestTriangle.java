package com.in28minutes.firstjavaproject;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class TestTriangle {
 public static void main(String[] args) {
     try {
         FileWriter fileWriter = new FileWriter("sides.txt");
         Random random = new Random();
         for (int i = 0; i < 3; i++) {
             int side = random.nextInt(10) + 1; 
             fileWriter.write(side + "\n");
         }
         fileWriter.close();

         BufferedReader br = new BufferedReader(new FileReader("sides.txt"));
         double side1 = Double.parseDouble(br.readLine());
         double side2 = Double.parseDouble(br.readLine());
         double side3 = Double.parseDouble(br.readLine());
         br.close();

         try {
             Triangle triangle = new Triangle(side1, side2, side3);
             System.out.println("Triangle created with sides: " + triangle.getSide1() + ", " + triangle.getSide2() + ", " + triangle.getSide3());
         } catch (IllegalTriangleException e) {
             System.out.println("IllegalTriangleException: " + e.getMessage());
         }

     } catch (IOException e) {
         System.out.println("Error: " + e.getMessage());
     }
 }
}
