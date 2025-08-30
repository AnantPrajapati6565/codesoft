import java.util.Scanner;

    // Class to represent the user's bank account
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
            }
        }

        public boolean withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                return true;
            }
            return false;
        }
    }

    // Class to represent the ATM machine
    class ATM {
        private BankAccount bankAccount;
        private Scanner scanner;

        public ATM(BankAccount bankAccount) {
            this.bankAccount = bankAccount;
            this.scanner = new Scanner(System.in);
        }

        // Display the ATM menu
        public void displayMenu() {
            System.out.println("\n=== ATM INTERFACE ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Please choose an option (1-4): ");
        }

        // Check account balance
        public void checkBalance() {
            System.out.println("\n=== ACCOUNT BALANCE ===");
            System.out.printf("Your current balance: $%.2f%n", bankAccount.getBalance());
        }

        // Deposit money
        public void depositMoney() {
            System.out.println("\n=== DEPOSIT MONEY ===");
            System.out.print("Enter amount to deposit: $");

            try {
                double amount = scanner.nextDouble();

                if (amount <= 0) {
                    System.out.println("Invalid amount! Please enter a positive value.");
                    return;
                }

                bankAccount.deposit(amount);
                System.out.printf("Successfully deposited $%.2f%n", amount);
                System.out.printf("New balance: $%.2f%n", bankAccount.getBalance());

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid amount.");
                scanner.next(); // Clear invalid input
            }
        }

        // Withdraw money
        public void withdrawMoney() {
            System.out.println("\n=== WITHDRAW MONEY ===");
            System.out.print("Enter amount to withdraw: $");

            try {
                double amount = scanner.nextDouble();

                if (amount <= 0) {
                    System.out.println("Invalid amount! Please enter a positive value.");
                    return;
                }

                if (bankAccount.withdraw(amount)) {
                    System.out.printf("Successfully withdrew $%.2f%n", amount);
                    System.out.printf("New balance: $%.2f%n", bankAccount.getBalance());
                } else {
                    System.out.println("Withdrawal failed!");
                    if (amount > bankAccount.getBalance()) {
                        System.out.println("Insufficient funds!");
                        System.out.printf("Your current balance: $%.2f%n", bankAccount.getBalance());
                    } else {
                        System.out.println("Invalid amount!");
                    }
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid amount.");
                scanner.next(); // Clear invalid input
            }
        }

        // Run the ATM interface
        public void run() {
            boolean running = true;

            System.out.println("Welcome to the ATM Machine!");

            while (running) {
                displayMenu();

                try {
                    int choice = scanner.nextInt();

                    switch (choice) {
                        case 1:
                            checkBalance();
                            break;
                        case 2:
                            depositMoney();
                            break;
                        case 3:
                            withdrawMoney();
                            break;
                        case 4:
                            running = false;
                            System.out.println("Thank you for using our ATM. Goodbye!");
                            break;
                        default:
                            System.out.println("Invalid option! Please choose between 1-4.");
                    }

                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter a number between 1-4.");
                    scanner.next(); // Clear invalid input
                }
            }

            scanner.close();
        }
    }

    // Main class to test the ATM interface
    public class ATMMachine {
        public static void main(String[] args) {
            // Create a bank account with initial balance
            BankAccount account = new BankAccount(1000.00); // Starting with $1000

            // Create ATM and connect it to the bank account
            ATM atm = new ATM(account);

            // Run the ATM interface
            atm.run();
        }
    }

