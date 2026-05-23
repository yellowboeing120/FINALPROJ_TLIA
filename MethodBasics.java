public class MethodBasics {
    // Method with no parameters and no return
    public static void greet() {
        System.out.println("Hello, World!");
    }

    // Method with parameters and return value
    public static int add(int a, int b) {
        return a + b;
    }

    // Method with multiple parameters
    public static double calculateArea(double length, double width) {
        return length * width;
    }

    // Pass by value - primitives
    public static void modifyPrimitive(int x) {
        x = 100;  // Only modifies local copy
        System.out.println("Inside method: x = " + x);
    }

    // Pass by value - objects (reference copy)
    public static void modifyArray(int[] arr) {
        arr[0] = 999;  // Modifies the actual array
        System.out.println("Inside method: arr[0] = " + arr[0]);
    }

    // Method overloading
    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static int multiply(int a, int b, int c) {
        return a * b * c;
    }

    public static void main(String[] args) {
        System.out.println("=== Method Basics ===");

        // Calling methods
        greet();

        int sum = add(5, 3);
        System.out.println("\nSum: " + sum);

        double area = calculateArea(5.5, 3.2);
        System.out.println("Area: " + area);

        // Pass by value demonstration
        System.out.println("\n--- Pass by Value (Primitive) ---");
        int num = 10;
        System.out.println("Before method: num = " + num);
        modifyPrimitive(num);
        System.out.println("After method: num = " + num);  // Still 10

        System.out.println("\n--- Pass by Value (Object Reference) ---");
        int[] numbers = {1, 2, 3};
        System.out.println("Before method: numbers[0] = " + numbers[0]);
        modifyArray(numbers);
        System.out.println("After method: numbers[0] = " + numbers[0]);  // Changed to 999

        // Method overloading
        System.out.println("\n--- Method Overloading ---");
        System.out.println("multiply(3, 4) = " + multiply(3, 4));
        System.out.println("multiply(3.5, 2.0) = " + multiply(3.5, 2.0));
        System.out.println("multiply(2, 3, 4) = " + multiply(2, 3, 4));
    }
}
