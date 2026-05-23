public class ForLoops {
    public static void main(String[] args) {
        System.out.println("=== For Loops ===");

        // Traditional for loop
        System.out.println("Counting 1 to 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Counting backwards
        System.out.println("\\nCountdown from 5:");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Step by 2
        System.out.println("\\nEven numbers 0 to 10:");
        for (int i = 0; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Enhanced for-each loop with array
        System.out.println("\\nArray iteration:");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // For-each with String array
        System.out.println("\\nString array:");
        String[] names = {"Alice", "Bob", "Charlie"};
        for (String name : names) {
            System.out.println("  - " + name);
        }

        // Nested for loops
        System.out.println("\\nMultiplication table (3x3):");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print((i * j) + "\\t");
            }
            System.out.println();
        }

        // Multiple variables in for loop
        System.out.println("\\nMultiple variables:");
        for (int i = 0, j = 10; i < 5; i++, j--) {
            System.out.println("i=" + i + ", j=" + j);
        }
    }
}
