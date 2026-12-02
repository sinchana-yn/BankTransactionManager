package service;

import model.BankAccount;
import model.Transaction;
import repository.AccountRepository;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BankService {

    private final AccountRepository repository;
    private final List<Transaction> transactions = new ArrayList<>();

    public BankService(AccountRepository repository) {
        this.repository = repository;
    }

    private BankAccount getAccount(String accountNumber)
            throws AccountNotFoundException {

        BankAccount account = repository.findAccount(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(
                    "Account not found: " + accountNumber);
        }

        return account;
    }

    public void deposit(String accountNumber, BigDecimal amount)
            throws AccountNotFoundException {

        BankAccount account = getAccount(accountNumber);
        account.deposit(amount);

        transactions.add(new Transaction(
                "DEPOSIT",
                accountNumber,
                null,
                amount,
                account.getBalance()));
    }

    public void withdraw(String accountNumber, BigDecimal amount)
            throws AccountNotFoundException,
                   InsufficientFundsException {

        BankAccount account = getAccount(accountNumber);

        try {
            account.withdraw(amount);
        } catch (IllegalArgumentException e) {
            throw new InsufficientFundsException(e.getMessage());
        }

        transactions.add(new Transaction(
                "WITHDRAWAL",
                accountNumber,
                null,
                amount,
                account.getBalance()));
    }

    public void transfer(
            String fromAccount,
            String toAccount,
            BigDecimal amount)
            throws AccountNotFoundException,
                   InsufficientFundsException {

        if (fromAccount.equals(toAccount)) {
            throw new IllegalArgumentException(
                    "Cannot transfer to the same account.");
        }

        BankAccount source = getAccount(fromAccount);
        BankAccount destination = getAccount(toAccount);

        try {
            source.withdraw(amount);
        } catch (IllegalArgumentException e) {
            throw new InsufficientFundsException(e.getMessage());
        }

        destination.deposit(amount);

        transactions.add(new Transaction(
                "TRANSFER OUT",
                fromAccount,
                toAccount,
                amount,
                source.getBalance()));

        transactions.add(new Transaction(
                "TRANSFER IN",
                toAccount,
                fromAccount,
                amount,
                destination.getBalance()));
    }

    public List<Transaction> getTransactions() {
        List<Transaction> sorted = new ArrayList<>(transactions);

        // Transaction.toCsv() starts with the date and time.
        sorted.sort(Comparator.comparing(
                transaction -> transaction.toCsv().substring(0, 19)));

        return sorted;
    }

    public void exportStatement(String accountNumber)
            throws AccountNotFoundException, IOException {

        // Confirm the account exists before creating its statement.
        getAccount(accountNumber);

        Path statementsFolder = Path.of("statements");
        Files.createDirectories(statementsFolder);

        Path filePath = statementsFolder.resolve(
                "account_statement_" + accountNumber + ".csv");

        StringBuilder csv = new StringBuilder();
        csv.append("Date,Type,Account,Related Account,Amount,Balance\n");

        for (Transaction transaction : getTransactions()) {
            String row = transaction.toCsv();
            String[] fields = row.split(",", -1);

            // CSV columns: Date, Type, Account, Related Account, Amount, Balance
            if (fields.length >= 3 && fields[2].equals(accountNumber)) {
                csv.append(row).append("\n");
            }
        }

        Files.writeString(filePath, csv.toString());

        System.out.println("Statement saved to: " + filePath.toAbsolutePath());
    }
}