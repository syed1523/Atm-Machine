import java.util.Scanner;

public class ATMSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 5000.0; // initial balance
        int pin = 1234; // user PIN
        int attempts = 0;

        System.out.println("💳 Welcome to the Simple ATM Simulator!");
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        // PIN validation
        while (enteredPin != pin && attempts < 2) {
            attempts++;
            System.out.println("Incorrect PIN! Try again.");
            System.out.print("Enter your PIN: ");
            enteredPin = sc.nextInt();
        }

        if (enteredPin != pin) {
            System.out.println("Too many incorrect attempts. Exiting...");
            sc.close();
            return;
        }

        int choice;
        do {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Your current balance is: ₹%.2f\n", balance);
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double deposit = sc.nextDouble();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.printf("₹%.2f deposited successfully. New balance: ₹%.2f\n", deposit, balance);
                    } else {
                        System.out.println("Invalid amount! Deposit failed.");
                    }
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdraw = sc.nextDouble();
                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.printf("₹%.2f withdrawn successfully. Remaining balance: ₹%.2f\n", withdraw, balance);
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        System.out.println("Invalid amount! Withdrawal failed.");
                    }
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Have a nice day! 💰");
                    break;
                default:
                    System.out.println("Invalid choice! Enter 1-4.");
            }
        } while (choice != 4);

        sc.close();
    }
}
