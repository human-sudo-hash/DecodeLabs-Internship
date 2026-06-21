import java.util.Scanner;

public class DecodeLabs_Java_P3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account =
                new BankAccount("ACC1001", 1000.00);

        int choice;

        do {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            choice = getValidMenuChoice(sc);

            switch (choice) {

                case 1:
                    System.out.printf(
                            "Current Balance: $%.2f%n",
                            account.getBalance());
                    break;

                case 2:
                    handleDeposit(sc, account);
                    break;

                case 3:
                    handleWithdrawal(sc, account);
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM.");
                    break;

                default:
                    System.out.println("Invalid selection.");
            }

        } while (choice != 4);

        sc.close();
    }

    private static int getValidMenuChoice(Scanner sc) {

        while (true) {

            System.out.print("Choose an option: ");

            if (sc.hasNextInt()) {

                int choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                return choice;
            }

            System.out.println("Please enter a valid menu number.");
            sc.nextLine();
        }
    }

    private static void handleDeposit(
            Scanner sc,
            BankAccount account) {

        while (true) {

            System.out.print("Enter deposit amount: ");

            if (sc.hasNextDouble()) {

                double amount = sc.nextDouble();
                sc.nextLine();

                if (account.deposit(amount)) {

                    System.out.printf(
                            "$%.2f deposited successfully.%n",
                            amount);

                    return;
                }

                System.out.println(
                        "Amount must be greater than zero.");
            }
            else {

                System.out.println(
                        "Invalid amount entered.");

                sc.nextLine();
            }
        }
    }

    private static void handleWithdrawal(
            Scanner sc,
            BankAccount account) {

        while (true) {

            System.out.print("Enter withdrawal amount: ");

            if (sc.hasNextDouble()) {

                double amount = sc.nextDouble();
                sc.nextLine();

                if (account.withdraw(amount)) {

                    System.out.printf(
                            "$%.2f withdrawn successfully.%n",
                            amount);

                    return;
                }

                System.out.println(
                        "Insufficient funds or invalid amount.");
            }
            else {

                System.out.println(
                        "Invalid amount entered.");

                sc.nextLine();
            }
        }
    }
}
class BankAccount {

    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {

        if (amount <= 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }
}
