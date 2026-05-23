import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class LambdaExpressions {
    public static void main(String[] args) {
        System.out.println("=== Lambda Expressions ===");

        // Simple lambda with no parameters
        Runnable hello = () -> System.out.println("Hello from lambda!");
        hello.run();

        // Lambda with one parameter
        Consumer<String> printer = (s) -> System.out.println("Message: " + s);
        printer.accept("Lambda expressions are cool!");

        // Lambda with multiple parameters
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("\n5 + 3 = " + add.apply(5, 3));

        // Lambda with block body
        BiFunction<Integer, Integer, Integer> max = (a, b) -> {
            if (a > b) {
                return a;
            } else {
                return b;
            }
        };
        System.out.println("Max of 10 and 20: " + max.apply(10, 20));

        // Lambda with collections
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        System.out.println("\nNames:");
        names.forEach(name -> System.out.println("  - " + name));

        // Lambda for filtering
        System.out.println("\nNames starting with 'C':");
        names.stream()
             .filter(name -> name.startsWith("C"))
             .forEach(name -> System.out.println("  - " + name));

        // Lambda for mapping
        System.out.println("\nName lengths:");
        names.stream()
             .map(name -> name.length())
             .forEach(len -> System.out.println("  Length: " + len));

        // Capturing variables from enclosing scope
        int multiplier = 10;  // Effectively final
        Function<Integer, Integer> multiply = (n) -> n * multiplier;
        System.out.println("\n5 * " + multiplier + " = " + multiply.apply(5));

        // Predicate lambda
        Predicate<Integer> isEven = (n) -> n % 2 == 0;
        System.out.println("\nIs 4 even? " + isEven.test(4));
        System.out.println("Is 7 even? " + isEven.test(7));

        // Supplier lambda
        Supplier<Double> randomValue = () -> Math.random();
        System.out.println("\nRandom value: " + randomValue.get());

        // Method reference (alternative to lambda)
        System.out.println("\nUsing method reference:");
        names.forEach(System.out::println);

        // Complex example: sorting with lambda
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);
        System.out.println("\nOriginal: " + numbers);
        numbers.sort((a, b) -> a - b);  // Ascending
        System.out.println("Sorted ascending: " + numbers);
        numbers.sort((a, b) -> b - a);  // Descending
        System.out.println("Sorted descending: " + numbers);
    }
}
