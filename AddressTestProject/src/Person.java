public class Person {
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
