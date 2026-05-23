import java.io.*;

// Checked exception example
class ValidationException extends Exception {
    public ValidationException(String message) {
        super(message);
    }
}

// Unchecked exception example
class InvalidDataException extends RuntimeException {
    public InvalidDataException(String message) {
        super(message);
    }
}

class UserValidator {
    // Method that throws checked exception
    public void validateUserChecked(String username, String email) 
            throws ValidationException {
        if (username == null || username.isEmpty()) {
            throw new ValidationException("Username cannot be empty");
        }
        if (email == null || !email.contains("@")) {
            throw new ValidationException("Invalid email format");
        }
        System.out.println("User validation passed (checked)");
    }

    // Method that throws unchecked exception
    public void validateUserUnchecked(String username, String email) {
        if (username == null || username.isEmpty()) {
            throw new InvalidDataException("Username cannot be empty");
        }
        if (email == null || !email.contains("@")) {
            throw new InvalidDataException("Invalid email format");
        }
        System.out.println("User validation passed (unchecked)");
    }
}

public class CheckedVsUnchecked {
    public static void main(String[] args) {
        System.out.println("=== Checked vs Unchecked Exceptions ===");

        UserValidator validator = new UserValidator();

        // 1. Checked exception - must be caught or declared
        System.out.println("--- Checked Exception ---");
        try {
            validator.validateUserChecked("john", "john@email.com");
            validator.validateUserChecked("", "invalid");  // Will throw
        } catch (ValidationException e) {
            System.out.println("Validation error: " + e.getMessage());
        }

        // 2. Unchecked exception - optional to catch
        System.out.println("\n--- Unchecked Exception ---");
        try {
            validator.validateUserUnchecked("jane", "jane@email.com");
            validator.validateUserUnchecked(null, "test@email.com");  // Will throw
        } catch (InvalidDataException e) {
            System.out.println("Data error: " + e.getMessage());
        }

        // 3. Common checked exceptions
        System.out.println("\n--- Common Checked Exceptions ---");

        // IOException
        try {
            FileReader reader = new FileReader("nonexistent.txt");
        } catch (FileNotFoundException e) {
            System.out.println("FileNotFoundException: " + e.getMessage());
        }

        // InterruptedException
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println("InterruptedException: " + e.getMessage());
        }

        // 4. Common unchecked exceptions
        System.out.println("\n--- Common Unchecked Exceptions ---");

        // NullPointerException
        try {
            String str = null;
            str.length();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException caught");
        }

        // ArrayIndexOutOfBoundsException
        try {
            int[] arr = {1, 2, 3};
            int x = arr[10];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught");
        }

        // IllegalArgumentException
        try {
            setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException: " + e.getMessage());
        }

        // 5. Error class (unchecked, not meant to be caught)
        System.out.println("\n--- Error Class ---");
        try {
            // Simulate stack overflow (don't actually do this!)
            // recursiveMethod();
            System.out.println("Errors like StackOverflowError and OutOfMemoryError");
            System.out.println("are unchecked but should not be caught");
        } catch (Error e) {
            System.out.println("Caught Error: " + e.getMessage());
        }

        // 6. When to use checked vs unchecked
        System.out.println("\n--- Design Guidelines ---");
        System.out.println("Use CHECKED exceptions for:");
        System.out.println("  - Recoverable conditions");
        System.out.println("  - Expected exceptional conditions");
        System.out.println("  - When caller can reasonably handle it");
        System.out.println("  - Examples: IOException, SQLException");

        System.out.println("\nUse UNCHECKED exceptions for:");
        System.out.println("  - Programming errors");
        System.out.println("  - Precondition violations");
        System.out.println("  - Unrecoverable conditions");
        System.out.println("  - Examples: NullPointerException, IllegalArgumentException");

        System.out.println("\nChecked vs Unchecked demonstration completed");
    }

    static void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Invalid age: " + age);
        }
    }
}
