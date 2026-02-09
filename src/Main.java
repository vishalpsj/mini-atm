import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static void main() {

        double balance = 0;
        boolean isRunning = true;

        while (isRunning)  {
            System.out.println();
            System.out.println("*****************");
            System.out.println("Mini ATM Service");
            System.out.println("Available choices:");
            System.out.println("*********************");
            System.out.println("1. SHOW BALANCE");
            System.out.println("2. DEPOSIT");
            System.out.println("3. WITHDRAW");
            System.out.println("4. EXIT");
            System.out.println("*********************");

            System.out.print("Select one choice: ");
            int choice = scanner.nextInt();
            System.out.println();
            System.out.println();
            System.out.println("***************************");
            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
            }
            System.out.println("***************************");
        }

        System.out.println("Exiting...");

        scanner.close();
    }

    static void showBalance(double balance){
        System.out.printf("Available balance: $%.2f\n", balance);
    }

    static double deposit() {
        double amount;
        System.out.print("Enter amount to deposit: ");
        amount = scanner.nextDouble();
        if(amount < 0) {
            System.out.println("Deposit cannot be negative amount.");
            return 0;
        }
        else {
            return amount;
        }
    }

    static double withdraw(double balance){
        double amount;
        System.out.print("Enter an amount you want to withdraw: ");
        amount = scanner.nextDouble();

        if(amount > balance){
            System.out.println("Insufficient balance!");
            return 0;
        } else if(amount < 0){
            System.out.println("A negative amount cannot be withdraw!");
            return 0;
        }
        else {
            return amount;
        }
    }
}