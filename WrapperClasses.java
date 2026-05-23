public class WrapperClasses {
    public static void main(String[] args) {
        // Wrapper classes (Reference types)
        Integer intObj = 100;           // Autoboxing: int -> Integer
        Double doubleObj = 3.14;        // Autoboxing: double -> Double
        Boolean boolObj = true;         // Autoboxing: boolean -> Boolean
        Character charObj = 'Z';        // Autoboxing: char -> Character

        // Unboxing: Object -> primitive
        int primitiveInt = intObj;      // Automatic unboxing
        double primitiveDouble = doubleObj;

        // Null reference (only possible with objects, not primitives)
        Integer nullableInt = null;

        System.out.println("=== Wrapper Classes & Autoboxing ===");
        System.out.println("Integer object: " + intObj);
        System.out.println("Unboxed int: " + primitiveInt);
        System.out.println("Nullable Integer: " + nullableInt);

        // Utility methods from wrapper classes
        System.out.println("\nWrapper class utilities:");
        System.out.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("Parse string to int: " + Integer.parseInt("42"));
        System.out.println("Compare integers: " + Integer.compare(10, 20));
    }
}
