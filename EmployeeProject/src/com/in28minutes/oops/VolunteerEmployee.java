package com.in28minutes.oops;

public class VolunteerEmployee extends Employee {

    public VolunteerEmployee(int employeeID, String firstName, String lastName) {
        super(employeeID, firstName, lastName); 
    }

	@Override
	public String getSalaryInfo() {
        return "Bi-Weekly Salary: $0 (Volunteer)";
    }
}
