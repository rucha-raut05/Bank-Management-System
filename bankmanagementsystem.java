import java.util.*;

class BankAccount {
    int accNo;
    String name;
    double balance;

    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited!");
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class BankManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static BankAccount acc;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    static void createAccount() {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        acc = new BankAccount(accNo, name, balance);
        System.out.println("Account Created!");
    }

    static void deposit() {
        if (acc == null) {
            System.out.println("Create account first!");
            return;
        }
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        acc.deposit(amount);
    }

    static void withdraw() {
        if (acc == null) {
            System.out.println("Create account first!");
            return;
        }
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        acc.withdraw(amount);
    }

    static void checkBalance() {
        if (acc == null) {
            System.out.println("Create account first!");
            return;
        }
        acc.display();
    }
}