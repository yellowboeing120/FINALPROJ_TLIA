public class BooleanLogic {
    public static void main(String[] args) {
        System.out.println("=== Boolean Logic ===");

        // Relational operators
        int a = 10, b = 20;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a <= b: " + (a <= b));
        System.out.println("a >= b: " + (a >= b));

        // Logical operators
        boolean x = true, y = false;
        System.out.println("\\nx = " + x + ", y = " + y);
        System.out.println("x && y (AND): " + (x && y));
        System.out.println("x || y (OR): " + (x || y));
        System.out.println("!x (NOT): " + (!x));
        System.out.println("!y (NOT): " + (!y));

        // Short-circuit evaluation
        System.out.println("\\nShort-circuit evaluation:");
        int n = 0;
        boolean result = (n != 0) && (10 / n > 1);  // Second part not evaluated
        System.out.println("(n != 0) && (10 / n > 1): " + result + " (no division by zero!)");

        // Complex boolean expressions
        int age = 25;
        boolean hasLicense = true;
        boolean canDrive = (age >= 18) && hasLicense;
        System.out.println("\\nCan drive (age >= 18 && hasLicense): " + canDrive);

        // XOR operator
        System.out.println("\\nXOR operator:");
        System.out.println("true ^ false: " + (true ^ false));
        System.out.println("true ^ true: " + (true ^ true));
    }
}
