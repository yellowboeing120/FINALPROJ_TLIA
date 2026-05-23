// Custom checked exception
class InsufficientFundsException extends Exception {
    private double amount;
    private double balance;

    public InsufficientFundsException(double amount, double balance) {
        super("Insufficient funds: tried to withdraw $" + amount + 
              " but balance is $" + balance);
        this.amount = amount;
        this.balance = balance;
    }

    public double getAmount() { return amount; }
    public double getBalance() { return balance; }
    public double getShortfall() { return amount - balance; }
}

// Custom unchecked exception
class InvalidAccountException extends RuntimeException {
    private String accountNumber;

    public InvalidAccountException(String accountNumber) {
        super("Invalid account number: " + accountNumber);
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() { return accountNumber; }
}

// Custom exception with cause
class TransactionFailedException extends Exception {
    private String transactionId;

    public TransactionFailedException(String transactionId, String message, Throwable cause) {
        super(message, cause);
        this.transactionId = transactionId;
    }

    public String getTransactionId() { return transactionId; }
}

// Business logic class
class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        if (accountNumber == null || accountNumber.isEmpty()) {
            throw new InvalidAccountException(accountNumber);
        }
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(amount, balance);
        }
        balance -= amount;
        System.out.println("Withdrew $" + amount + ", new balance: $" + balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        System.out.println("Deposited $" + amount + ", new balance: $" + balance);
    }

    public double getBalance() { return balance; }
    public String getAccountNumber() { return accountNumber; }
}

public class CustomExceptions {
    public static void main(String[] args) {
        System.out.println("=== Custom Exceptions ===");

        // 1. Using custom checked exception
        System.out.println("--- Custom Checked Exception ---");
        BankAccount account = new BankAccount("ACC-001", 1000);

        try {
            account.withdraw(500);
            account.withdraw(700);  // Will throw InsufficientFundsException
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Shortfall: $" + e.getShortfall());
        }

        // 2. Using custom unchecked exception
        System.out.println("\n--- Custom Unchecked Exception ---");
        try {
            BankAccount invalidAccount = new BankAccount("", 100);
        } catch (InvalidAccountException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Invalid account: " + e.getAccountNumber());
        }

        // 3. Exception with cause
        System.out.println("\n--- Exception with Cause ---");
        try {
            processTransaction("TXN-123");
        } catch (TransactionFailedException e) {
            System.out.println("Transaction failed: " + e.getMessage());
            System.out.println("Transaction ID: " + e.getTransactionId());
            System.out.println("Root cause: " + e.getCause().getMessage());
        }

        // 4. Multiple custom exceptions
        System.out.println("\n--- Multiple Custom Exceptions ---");
        try {
            performBankingOperations();
        } catch (InsufficientFundsException e) {
            System.out.println("Insufficient funds: " + e.getMessage());
        } catch (InvalidAccountException e) {
            System.out.println("Invalid account: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }

        System.out.println("\nCustom exceptions demonstration completed");
    }

    static void processTransaction(String txnId) throws TransactionFailedException {
        try {
            // Simulate database error
            throw new RuntimeException("Database connection failed");
        } catch (RuntimeException e) {
            throw new TransactionFailedException(txnId, 
                "Failed to process transaction", e);
        }
    }

    static void performBankingOperations() throws InsufficientFundsException {
        BankAccount acc = new BankAccount("ACC-002", 500);
        acc.withdraw(600);  // Throws exception
    }
}
