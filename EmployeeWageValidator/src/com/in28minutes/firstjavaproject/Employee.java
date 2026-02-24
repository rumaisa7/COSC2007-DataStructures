package com.in28minutes.firstjavaproject;

public class Employee {
 private String IDNum;
 private double hourlyWage;

 public Employee(String IDNum, double hourlyWage) throws EmployeeException {
     if (hourlyWage < 6.00 || hourlyWage > 50.00) {
         throw new EmployeeException("Invalid wage: " + hourlyWage + " for Employee ID: " + IDNum);
     }
     this.IDNum = IDNum;
     this.hourlyWage = hourlyWage;
 }


@Override
public String toString() {
     return "Employee ID: " + IDNum + ", Hourly Wage: $" + hourlyWage;
 }
}
