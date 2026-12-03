public class BankAccount {

    /*
    (a) A class is a blueprint used to create objects.
    An object is an instance of a class.

    For example, BankAccount is a class, while an
    individual bank account is an object.
    */

    String accountNumber;
    String ownerName;
    double balance;

    // (b) Constructor
    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

    // Print account details
    public void printDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Balance: " + balance);
    }

    // Main method to test the program
    public static void main(String[] args) {

        BankAccount account =
            new BankAccount("123456", "Maduk", 5000);

        account.deposit(1000);
        account.withdraw(2000);
        account.printDetails();
    }
}