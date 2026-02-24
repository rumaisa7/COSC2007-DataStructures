package com.in28minutes.firstjavaproject;

public class PersonTest {
    public static void main(String[] args) {
        Person person1 = new Person("Alice", 1980);
        System.out.println(person1);

        Student student1 = new Student("Bob", 2000, "Computer Science");
        System.out.println(student1);

        Instructor instructor1 = new Instructor("Dr. Smith", 1975, 85000);
        System.out.println(instructor1);

        Person person2 = new Person("Alice", 1980);
        System.out.println("person1 equals person2? " + person1.equals(person2));

        Student student2 = new Student("Bob", 2000, "Computer Science");
        System.out.println("student1 equals student2? " + student1.equals(student2));

        Instructor instructor2 = new Instructor("Dr. Smith", 1975, 85000);
        System.out.println("instructor1 equals instructor2? " + instructor1.equals(instructor2));
    }
}
