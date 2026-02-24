package com.in28minutes.firstjavaproject;


public class Student extends Person {
    private String major;

    public Student(String name, int yearOfBirth, String major) {
        super(name, yearOfBirth); // Call the constructor of the superclass (Person)
        this.major = major;
    }

    public String getMajor() {
        return major;
    }

	@Override
	public String toString() {
        return "Student[Person[name=" + getName() + ", yearOfBirth=" + getYearOfBirth() +
               "], major=" + major + "]";
    }

	@Override
	public boolean equals(Object obj) {
        if (!super.equals(obj)) {
			return false;
		}
        Student student = (Student) obj;
        return major.equals(student.major);
    }
}
