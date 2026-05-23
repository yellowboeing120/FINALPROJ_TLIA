public class BasicEncapsulation {
    // Encapsulated class
    static class BankAccount {
        // Private fields (data hiding)
        private String accountNumber;
        private String ownerName;
        private double balance;

        // Constructor
        public BankAccount(String accountNumber, String ownerName, double initialBalance) {
            this.accountNumber = accountNumber;
            this.ownerName = ownerName;
            this.balance = initialBalance;
        }

        // Public getter methods
        public String getAccountNumber() {
            return accountNumber;
        }

        public String getOwnerName() {
            return ownerName;
        }

        public double getBalance() {
            return balance;
        }

        // Public setter with validation
        public void setOwnerName(String ownerName) {
            if (ownerName != null && !ownerName.trim().isEmpty()) {
                this.ownerName = ownerName;
            } else {
                System.out.println("Invalid name");
            }
        }

        // Public methods for controlled operations
        public boolean deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                return true;
            }
            return false;
        }

        public boolean withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                return true;
            }
            return false;
        }

        // Private helper method
        private void logTransaction(String type, double amount) {
            System.out.println("[LOG] " + type + ": $" + amount);
        }

        public void displayInfo() {
            System.out.println("Account: " + accountNumber);
            System.out.println("Owner: " + ownerName);
            System.out.println("Balance: $" + balance);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Basic Encapsulation ===");

        // Create account
        BankAccount account = new BankAccount("ACC001", "John Doe", 1000.0);

        // Access through public methods only
        account.displayInfo();

        // Cannot access private fields directly
        // account.balance = 5000;  // Compilation error

        // Controlled access through methods
        System.out.println("\nDepositing $500...");
        account.deposit(500);
        System.out.println("New balance: $" + account.getBalance());

        System.out.println("\nWithdrawing $200...");
        account.withdraw(200);
        System.out.println("New balance: $" + account.getBalance());

        // Validation in action
        System.out.println("\nAttempting invalid withdrawal...");
        boolean success = account.withdraw(5000);
        System.out.println("Withdrawal successful: " + success);

        // Setter with validation
        System.out.println("\nChanging owner name...");
        account.setOwnerName("Jane Doe");
        account.displayInfo();
    }
}
