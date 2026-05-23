public class ArithmeticExpressions {
    public static void main(String[] args) {
        System.out.println("=== Arithmetic Expressions ===");

        // Basic arithmetic operators
        int a = 10, b = 3;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Addition: a + b = " + (a + b));
        System.out.println("Subtraction: a - b = " + (a - b));
        System.out.println("Multiplication: a * b = " + (a * b));
        System.out.println("Division: a / b = " + (a / b));  // Integer division
        System.out.println("Modulus: a % b = " + (a % b));

        // Floating-point division
        double x = 10.0, y = 3.0;
        System.out.println("\\nFloating-point division: " + x + " / " + y + " = " + (x / y));

        // Operator precedence
        int result = 2 + 3 * 4;  // Multiplication first
        System.out.println("\\nOperator precedence: 2 + 3 * 4 = " + result);
        int result2 = (2 + 3) * 4;  // Parentheses override
        System.out.println("With parentheses: (2 + 3) * 4 = " + result2);

        // Compound expressions
        int complex = (a + b) * (a - b) / 2;
        System.out.println("\\nComplex: (a + b) * (a - b) / 2 = " + complex);
    }
}
