public class BitwiseOperators {
    public static void main(String[] args) {
        System.out.println("=== Bitwise Operators ===");

        int a = 5;   // Binary: 0101
        int b = 3;   // Binary: 0011

        System.out.println("a = " + a + " (binary: " + Integer.toBinaryString(a) + ")");
        System.out.println("b = " + b + " (binary: " + Integer.toBinaryString(b) + ")");

        // Bitwise AND
        System.out.println("\\na & b = " + (a & b) + " (binary: " + Integer.toBinaryString(a & b) + ")");

        // Bitwise OR
        System.out.println("a | b = " + (a | b) + " (binary: " + Integer.toBinaryString(a | b) + ")");

        // Bitwise XOR
        System.out.println("a ^ b = " + (a ^ b) + " (binary: " + Integer.toBinaryString(a ^ b) + ")");

        // Bitwise NOT
        System.out.println("~a = " + (~a));

        // Left shift
        System.out.println("\\na << 1 = " + (a << 1) + " (multiply by 2)");
        System.out.println("a << 2 = " + (a << 2) + " (multiply by 4)");

        // Right shift
        int c = 20;
        System.out.println("\\nc = " + c);
        System.out.println("c >> 1 = " + (c >> 1) + " (divide by 2)");
        System.out.println("c >> 2 = " + (c >> 2) + " (divide by 4)");

        // Unsigned right shift
        int negative = -8;
        System.out.println("\\nnegative = " + negative);
        System.out.println("negative >> 1 = " + (negative >> 1) + " (signed)");
        System.out.println("negative >>> 1 = " + (negative >>> 1) + " (unsigned)");
    }
}
