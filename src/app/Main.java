package app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        double balance = initBalance();
        System.out.printf("Balance is USD %.2f.%n", balance);

        while (balance != 0) {
            try {
                balance = calculateBalance(balance, getAmount());
            } catch (FundsException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    private static double initBalance() {
        return 1000.00;
    }

    private static double getAmount() {
        double amount = 0.0;
        do {
            System.out.println("Enter purchase amount, USD: ");
            Scanner scanner = new Scanner(System.in);
            while (!scanner.hasNextDouble()) {
                scanner.next();
                System.out.println("Please, enter purchase amount in an double, USD: ");
            }
            amount = scanner.nextDouble();
            if (amount < 0.0 || amount == 0) {
                System.out.println("Error: purchase amount must be positive and not equal 0. ");
            }
        } while (amount < 0.0 || amount == 0);
        return amount;
    }

    private static int calculateBalance(double balance, double withdrawal) throws FundsException {

        if (withdrawal > balance) {
            throw new FundsException("Insufficient funds!");
        } else {
            balance = getBalance(balance, withdrawal);
            System.out.printf("Funds are OK. Purchase paid.%nBalance is USD %.2f.%n", balance);
            return (int) balance;
        }
    }

    private static double getBalance(double balance, double withdrawal) {
        return balance - withdrawal;
    }
}
