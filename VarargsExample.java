public class VarargsExample {
    // Method with varargs
    public static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    // Varargs with other parameters
    public static String concatenate(String separator, String... words) {
        if (words.length == 0) return "";

        StringBuilder result = new StringBuilder(words[0]);
        for (int i = 1; i < words.length; i++) {
            result.append(separator).append(words[i]);
        }
        return result.toString();
    }

    // Generic varargs
    public static <T> void printAll(T... items) {
        for (T item : items) {
            System.out.println("  - " + item);
        }
    }

    // Finding maximum with varargs
    public static int max(int first, int... rest) {
        int maximum = first;
        for (int num : rest) {
            if (num > maximum) {
                maximum = num;
            }
        }
        return maximum;
    }

    public static void main(String[] args) {
        System.out.println("=== Varargs (Variable Arguments) ===");

        // Calling with different number of arguments
        System.out.println("sum() = " + sum());
        System.out.println("sum(5) = " + sum(5));
        System.out.println("sum(1, 2, 3) = " + sum(1, 2, 3));
        System.out.println("sum(10, 20, 30, 40, 50) = " + sum(10, 20, 30, 40, 50));

        // Varargs with other parameters
        System.out.println("\nConcatenation:");
        System.out.println(concatenate(" ", "Hello", "World"));
        System.out.println(concatenate("-", "Java", "Python", "C++"));
        System.out.println(concatenate(", ", "Apple", "Banana", "Orange", "Grape"));

        // Generic varargs
        System.out.println("\nGeneric varargs (Integers):");
        printAll(1, 2, 3, 4, 5);

        System.out.println("\nGeneric varargs (Strings):");
        printAll("Alice", "Bob", "Charlie");

        // Finding maximum
        System.out.println("\nMaximum values:");
        System.out.println("max(5, 2, 8, 1, 9) = " + max(5, 2, 8, 1, 9));
        System.out.println("max(100) = " + max(100));
    }
}
