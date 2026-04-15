import java.util.Scanner;
public class Task5_ATMSimulation {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double balance = 1000;

        while (true) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            int choice = input.nextInt();

            if (choice == 1) {
                System.out.println("Your balance is: " + balance);
            }
            else if (choice == 2) {
                System.out.print("Enter amount to deposit: ");
                double amount = input.nextDouble();

                if (amount > 0) {
                    balance += amount;
                    System.out.println("Deposit successful!");
                } else {
                    System.out.println("Invalid amount!");
                }
            }
            else if (choice == 3) {
                System.out.print("Enter amount to withdraw: ");
                double amount = input.nextDouble();

                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    System.out.println("Withdrawal successful!");
                } else {
                    System.out.println("Invalid or insufficient balance!");
                }
            }
            else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            }
            else {
                System.out.println("Invalid choice!");
            }
        }

        input.close();
    }
}