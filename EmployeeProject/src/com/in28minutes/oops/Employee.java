package com.in28minutes.oops;

public class Employee {
    private int employeeID;
    private String firstName;
    private String lastName;

    public Employee(int employeeID, String firstName, String lastName) {
        this.employeeID = employeeID;
        this.firstName = firstName;
        this.lastName = lastName;
    }

   
    public int getEmployeeID() {
        return employeeID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSalaryInfo() {
        return "No salary information available for general Employee.";
    }
}
