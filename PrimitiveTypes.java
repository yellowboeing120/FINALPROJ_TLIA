public class PrimitiveTypes {
    public static void main(String[] args) {
        // Integer types
        byte byteVar = 127;              // 8-bit: -128 to 127
        short shortVar = 32000;          // 16-bit: -32,768 to 32,767
        int intVar = 2147483647;         // 32-bit: -2^31 to 2^31-1
        long longVar = 9223372036854775807L; // 64-bit: -2^63 to 2^63-1

        // Floating-point types
        float floatVar = 3.14f;          // 32-bit IEEE 754
        double doubleVar = 3.14159265359; // 64-bit IEEE 754

        // Character and boolean
        char charVar = 'A';              // 16-bit Unicode character
        boolean boolVar = true;          // true or false

        System.out.println("=== Primitive Data Types ===");
        System.out.println("byte: " + byteVar + " (size: 1 byte)");
        System.out.println("short: " + shortVar + " (size: 2 bytes)");
        System.out.println("int: " + intVar + " (size: 4 bytes)");
        System.out.println("long: " + longVar + " (size: 8 bytes)");
        System.out.println("float: " + floatVar + " (size: 4 bytes)");
        System.out.println("double: " + doubleVar + " (size: 8 bytes)");
        System.out.println("char: " + charVar + " (size: 2 bytes)");
        System.out.println("boolean: " + boolVar + " (size: JVM dependent)");
    }
}
