class Name {
    private String firstName;
    private String initial;
    private String lastName;

    // Constructor to initialize firstName and lastName
    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Constructor to initialize all data members: firstName, initial, and lastName
    public Name(String firstName, String initial, String lastName) {
        this.firstName = firstName;
        this.initial = initial;
        this.lastName = lastName;
    }

    // toString method to return the full name
    @Override
    public String toString() {
        if (initial != null) {
            return firstName + " " + initial + ". " + lastName;
        } else {
            return firstName + " " + lastName;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Create Name object with first name and last name
        Name name = new Name("Rumaisa", "Ahmed");

        // Print the Name object, which will use the toString method
        System.out.println(name);
    }
}
