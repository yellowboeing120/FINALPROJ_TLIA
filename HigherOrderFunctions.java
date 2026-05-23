import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class HigherOrderFunctions {
    // Function that takes a function as parameter
    public static int operate(int a, int b, BiFunction<Integer, Integer, Integer> operation) {
        return operation.apply(a, b);
    }

    // Function that returns a function
    public static Function<Integer, Integer> createMultiplier(int factor) {
        return (n) -> n * factor;
    }

    // Function that takes and returns functions
    public static Function<Integer, Integer> compose(
            Function<Integer, Integer> f1,
            Function<Integer, Integer> f2) {
        return (x) -> f1.apply(f2.apply(x));
    }

    // Map function (applies function to each element)
    public static <T, R> List<R> map(List<T> list, Function<T, R> mapper) {
        return list.stream().map(mapper).toList();
    }

    // Filter function
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        return list.stream().filter(predicate).toList();
    }

    // Reduce function
    public static <T> T reduce(List<T> list, T identity, BinaryOperator<T> accumulator) {
        T result = identity;
        for (T item : list) {
            result = accumulator.apply(result, item);
        }
        return result;
    }

    // Curry function (convert multi-arg function to chain of single-arg functions)
    public static Function<Integer, Function<Integer, Integer>> curriedAdd() {
        return a -> b -> a + b;
    }

    public static void main(String[] args) {
        System.out.println("=== Higher-Order Functions ===");

        // Function as parameter
        System.out.println("operate(10, 5, add): " + 
            operate(10, 5, (a, b) -> a + b));
        System.out.println("operate(10, 5, multiply): " + 
            operate(10, 5, (a, b) -> a * b));
        System.out.println("operate(10, 5, max): " + 
            operate(10, 5, (a, b) -> Math.max(a, b)));

        // Function that returns function
        System.out.println("\n--- Function Factory ---");
        Function<Integer, Integer> doubleFunc = createMultiplier(2);
        Function<Integer, Integer> triple = createMultiplier(3);
        System.out.println("double(5) = " + doubleFunc.apply(5));
        System.out.println("triple(5) = " + triple.apply(5));

        // Function composition
        System.out.println("\n--- Function Composition ---");
        Function<Integer, Integer> addTwo = x -> x + 2;
        Function<Integer, Integer> multiplyByThree = x -> x * 3;
        Function<Integer, Integer> composed = compose(multiplyByThree, addTwo);
        System.out.println("(5 + 2) * 3 = " + composed.apply(5));

        // Map
        System.out.println("\n--- Map ---");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> squared = map(numbers, x -> x * x);
        System.out.println("Original: " + numbers);
        System.out.println("Squared: " + squared);

        List<String> words = Arrays.asList("hello", "world", "java");
        List<Integer> lengths = map(words, String::length);
        System.out.println("Words: " + words);
        System.out.println("Lengths: " + lengths);

        // Filter
        System.out.println("\n--- Filter ---");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evens = filter(nums, n -> n % 2 == 0);
        System.out.println("All numbers: " + nums);
        System.out.println("Even numbers: " + evens);

        // Reduce
        System.out.println("\n--- Reduce ---");
        List<Integer> values = Arrays.asList(1, 2, 3, 4, 5);
        int sum = reduce(values, 0, (a, b) -> a + b);
        int product = reduce(values, 1, (a, b) -> a * b);
        System.out.println("Values: " + values);
        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);

        // Currying
        System.out.println("\n--- Currying ---");
        Function<Integer, Function<Integer, Integer>> curriedAddFunc = curriedAdd();
        Function<Integer, Integer> addFive = curriedAddFunc.apply(5);
        System.out.println("addFive(3) = " + addFive.apply(3));
        System.out.println("curriedAdd(10)(20) = " + curriedAddFunc.apply(10).apply(20));
    }
}
