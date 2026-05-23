import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class MethodReferences {
    // Static method for reference
    public static int square(int n) {
        return n * n;
    }

    // Instance method
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method for string processing
    public static String toUpperCase(String s) {
        return s.toUpperCase();
    }

    public static void main(String[] args) {
        System.out.println("=== Method References ===");

        // 1. Static method reference
        System.out.println("--- Static Method Reference ---");
        Function<Integer, Integer> squareFunc = MethodReferences::square;
        System.out.println("square(5) = " + squareFunc.apply(5));

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println("Original: " + numbers);
        numbers.stream()
               .map(MethodReferences::square)
               .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 2. Instance method reference (bound)
        System.out.println("\n--- Instance Method Reference (Bound) ---");
        MethodReferences obj = new MethodReferences();
        BiFunction<Integer, Integer, Integer> multiplyFunc = obj::multiply;
        System.out.println("multiply(3, 4) = " + multiplyFunc.apply(3, 4));

        // 3. Instance method reference (unbound)
        System.out.println("\n--- Instance Method Reference (Unbound) ---");
        Function<String, String> upperFunc = String::toUpperCase;
        System.out.println("toUpperCase('hello') = " + upperFunc.apply("hello"));

        List<String> words = Arrays.asList("java", "python", "javascript");
        System.out.println("Original: " + words);
        words.stream()
             .map(String::toUpperCase)
             .forEach(System.out::println);

        // 4. Constructor reference
        System.out.println("\n--- Constructor Reference ---");
        Supplier<StringBuilder> sbSupplier = StringBuilder::new;
        StringBuilder sb = sbSupplier.get();
        sb.append("Created with constructor reference");
        System.out.println(sb);

        Function<String, StringBuilder> sbFunc = StringBuilder::new;
        StringBuilder sb2 = sbFunc.apply("Hello");
        System.out.println(sb2);

        // Practical examples
        System.out.println("\n--- Practical Examples ---");

        // Printing with method reference
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        System.out.println("Names:");
        names.forEach(System.out::println);

        // Sorting with method reference
        List<String> fruits = Arrays.asList("banana", "apple", "cherry");
        System.out.println("\nBefore sort: " + fruits);
        fruits.sort(String::compareToIgnoreCase);
        System.out.println("After sort: " + fruits);

        // Comparison: Lambda vs Method Reference
        System.out.println("\n--- Lambda vs Method Reference ---");

        // Lambda
        numbers.stream()
               .map(n -> Math.abs(n))
               .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // Method reference (cleaner)
        numbers.stream()
               .map(Math::abs)
               .forEach(System.out::print);
        System.out.println();
    }
}
