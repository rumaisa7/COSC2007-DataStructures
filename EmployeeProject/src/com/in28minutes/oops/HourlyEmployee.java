package com.in28minutes.oops;

public class HourlyEmployee extends Employee {
    private double hourlyWage;
    private double hoursWorked;
    
    public HourlyEmployee(int employeeID, String firstName, String lastName, double hourlyWage, double hoursWorked) {
        super(employeeID, firstName, lastName); 
        this.hourlyWage = hourlyWage;
        this.hoursWorked = hoursWorked;
    }

	@Override
	public String getSalaryInfo() {
        double salary = hourlyWage * hoursWorked * 2; 
        return "Bi-Weekly Salary: $" + salary;
    }
}
