package model;

import java.math.BigDecimal;

public class CheckingAccount extends BankAccount {

    public CheckingAccount(
            String accountNumber,
            String accountHolder,
            BigDecimal initialBalance,
            BigDecimal minimumBalance) {

        super(accountNumber, accountHolder,
                initialBalance, minimumBalance);
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }
}