public class BasicExceptions {
    public static void main(String[] args) {
        System.out.println("=== Basic Exception Handling ===");

        // 1. Simple try-catch
        System.out.println("--- Simple try-catch ---");
        try {
            int result = 10 / 0;  // ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
            System.out.println("Exception message: " + e.getMessage());
        }

        // 2. Multiple catch blocks
        System.out.println("\n--- Multiple catch blocks ---");
        try {
            String str = null;
            System.out.println(str.length());  // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Error: Null pointer encountered");
        } catch (Exception e) {
            System.out.println("Error: General exception");
        }

        // 3. try-catch-finally
        System.out.println("\n--- try-catch-finally ---");
        try {
            int[] array = {1, 2, 3};
            System.out.println("Accessing index 5: " + array[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index out of bounds");
        } finally {
            System.out.println("Finally block always executes");
        }

        // 4. Catching multiple exceptions (Java 7+)
        System.out.println("\n--- Multi-catch ---");
        try {
            String numStr = "abc";
            int num = Integer.parseInt(numStr);
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("Error: " + e.getClass().getSimpleName());
        }

        // 5. Exception propagation
        System.out.println("\n--- Exception propagation ---");
        try {
            methodThatThrows();
        } catch (Exception e) {
            System.out.println("Caught in main: " + e.getMessage());
        }

        // 6. Getting exception details
        System.out.println("\n--- Exception details ---");
        try {
            int[] arr = new int[-5];  // NegativeArraySizeException
        } catch (Exception e) {
            System.out.println("Exception type: " + e.getClass().getName());
            System.out.println("Message: " + e.getMessage());
            System.out.println("Stack trace:");
            e.printStackTrace();
        }

        System.out.println("\nProgram continues after exception handling");
    }

    static void methodThatThrows() {
        throw new RuntimeException("Exception from method");
    }
}
