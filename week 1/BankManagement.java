import java.util.Scanner;

public class BankManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double balance = 0;
        int choice = 0;

        System.out.println("Bank Management System");

        while (choice != 4) {
            System.out.println();
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Enter deposit amount: ");
                double amount = scanner.nextDouble();

                if (amount > 0) {
                    balance = balance + amount;
                    System.out.println("Deposit successful.");
                } else {
                    System.out.println("Invalid amount.");
                }
            } else if (choice == 2) {
                System.out.print("Enter withdrawal amount: ");
                double amount = scanner.nextDouble();

                if (amount <= 0) {
                    System.out.println("Invalid amount.");
                } else if (amount > balance) {
                    System.out.println("Insufficient balance.");
                } else {
                    balance = balance - amount;
                    System.out.println("Withdrawal successful.");
                }
            } else if (choice == 3) {
                System.out.println("Current balance: " + balance);
            } else if (choice == 4) {
                System.out.println("Thank you for using the bank app.");
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
