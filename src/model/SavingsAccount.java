package model;

import java.math.BigDecimal;

public class SavingsAccount extends BankAccount {

    private final BigDecimal interestRate;

    public SavingsAccount(
            String accountNumber,
            String accountHolder,
            BigDecimal initialBalance,
            BigDecimal minimumBalance,
            BigDecimal interestRate) {

        super(accountNumber, accountHolder,
                initialBalance, minimumBalance);

        if (interestRate == null || interestRate.signum() < 0) {
            throw new IllegalArgumentException(
                    "Interest rate cannot be negative.");
        }

        this.interestRate = interestRate;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public BigDecimal calculateInterest() {
        return balance.multiply(interestRate)
                .divide(new BigDecimal("100"));
    }

    public void applyInterest() {
        balance = balance.add(calculateInterest());
    }
}