import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;

    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void displayDetails() {
        System.out.println("Account No: " + accountNumber +
                           " | Holder: " + holderName +
                           " | Balance: " + balance);
    }
}

public class BankSystem {
    private static ArrayList<BankAccount> accounts = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Bank Account Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display Accounts");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: createAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: displayAccounts(); break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

  private static void createAccount() {
    System.out.print("Enter account number: ");
    String accNo = sc.next();

    sc.nextLine(); // consume leftover newline

    System.out.print("Enter holder name: ");
    String name = sc.nextLine(); // now supports full names with spaces

    System.out.print("Enter initial balance: ");
    double bal = sc.nextDouble();

    BankAccount acc = new BankAccount(accNo, name, bal);
    accounts.add(acc);
    System.out.println("Account created successfully!");
}

    private static void deposit() {
        System.out.print("Enter account number: ");
        String accNo = sc.next();
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accNo)) {
                System.out.print("Enter deposit amount: ");
                double amount = sc.nextDouble();
                acc.deposit(amount);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    private static void withdraw() {
        System.out.print("Enter account number: ");
        String accNo = sc.next();
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accNo)) {
                System.out.print("Enter withdrawal amount: ");
                double amount = sc.nextDouble();
                acc.withdraw(amount);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    private static void displayAccounts() {
        for (BankAccount acc : accounts) {
            acc.displayDetails();
        }
    }
}
