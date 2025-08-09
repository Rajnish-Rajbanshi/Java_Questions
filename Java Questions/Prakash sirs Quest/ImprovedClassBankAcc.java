import java.util.Scanner;

class BankAccount {
    // Encapsulated private attributes
    private int accountNumber;
    private String accountHolder;
    private double currentBalance;

    // Constructor to initialize data
    public BankAccount(int accountNumber, String accountHolder, double currentBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.currentBalance = currentBalance;
    }

    // Display account details
    public void showDetails() {
        System.out.println("\n--- ACCOUNT DETAILS ---");
        System.out.println("Account Holder Name: " + accountHolder);
        System.out.println("Account Number     : " + accountNumber);
        System.out.printf("Current Balance    : %.2f\n", currentBalance);
    }

    // Deposit method with try-catch
    public void deposit(Scanner scanner) {
        try {
            System.out.print("Enter amount to deposit: ");
            double amount = scanner.nextDouble();
            if (amount > 0) {
                currentBalance += amount;
                System.out.printf("✔ Amount %.2f deposited successfully.\n", amount);
            } else {
                System.out.println("✘ Invalid deposit amount.");
            }
        } catch (Exception e) {
            System.out.println("✘ Error: Please enter a valid number.");
            scanner.nextLine(); // clear the buffer
        }
    }

    // Withdraw method with try-catch
    public void withdraw(Scanner scanner) {
        try {
            System.out.print("Enter amount to withdraw: ");
            double amount = scanner.nextDouble();
            if (amount > 0 && amount <= currentBalance) {
                currentBalance -= amount;
                System.out.printf("✔ Amount %.2f withdrawn successfully.\n", amount);
            } else {
                System.out.println("✘ Insufficient balance or invalid amount.");
            }
        } catch (Exception e) {
            System.out.println("✘ Error: Please enter a valid number.");
            scanner.nextLine(); // clear the buffer
        }
    }

    // Check current balance
    public void checkBalance() {
        System.out.printf("✔ Your current balance is: %.2f\n", currentBalance);
    }
}
public class ImprovedClassBankAcc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Creating a bank account object
        BankAccount customer1 = new BankAccount(123456789, "Rajnish Rajbanshi", 10000.99);
        customer1.showDetails();

        // Menu for operations
        boolean exit = false;
        while (!exit) {
            System.out.println("\nChoose an option:");
            System.out.println("1) Deposit");
            System.out.println("2) Withdraw");
            System.out.println("3) Check Balance");
            System.out.println("4) Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        customer1.deposit(scanner);
                        break;
                    case 2:
                        customer1.withdraw(scanner);
                        break;
                    case 3:
                        customer1.checkBalance();
                        break;
                    case 4:
                        System.out.println("✔ Thank you for banking with us!");
                        exit = true;
                        break;
                    default:
                        System.out.println("✘ Invalid option. Please choose 1-4.");
                }
            } catch (Exception e) {
                System.out.println("✘ Please enter a number only.");
                scanner.nextLine(); // clear buffer
            }
        }

        scanner.close();
    }
}

