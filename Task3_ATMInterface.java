import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }
}

class ATM {
    private BankAccount userAccount;

    public ATM(BankAccount account) {
        this.userAccount = account;
    }

    public void displayMenu() {
        System.out.println("\n--- ATM Menu ---");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    public void checkBalance() {
        System.out.printf("Current Balance: $%.2f\n", userAccount.getBalance());
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
        } else {
            userAccount.deposit(amount);
            System.out.printf("Successfully deposited $%.2f. New Balance: $%.2f\n", amount, userAccount.getBalance());
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
        } else if (userAccount.withdraw(amount)) {
            System.out.printf("Successfully withdrew $%.2f. Remaining Balance: $%.2f\n", amount,
                    userAccount.getBalance());
        } else {
            System.out.println("Insufficient funds or invalid amount for withdrawal. Transaction failed.");
        }
    }
}

public class Task3_ATMInterface {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Initialize bank account with a starting balance of $1000.00
        BankAccount account = new BankAccount(1000.00);
        ATM atm = new ATM(account);
        boolean exit = false;

        System.out.println("Welcome to the ATM Simulation!");

        while (!exit) {
            atm.displayMenu();

            // Validate input
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid option. Please enter a number between 1 and 4.");
                scanner.next(); // Consume invalid input
                continue;
            }
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    if (scanner.hasNextDouble()) {
                        double depositAmount = scanner.nextDouble();
                        atm.deposit(depositAmount);
                    } else {
                        System.out.println("Invalid input format for amount.");
                        scanner.next();
                    }
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    if (scanner.hasNextDouble()) {
                        double withdrawalAmount = scanner.nextDouble();
                        atm.withdraw(withdrawalAmount);
                    } else {
                        System.out.println("Invalid input format for amount.");
                        scanner.next();
                    }
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please select from options 1-4.");
            }
        }

        scanner.close();
    }
}
