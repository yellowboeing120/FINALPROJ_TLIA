import java.io.*;
import java.util.*;

public class ExceptionBestPractices {

    // ❌ BAD: Catching generic Exception
    static void badPractice1() {
        try {
            int result = 10 / 0;
        } catch (Exception e) {  // Too broad!
            System.out.println("Error occurred");
        }
    }

    // ✅ GOOD: Catching specific exception
    static void goodPractice1() {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {  // Specific!
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }
    }

    // ❌ BAD: Empty catch block
    static void badPractice2() {
        try {
            int[] arr = new int[-1];
        } catch (NegativeArraySizeException e) {
            // Silent failure - very bad!
        }
    }

    // ✅ GOOD: Proper error handling
    static void goodPractice2() {
        try {
            int[] arr = new int[-1];
        } catch (NegativeArraySizeException e) {
            System.err.println("Error creating array: " + e.getMessage());
            e.printStackTrace();
            // Or log it, or rethrow, but don't ignore!
        }
    }

    // ❌ BAD: Throwing generic Exception
    static void badPractice3() throws Exception {
        throw new Exception("Something went wrong");
    }

    // ✅ GOOD: Throwing specific exception
    static void goodPractice3() throws IllegalArgumentException {
        throw new IllegalArgumentException("Invalid argument provided");
    }

    // ❌ BAD: Not closing resources
    static void badPractice4() {
        try {
            FileWriter writer = new FileWriter("file.txt");
            writer.write("data");
            // Forgot to close! Resource leak!
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ✅ GOOD: Using try-with-resources
    static void goodPractice4() {
        try (FileWriter writer = new FileWriter("file.txt")) {
            writer.write("data");
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }

    // ❌ BAD: Losing original exception
    static void badPractice5() throws Exception {
        try {
            riskyOperation();
        } catch (IOException e) {
            throw new Exception("Operation failed");  // Lost original cause!
        }
    }

    // ✅ GOOD: Preserving exception chain
    static void goodPractice5() throws Exception {
        try {
            riskyOperation();
        } catch (IOException e) {
            throw new Exception("Operation failed", e);  // Preserved cause!
        }
    }

    // ❌ BAD: Using exceptions for control flow
    static int badPractice6(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return 0;  // Using exception for normal flow
        }
    }

    // ✅ GOOD: Validating before operation
    static int goodPractice6(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format: " + str);
            return 0;
        }
    }

    // ✅ GOOD: Documenting exceptions
    /**
     * Processes user data.
     * 
     * @param userId the user ID to process
     * @throws IllegalArgumentException if userId is null or empty
     * @throws IOException if data cannot be read
     */
    static void goodPractice7(String userId) throws IOException {
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        // Process user data
    }

    // ✅ GOOD: Fail fast
    static void goodPractice8(String name, int age) {
        // Validate immediately
        Objects.requireNonNull(name, "Name cannot be null");
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        // Continue with valid data
    }

    public static void main(String[] args) {
        System.out.println("=== Exception Best Practices ===");

        // 1. Specific vs Generic exceptions
        System.out.println("--- Specific Exceptions ---");
        System.out.println("❌ Bad: Catching generic Exception");
        badPractice1();
        System.out.println("✅ Good: Catching specific exception");
        goodPractice1();

        // 2. Empty catch blocks
        System.out.println("\n--- Empty Catch Blocks ---");
        System.out.println("❌ Bad: Empty catch block (silent failure)");
        badPractice2();
        System.out.println("✅ Good: Proper error handling");
        goodPractice2();

        // 3. Resource management
        System.out.println("\n--- Resource Management ---");
        System.out.println("✅ Good: Using try-with-resources");
        goodPractice4();

        // 4. Exception chaining
        System.out.println("\n--- Exception Chaining ---");
        try {
            System.out.println("✅ Good: Preserving exception chain");
            goodPractice5();
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("Caused by: " + e.getCause().getClass().getSimpleName());
            }
        }

        // 5. Control flow
        System.out.println("\n--- Control Flow ---");
        System.out.println("❌ Bad: " + badPractice6("abc"));
        System.out.println("✅ Good: " + goodPractice6("abc"));

        // 6. Fail fast
        System.out.println("\n--- Fail Fast ---");
        try {
            goodPractice8("John", 25);
            System.out.println("✅ Valid input accepted");
            goodPractice8(null, 25);
        } catch (Exception e) {
            System.out.println("✅ Invalid input rejected: " + e.getMessage());
        }

        // Summary
        System.out.println("\n=== Best Practices Summary ===");
        System.out.println("1. Catch specific exceptions, not generic Exception");
        System.out.println("2. Never use empty catch blocks");
        System.out.println("3. Use try-with-resources for automatic cleanup");
        System.out.println("4. Preserve exception chains with causes");
        System.out.println("5. Don't use exceptions for control flow");
        System.out.println("6. Document exceptions in Javadoc");
        System.out.println("7. Fail fast with validation");
        System.out.println("8. Provide meaningful error messages");
        System.out.println("9. Log exceptions appropriately");
        System.out.println("10. Clean up resources in finally or try-with-resources");

        System.out.println("\nException best practices demonstration completed");
    }

    static void riskyOperation() throws IOException {
        throw new IOException("Simulated IO error");
    }
}
