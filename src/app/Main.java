package app;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BigDecimal balance = initBalance();
        System.out.printf("Balance is USD %.2f.%n", balance);
        Scanner scanner = new Scanner(System.in);
        while (balance.compareTo(BigDecimal.ZERO) > 0) {
            try {
                balance = calculateBalance(balance, getAmount(scanner));
            } catch (FundsException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    private static BigDecimal initBalance() {
        return new BigDecimal("1000.00");
    }

    private static BigDecimal getAmount(Scanner scanner) {
        BigDecimal amount = new BigDecimal("0.00");
        do {
            System.out.println("Enter purchase amount, USD: ");
            while (!scanner.hasNextDouble()) {
                scanner.next();
                System.out.println("Please enter a valid positive purchase amount (USD): ");
            }
            amount = scanner.nextBigDecimal();
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Error: purchase amount must be positive and not equal 0. ");
            }
        } while (amount.compareTo(BigDecimal.ZERO) <= 0);
        return amount;
    }

    private static BigDecimal calculateBalance(BigDecimal balance, BigDecimal withdrawal) throws FundsException {

        if (withdrawal.compareTo(balance) > 0) {
            throw new FundsException("Insufficient funds!");
        } else {
            balance = getBalance(balance, withdrawal);
            System.out.printf("Funds are OK. Purchase paid.%nBalance is USD %.2f.%n", balance);
            return balance;
        }
    }

    private static BigDecimal getBalance(BigDecimal balance, BigDecimal withdrawal) {
        return balance.subtract(withdrawal);
    }
}
