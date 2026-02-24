package firstjava;


public class Address {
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

    // toString method
    @Override
    public String toString() {
        return street + ", " + city + ", " + state + " " + zip;
    }

    public static void main(String[] args) {
        // Create an Address object
        Address address = new Address("511 Glen Elm Creacent", "waterloo", "Ontario", "N2L5C7");
        
        // Print the Address object
        System.out.println(address);
    }
}
