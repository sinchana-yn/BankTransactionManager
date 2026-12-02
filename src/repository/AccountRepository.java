package repository;

import model.BankAccount;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class AccountRepository {

    private final Map<String, BankAccount> accounts =
            new LinkedHashMap<>();

    public void addAccount(BankAccount account) {
        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException(
                    "Account number already exists.");
        }

        accounts.put(account.getAccountNumber(), account);
    }

    public BankAccount findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public Collection<BankAccount> getAllAccounts() {
        return accounts.values();
    }

    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }
}