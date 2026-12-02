package model;

import java.math.BigDecimal;

public abstract class BankAccount {

    private final String accountNumber;
    private final String accountHolder;
    protected BigDecimal balance;
    protected BigDecimal minimumBalance;

    public BankAccount(
            String accountNumber,
            String accountHolder,
            BigDecimal initialBalance,
            BigDecimal minimumBalance) {

        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number is required.");
        }

        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder is required.");
        }

        if (initialBalance == null || initialBalance.signum() < 0) {
            throw new IllegalArgumentException("Invalid initial balance.");
        }

        if (minimumBalance == null || minimumBalance.signum() < 0) {
            throw new IllegalArgumentException("Invalid minimum balance.");
        }

        if (initialBalance.compareTo(minimumBalance) < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be below minimum balance.");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.minimumBalance = minimumBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public BigDecimal getMinimumBalance() {
        return minimumBalance;
    }

    public abstract String getAccountType();

    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        validateAmount(amount);

        BigDecimal remainingBalance = balance.subtract(amount);

        if (remainingBalance.compareTo(minimumBalance) < 0) {
            throw new IllegalArgumentException(
                    "Withdrawal would violate minimum balance.");
        }

        balance = remainingBalance;
    }

    protected void validateAmount(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero.");
        }
    }

    @Override
    public String toString() {
        return accountNumber + " | " + accountHolder
                + " | " + getAccountType()
                + " | Balance: " + balance;
    }
}