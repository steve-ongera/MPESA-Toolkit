import java.util.Scanner;

public class MpesaToolkit {
    private static double balance = 5000.0; // initial balance

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            // Menu
            System.out.println("\n===== M-PESA TOOLKIT =====");
            System.out.println("1. Send Money");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    sendMoney(scanner);
                    break;
                case 2:
                    withdraw(scanner);
                    break;
                case 3:
                    deposit(scanner);
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you for using M-PESA.");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }

    // Send Money
    private static void sendMoney(Scanner scanner) {
        System.out.print("Enter recipient phone number: ");
        String phone = scanner.next();
        System.out.print("Enter amount to send: ");
        double amount = scanner.nextDouble();

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Sent " + amount + " to " + phone);
        } else {
            System.out.println("❌ Insufficient balance or invalid amount.");
        }
    }

    // Withdraw
    private static void withdraw(Scanner scanner) {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ You have withdrawn " + amount);
        } else {
            System.out.println("❌ Insufficient balance or invalid amount.");
        }
    }

    // Deposit
    private static void deposit(Scanner scanner) {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();

        if (amount > 0) {
            balance += amount;
            System.out.println("✅ You have deposited " + amount);
        } else {
            System.out.println("❌ Invalid deposit amount.");
        }
    }

    // Check Balance
    private static void checkBalance() {
        System.out.println("💰 Your balance is: " + balance);
    }
}
