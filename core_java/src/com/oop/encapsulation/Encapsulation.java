import java.util.Scanner;

class BankAccount {

    private String accountHolderName;
    private String accountNumber;
    private double balance;
    private int pin;

    public BankAccount(String accountHolderName, String accountNumber,
                       double balance, int pin) {

        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
            System.out.println("Invalid initial balance. Balance set to 0.");
        }

        if (pin >= 1000 && pin <= 9999) {
            this.pin = pin;
        } else {
            this.pin = 1234;
            System.out.println("Invalid PIN. Default PIN set to 1234.");
        }
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;

            System.out.println("Deposit successful.");
            System.out.println("Deposited Amount: " + amount);
            System.out.println("Current Balance: " + balance);

        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount, int enteredPin) {

        if (enteredPin == pin) {

            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount.");

            } else if (amount > balance) {
                System.out.println("Insufficient Balance.");

            } else {
                balance = balance - amount;

                System.out.println("Withdrawal successful.");
                System.out.println("Withdrawn Amount: " + amount);
                System.out.println("Remaining Balance: " + balance);
            }

        } else {
            System.out.println("Incorrect PIN.");
        }
    }

    public void checkBalance(int enteredPin) {

        if (enteredPin == pin) {
            System.out.println("Your Current Balance: " + balance);
        } else {
            System.out.println("Incorrect PIN. Cannot display balance.");
        }
    }

    public void changePin(int oldPin, int newPin) {

        if (oldPin == pin) {

            if (newPin >= 1000 && newPin <= 9999) {

                if (newPin == oldPin) {
                    System.out.println("New PIN cannot be the same as old PIN.");
                } else {
                    pin = newPin;
                    System.out.println("PIN changed successfully.");
                }

            } else {
                System.out.println("PIN must contain exactly 4 digits.");
            }

        } else {
            System.out.println("Incorrect old PIN.");
        }
    }

    public void displayAccountDetails(int enteredPin) {

        if (enteredPin == pin) {

            System.out.println("\n===== ACCOUNT DETAILS =====");
            System.out.println("Account Holder Name: " + accountHolderName);
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Current Balance: " + balance);

        } else {
            System.out.println("Incorrect PIN. Cannot display account details.");
        }
    }
}


public class BankApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== BANK ACCOUNT CREATION =====");

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = sc.nextDouble();

        System.out.print("Set a 4-digit PIN: ");
        int pin = sc.nextInt();

        BankAccount account = new BankAccount(
                name,
                accountNumber,
                initialBalance,
                pin
        );

        System.out.println("\nAccount created successfully!");

        int choice;

        do {

            System.out.println("\n========= BANK MENU =========");

            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Change PIN");
            System.out.println("5. Display Account Details");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();

                    account.deposit(depositAmount);

                    break;


                case 2:

                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();

                    System.out.print("Enter your PIN: ");
                    int withdrawPin = sc.nextInt();

                    account.withdraw(withdrawAmount, withdrawPin);

                    break;


                case 3:

                    System.out.print("Enter your PIN: ");
                    int balancePin = sc.nextInt();

                    account.checkBalance(balancePin);

                    break;


                case 4:

                    System.out.print("Enter old PIN: ");
                    int oldPin = sc.nextInt();

                    System.out.print("Enter new 4-digit PIN: ");
                    int newPin = sc.nextInt();

                    account.changePin(oldPin, newPin);

                    break;


                case 5:

                    System.out.print("Enter your PIN: ");
                    int detailsPin = sc.nextInt();

                    account.displayAccountDetails(detailsPin);

                    break;


                case 6:

                    System.out.println("Thank you for using the Bank Application!");
                    System.out.println("Application closed.");

                    break;


                default:

                    System.out.println("Invalid choice. Please select between 1 and 6.");
            }

        } while (choice != 6);

        sc.close();
    }
}