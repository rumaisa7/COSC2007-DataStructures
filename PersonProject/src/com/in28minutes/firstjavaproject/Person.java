package com.in28minutes.firstjavaproject;

public class Person {
    private String name;
    private int yearOfBirth;

    public Person(String name, int yearOfBirth) {
        this.name = name;
        this.yearOfBirth = yearOfBirth;
    }

    public String getName() {
        return name;
    }

    public int getYearOfBirth() {
        return yearOfBirth;
    }

	@Override
	public String toString() {
        return "Person[name=" + name + ", yearOfBirth=" + yearOfBirth + "]";
    }

   
	@Override
	public boolean equals(Object obj) {
        if (this == obj) {
			return true;
		}
        if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
        Person person = (Person) obj;
        return yearOfBirth == person.yearOfBirth && name.equals(person.name);
    }
}
