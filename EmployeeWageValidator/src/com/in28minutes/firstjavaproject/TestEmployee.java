package com.in28minutes.firstjavaproject;

public class TestEmployee {
 public static void main(String[] args) {
     try {
         Employee emp1 = new Employee("E001", 25.00); 
         System.out.println(emp1);
     } catch (EmployeeException e) {
         System.out.println("Error: " + e.getMessage());
     }

     try {
         Employee emp2 = new Employee("E002", 5.50); 
         System.out.println(emp2);
     } catch (EmployeeException e) {
         System.out.println("Error: " + e.getMessage());
     }

     try {
         Employee emp3 = new Employee("E003", 60.00);
         System.out.println(emp3);
     } catch (EmployeeException e) {
         System.out.println("Error: " + e.getMessage());
     }
 }
}



