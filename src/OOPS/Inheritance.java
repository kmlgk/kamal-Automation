package OOPS;

public class Inheritance {

    // Parent inner class
    public class Person {
        String name;
        int age;

        public void displayInfo() {
            System.out.println("Name : " + name);
            System.out.println("Age  : " + age);
        }
    }

    // Child inner class
    public class Employee extends Person {
        int employeeId;

        public void displayEmployeeInfo() {
            displayInfo(); // calling parent method
            System.out.println("Employee ID : " + employeeId);
        }
    }

    // Encapsulation example
    public class BankAccount {

        private String accountNumber;
        private double balance;

        public BankAccount(String accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: " + amount);
            } else {
                System.out.println("Invalid deposit amount");
            }
        }

        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: " + amount);
            } else {
                System.out.println("Insufficient balance or invalid amount");
            }
        }
    }

    public static void main(String[] args) {

        // Create outer class object
        Inheritance inheritance = new Inheritance();

        // ===== Inheritance Demo =====
        Inheritance.Employee emp = inheritance.new Employee();
        emp.name = "Kamal";
        emp.age = 28;
        emp.employeeId = 101;
        emp.displayEmployeeInfo();

        // ===== Encapsulation Demo =====
        Inheritance.BankAccount account =
                inheritance.new BankAccount("ACC12345", 5000);

        account.deposit(2000);
        account.withdraw(1500);
        System.out.println("Current Balance: " + account.getBalance());
    }
}
