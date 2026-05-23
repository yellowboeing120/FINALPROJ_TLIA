public class TypeCasting {
    public static void main(String[] args) {
        System.out.println("=== Type Casting and Conversion ===");

        // Implicit casting (widening) - automatic
        int intVal = 100;
        long longVal = intVal;        // int -> long
        float floatVal = longVal;     // long -> float
        double doubleVal = floatVal;  // float -> double

        System.out.println("Implicit casting (widening):");
        System.out.println("int -> long: " + longVal);
        System.out.println("long -> float: " + floatVal);
        System.out.println("float -> double: " + doubleVal);

        // Explicit casting (narrowing) - requires cast operator
        double d = 9.78;
        int i = (int) d;              // Truncates decimal part

        long l = 1000L;
        int i2 = (int) l;             // Potential data loss

        System.out.println("\nExplicit casting (narrowing):");
        System.out.println("double " + d + " -> int: " + i);
        System.out.println("long " + l + " -> int: " + i2);

        // String to primitive conversion
        String numStr = "42";
        int parsedInt = Integer.parseInt(numStr);
        double parsedDouble = Double.parseDouble("3.14");

        System.out.println("\nString to primitive:");
        System.out.println("String \"42\" -> int: " + parsedInt);
        System.out.println("String \"3.14\" -> double: " + parsedDouble);

        // Primitive to String conversion
        int num = 123;
        String str1 = String.valueOf(num);
        String str2 = Integer.toString(num);
        String str3 = "" + num;  // Concatenation

        System.out.println("\nPrimitive to String:");
        System.out.println("String.valueOf(123): " + str1);
        System.out.println("Integer.toString(123): " + str2);
        System.out.println("Concatenation: " + str3);

        // Reference type casting
        Object obj = "Hello";  // Upcasting (implicit)
        String str = (String) obj;  // Downcasting (explicit)

        System.out.println("\nReference type casting:");
        System.out.println("Downcasted String: " + str);
        System.out.println("instanceof check: " + (obj instanceof String));
    }
}
