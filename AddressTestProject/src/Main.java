// Name class
class Name {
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

// Address class
class Address {
    private String street;
    private String city;
    private String state;
    private String zip;

    // Constructor to initialize all data members
    public Address(String street, String city, String state, String zip) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    // toString method to return a string representation of the Address object
    @Override
    public String toString() {
        return street + ", " + city + ", " + state + " " + zip;
    }
}

// Person class
class Person {
    private Name name;
    private String id;
    private Address address;

    // Constructor to initialize data members of Person class
    public Person(Name name, String id, Address address) {
        this.name = name;
        this.id = id;
        this.address = address;
    }

    // toString method to return a string representation of the Person object
    @Override
    public String toString() {
        return "Name: " + name.toString() + "\nAddress: " + address.toString();
    }

    // getId method to return id
    public String getId() {
        return id;
    }

    // setId method to initialize id
    public void setId(String id) {
        this.id = id;
    }
}

// Main class to demonstrate the implementation
public class Main {
    public static void main(String[] args) {
        // Creating a Name object for Rumaisa Ahmed
        Name rumaisaName = new Name("Rumaisa", 'A', "Ahmed");

        // Creating an Address object for the specified address
        Address rumaisaAddress = new Address("511 Glen Elm Crescent", "Waterloo", "Ontario", "N2L5C7");

        // Creating a Person object using the Name and Address
        Person rumaisaPerson = new Person(rumaisaName, "002", rumaisaAddress);

        // Printing out the Person object details
        System.out.println(rumaisaPerson.toString());
        System.out.println("ID: " + rumaisaPerson.getId());
    }
}
