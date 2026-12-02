package ui;

import model.BankAccount;
import model.SavingsAccount;
import model.CheckingAccount;

import repository.AccountRepository;
import service.BankService;
import service.AccountNotFoundException;
import service.InsufficientFundsException;

import java.math.BigDecimal;
import java.util.Scanner;
import java.io.IOException;

public class BankApplication {

    private static final Scanner scanner = new Scanner(System.in);

    private static final AccountRepository repository =
            new AccountRepository();

    private static final BankService service =
            new BankService(repository);

    public static void main(String[] args) {

        repository.addAccount(new SavingsAccount(
                "1001", "Sinchana",
                new BigDecimal("10000"),
                new BigDecimal("500"),
                new BigDecimal("4")));

        repository.addAccount(new CheckingAccount(
                "1002", "Customer Two",
                new BigDecimal("5000"),
                new BigDecimal("1000")));

        System.out.println("Welcome to Bank Transaction Manager!");

        boolean running = true;

        while (running) {
            System.out.println("\n===== BANKING MENU =====");
            System.out.println("1. View Accounts");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Export Statement");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> viewAccounts();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> transfer();
                    case 5 -> exportStatement();
                    case 6 -> running = false;
                    default -> System.out.println("Invalid choice.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Thank you for using our banking system.");
    }

    private static void viewAccounts() {
        System.out.println("\n----- ACCOUNTS -----");

        for (BankAccount account : repository.getAllAccounts()) {
            System.out.println(account);
        }
    }

    private static void deposit()
            throws AccountNotFoundException {

        System.out.print("Enter account number: ");
        String account = scanner.nextLine();

        System.out.print("Enter deposit amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine());

        service.deposit(account, amount);

        System.out.println("Deposit successful.");
    }

    private static void withdraw()
            throws AccountNotFoundException,
                   InsufficientFundsException {

        System.out.print("Enter account number: ");
        String account = scanner.nextLine();

        System.out.print("Enter withdrawal amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine());

        service.withdraw(account, amount);

        System.out.println("Withdrawal successful.");
    }

    private static void transfer()
            throws AccountNotFoundException,
                   InsufficientFundsException {

        System.out.print("From account number: ");
        String from = scanner.nextLine();

        System.out.print("To account number: ");
        String to = scanner.nextLine();

        System.out.print("Enter transfer amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine());

        service.transfer(from, to, amount);

        System.out.println("Transfer successful.");
    }

    private static void exportStatement()
            throws AccountNotFoundException, IOException {

        System.out.print("Enter account number: ");
        String account = scanner.nextLine();

        service.exportStatement(account);
    }
}