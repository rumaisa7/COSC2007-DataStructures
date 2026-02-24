package com.in28minutes.oops;


public class SalariedEmployee extends Employee {
    private double biWeeklySalary;

    public SalariedEmployee(int employeeID, String firstName, String lastName, double biWeeklySalary) {
        super(employeeID, firstName, lastName); 
        this.biWeeklySalary = biWeeklySalary;
    }

	
	@Override
	public String getSalaryInfo() {
        return "Bi-Weekly Salary: $" + biWeeklySalary;
    }
}
