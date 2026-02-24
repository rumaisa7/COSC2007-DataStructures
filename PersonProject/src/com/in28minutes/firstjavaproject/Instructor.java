package com.in28minutes.firstjavaproject;

public class Instructor extends Person {
    private double salary;

    public Instructor(String name, int yearOfBirth, double salary) {
        super(name, yearOfBirth); 
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    
	@Override
	public String toString() {
        return "Instructor[Person[name=" + getName() + ", yearOfBirth=" + getYearOfBirth() +
               "], salary=" + salary + "]";
    }

    
	@Override
	public boolean equals(Object obj) {
        if (!super.equals(obj)) {
			return false;
		} 
        Instructor instructor = (Instructor) obj;
        return Double.compare(instructor.salary, salary) == 0;
    }
}
