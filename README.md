# Bank Transaction Manager

A console-based banking application developed in Java. It supports savings and checking accounts, account transactions, and CSV account statements.

## Features

- View available bank accounts and their balances
- Deposit money into an account
- Withdraw money with balance validation
- Transfer money between accounts
- Apply account-specific rules, including minimum-balance validation
- Record deposits, withdrawals, and transfers in transaction history
- Export an account’s transaction statement to a CSV file
- Handle errors such as account-not-found and insufficient-funds situations

## Technologies

- Java
- Java Collections
- `BigDecimal` for monetary values
- CSV file handling
- Visual Studio Code

## Project Structure

```text
BankTransactionManager/
├── src/
│   ├── model/
│   ├── repository/
│   ├── service/
│   └── ui/
├── statements/
├── screenshots/
├── README.md
└── .gitignore
```

## Run the Project

Open the project folder in Visual Studio Code. Open a PowerShell terminal in the project’s root folder.

Compile the Java source files:

```powershell
$files = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

Run the application:

```powershell
java -cp out ui.BankApplication
```

## Using the Application

When the application starts, the menu provides these options:

1. View Accounts
2. Deposit
3. Withdraw
4. Transfer
5. Export Statement
6. Exit

For example, select **5** to export a statement, then enter an account number such as `1001`. The CSV statement is saved in the `statements` folder.

## Screenshots

### Main Menu

![Banking menu](screenshots/menu.png)

### View Accounts

![Account list](screenshots/accounts.png)

### Deposit

![Deposit transaction](screenshots/Deposit.png)

### Transfer

![Transfer transaction](screenshots/Transfer.png)

### Transaction History

![CSV transaction history](screenshots/transaction-history.png)

### Export Account Statement

![Export statement](screenshots/export-statement.png)

## Sample Account Statement

The exported CSV file contains the columns:

```text
Date,Type,Account,Related Account,Amount,Balance
```

Statements are saved with the account number in the filename, for example:

```text
statements/account_statement_1001.csv
```

## Author

Created as a Java programming project.
