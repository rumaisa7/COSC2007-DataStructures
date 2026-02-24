
// Main class to test the BankAccount class
public class EncapsulationExample {
    public static void main(String[] args) {
        // Creating a BankAccount object with an initial balance of $1000
        BankAccount myAccount = new BankAccount(1000);

        myAccount.deposit(500);  // Deposit $500
        myAccount.withdraw(200); // Withdraw $200

        // Display final balance
        System.out.println("Final Balance: $" + myAccount.getBalance());

        // Attempt to withdraw more than available balance
        myAccount.withdraw(2000);
    }
}
