package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private final String type;
    private final String accountNumber;
    private final String relatedAccount;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    private final LocalDateTime dateTime;

    public Transaction(
            String type,
            String accountNumber,
            String relatedAccount,
            BigDecimal amount,
            BigDecimal balanceAfter) {

        this.type = type;
        this.accountNumber = accountNumber;
        this.relatedAccount = relatedAccount;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.dateTime = LocalDateTime.now();
    }

    public String toCsv() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        return dateTime.format(formatter) + ","
                + type + ","
                + accountNumber + ","
                + (relatedAccount == null ? "" : relatedAccount) + ","
                + amount.toPlainString() + ","
                + balanceAfter.toPlainString();
    }

    public String toString() {
        return dateTime + " | " + type
                + " | Account: " + accountNumber
                + " | Amount: " + amount
                + " | Balance: " + balanceAfter;
    }
}