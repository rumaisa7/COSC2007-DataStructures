package com.example.addressproject;
public class Name {
    private String firstName;
    private char initial;
    private String lastName;

    // Constructor to initialize firstName and lastName
    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Constructor to initialize all data members
    public Name(String firstName, char initial, String lastName) {
        this.firstName = firstName;
        this.initial = initial;
        this.lastName = lastName;
    }

    // toString method to return a string representation of the Name object
    @Override
    public String toString() {
        if (initial == '\u0000') {  // checking if initial is not set
            return firstName + " " + lastName;
        } else {
            return firstName + " " + initial + ". " + lastName;
        }
    }
}
