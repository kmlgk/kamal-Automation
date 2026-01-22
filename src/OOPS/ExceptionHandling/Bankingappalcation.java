package OOPS.ExceptionHandling;

public class Bankingappalcation {

    // Account details
    int accountNumber;
    double balance;

    // Constructor – Create Account
    Bankingappalcation(int accNo, double initialBalance) {
        accountNumber = accNo;
        balance = initialBalance;
        System.out.println("Account created. Account No: " + accountNumber);
    }

    // Deposit money
    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive");
            return;
        }
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Withdraw money
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    // Transfer money
    void transfer(Bankingappalcation toAccount, double amount) {
        if (amount <= 0) {
            System.out.println("Transfer amount must be positive");
        } else if (amount > balance) {
            System.out.println("Insufficient balance for transfer");
        } else {
            balance -= amount;
            toAccount.balance += amount;
            System.out.println("Transferred " + amount + " to Account No: " + toAccount.accountNumber);
        }
    }

    // Account details
    void displayDetails() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    // Main method
    public static void main(String[] args) {

        // Create accounts
        Bankingappalcation acc1 = new Bankingappalcation(101, 5000);
        Bankingappalcation acc2 = new Bankingappalcation(102, 3000);

        // Deposit
        acc1.deposit(2000);

        // Withdraw
        acc1.withdraw(1000);

        // Transfer
        acc1.transfer(acc2, 1500);

        // Account details
        System.out.println("\nAccount 1 Details:");
        acc1.displayDetails();

        System.out.println("\nAccount 2 Details:");
        acc2.displayDetails();
    }
}
