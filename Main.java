import java.util.*;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank customer1 = new Bank();

        System.out.println("================================");
        System.out.println("       WELCOME TO MyBANK");
        System.out.println("================================");

        // PIN Verification
        boolean verified = false;

        for (int i = 1; i <= 3; i++) {

            System.out.print("\nEnter ATM PIN: ");
            int pin = sc.nextInt();

            if (customer1.verifyPin(pin)) {
                verified = true;
                System.out.println("PIN Verified Successfully!");
                break;
            } else {
                System.out.println("Incorrect PIN!");
                System.out.println("Attempts Remaining: " + (3 - i));
            }
        }

        if (!verified) {
            System.out.println("Access Denied!");
            sc.close();
            return;
        }

        // Main Menu
        int choice;

        while (true) {

            showMenu();

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            System.out.println();

            switch (choice) {

                case 1:
                    customer1.showAccountDetails();
                    break;

                case 2:
                    customer1.checkBalance();
                    break;

                case 3:
                    System.out.print("Enter Deposit Amount: Rs. ");
                    double deposit = sc.nextDouble();
                    customer1.deposit(deposit);
                    break;

                case 4:
                    System.out.print("Enter Withdrawal Amount: Rs. ");
                    double withdraw = sc.nextDouble();
                    customer1.withdraw(withdraw);
                    break;

                case 5:
                    System.out.println("Thank You for Banking with Us!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Option! Try Again.");
            }

            System.out.println("\n================================");
        }
    }

    // Menu Method
    public static void showMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Account Details");
        System.out.println("2. Check Balance");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Exit");

        System.out.println("================================");
    }
}

class Bank {

    private String accountHolder = "Akash";
    private String accountNumber = "56802489895";
    private String ifscCode = "YUVII3120";

    private double balance = 5620.29;

    private final int atmPin = 3120;

    // PIN Verification
    public boolean verifyPin(int enteredPin) {

        return enteredPin == atmPin;
    }

    // Check Balance
    public void checkBalance() {

        System.out.printf("Available Balance: Rs. %.2f%n", balance);
    }

    // Deposit Money
    public void deposit(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid Deposit Amount!");

        } else {

            balance = balance + amount;

            System.out.println("Deposit Successful!");

            System.out.printf("New Balance: Rs. %.2f%n", balance);
        }
    }

    // Withdraw Money
    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid Amount!");

        }

        else if (amount > balance) {

            System.out.println("Insufficient Balance!");

        }

        else {

            balance = balance - amount;

            System.out.println("Withdrawal Successful!");

            System.out.printf("Remaining Balance: Rs. %.2f%n", balance);
        }
    }

    // Account Details
    public void showAccountDetails() {

        System.out.println("======= ACCOUNT DETAILS =======");

        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("IFSC Code: " + ifscCode);

        System.out.printf("Balance: Rs. %.2f%n", balance);
    }
}