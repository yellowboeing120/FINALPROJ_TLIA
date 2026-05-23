public class AssertionsExample {
    // Method with precondition assertion
    public static int divide(int a, int b) {
        assert b != 0 : "Divisor must not be zero";
        return a / b;
    }

    // Method with postcondition assertion
    public static int[] sortArray(int[] arr) {
        // Sort the array
        java.util.Arrays.sort(arr);

        // Assert postcondition: array is sorted
        for (int i = 0; i < arr.length - 1; i++) {
            assert arr[i] <= arr[i + 1] : "Array not properly sorted";
        }

        return arr;
    }

    // Method with invariant assertion
    static class BankAccount {
        private double balance;

        public BankAccount(double initialBalance) {
            assert initialBalance >= 0 : "Initial balance cannot be negative";
            this.balance = initialBalance;
        }

        public void deposit(double amount) {
            assert amount > 0 : "Deposit amount must be positive";
            balance += amount;
            assert balance >= 0 : "Invariant violated: balance is negative";
        }

        public void withdraw(double amount) {
            assert amount > 0 : "Withdrawal amount must be positive";
            assert amount <= balance : "Insufficient funds";
            balance -= amount;
            assert balance >= 0 : "Invariant violated: balance is negative";
        }

        public double getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Assertions ===");
        System.out.println("Note: Run with -ea flag to enable assertions");
        System.out.println("Example: java -ea AssertionsExample\n");

        // Check if assertions are enabled
        boolean assertionsEnabled = false;
        assert assertionsEnabled = true;  // Intentional side effect

        if (assertionsEnabled) {
            System.out.println("✓ Assertions are ENABLED\n");
        } else {
            System.out.println("✗ Assertions are DISABLED");
            System.out.println("  Run with: java -ea AssertionsExample\n");
        }

        // 1. Simple assertion
        System.out.println("--- Simple Assertion ---");
        int x = 10;
        assert x > 0 : "x must be positive";
        System.out.println("x = " + x + " (assertion passed)");

        // 2. Assertion in method
        System.out.println("\n--- Assertion in Method ---");
        try {
            int result = divide(10, 2);
            System.out.println("10 / 2 = " + result);

            // This will fail if assertions are enabled
            // result = divide(10, 0);
        } catch (AssertionError e) {
            System.out.println("Assertion failed: " + e.getMessage());
        }

        // 3. Postcondition assertion
        System.out.println("\n--- Postcondition Assertion ---");
        int[] numbers = {5, 2, 8, 1, 9};
        System.out.println("Original: " + java.util.Arrays.toString(numbers));
        sortArray(numbers);
        System.out.println("Sorted: " + java.util.Arrays.toString(numbers));

        // 4. Class invariant assertion
        System.out.println("\n--- Class Invariant Assertion ---");
        BankAccount account = new BankAccount(1000);
        System.out.println("Initial balance: $" + account.getBalance());

        account.deposit(500);
        System.out.println("After deposit: $" + account.getBalance());

        account.withdraw(300);
        System.out.println("After withdrawal: $" + account.getBalance());

        // 5. Assertion with complex condition
        System.out.println("\n--- Complex Assertion ---");
        int[] arr = {1, 2, 3, 4, 5};
        assert arr.length > 0 && arr[0] > 0 : 
            "Array must be non-empty and first element positive";
        System.out.println("Array validation passed");

        // 6. Assertion in loop
        System.out.println("\n--- Assertion in Loop ---");
        for (int i = 0; i < 5; i++) {
            assert i >= 0 && i < 10 : "Loop index out of expected range";
            System.out.println("Iteration " + i);
        }

        // 7. Unreachable code assertion
        System.out.println("\n--- Unreachable Code Assertion ---");
        String status = "active";
        switch (status) {
            case "active":
                System.out.println("Status is active");
                break;
            case "inactive":
                System.out.println("Status is inactive");
                break;
            default:
                assert false : "Unexpected status: " + status;
        }

        System.out.println("\nAssertions demonstration completed");

        if (!assertionsEnabled) {
            System.out.println("\n⚠ To see assertions in action, run:");
            System.out.println("  java -ea AssertionsExample");
        }
    }
}
