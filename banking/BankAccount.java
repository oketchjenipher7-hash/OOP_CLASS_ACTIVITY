package banking;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    public BankAccount() {
        accountNumber = "Not set";
        accountHolder = "Not set";
        accountType = "Savings";
        balance = 0;
    }

    public BankAccount(String accountNumber, String accountHolder, String accountType, double balance) {
        this.accountNumber = "Not set";
        this.accountHolder = "Not set";
        this.accountType = "Savings";
        this.balance = 0;

        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (balance < 0) {
            System.out.println("Error: Initial balance cannot be negative. Balance set to 0.");
        } else {
            this.balance = balance;
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.isEmpty()) {
            System.out.println("Error: Account number cannot be empty.");
        } else {
            this.accountNumber = accountNumber;
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.isEmpty()) {
            System.out.println("Error: Account holder cannot be empty.");
        } else {
            this.accountHolder = accountHolder;
        }
    }

    public void setAccountType(String accountType) {
        if (accountType.equals("Savings") || accountType.equals("Current")) {
            this.accountType = accountType;
        } else {
            System.out.println("Error: Account type must be Savings or Current.");
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Deposit must be a positive amount.");
        } else {
            balance = balance + amount;
            System.out.println("Deposited " + amount + ". New balance: " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal must be a positive amount.");
        } else if (amount > balance) {
            System.out.println("Error: Insufficient funds. Available balance: " + balance);
        } else {
            balance = balance - amount;
            System.out.println("Withdrew " + amount + ". New balance: " + balance);
        }
    }

    public void displayAccountDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : " + balance);
    }
}