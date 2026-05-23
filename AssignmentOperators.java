public class AssignmentOperators {
    public static void main(String[] args) {
        System.out.println("=== Assignment Operators ===");

        // Simple assignment
        int x = 10;
        System.out.println("Initial value: x = " + x);

        // Compound assignment operators
        x += 5;  // x = x + 5
        System.out.println("After x += 5: " + x);

        x -= 3;  // x = x - 3
        System.out.println("After x -= 3: " + x);

        x *= 2;  // x = x * 2
        System.out.println("After x *= 2: " + x);

        x /= 4;  // x = x / 4
        System.out.println("After x /= 4: " + x);

        x %= 3;  // x = x % 3
        System.out.println("After x %= 3: " + x);

        // Increment and decrement
        int a = 5;
        System.out.println("\\nIncrement/Decrement:");
        System.out.println("a = " + a);
        System.out.println("a++ (post-increment): " + (a++));  // Returns 5, then increments
        System.out.println("After post-increment: a = " + a);
        System.out.println("++a (pre-increment): " + (++a));   // Increments, then returns 7
        System.out.println("a-- (post-decrement): " + (a--));  // Returns 7, then decrements
        System.out.println("--a (pre-decrement): " + (--a));   // Decrements, then returns 5

        // Multiple assignments
        int p, q, r;
        p = q = r = 100;  // Right-to-left associativity
        System.out.println("\\nMultiple assignment: p = q = r = " + p);
    }
}
