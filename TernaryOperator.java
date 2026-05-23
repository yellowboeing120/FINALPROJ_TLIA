public class TernaryOperator {
    public static void main(String[] args) {
        System.out.println("=== Ternary Operator ===");

        // Basic ternary operator
        int a = 10, b = 20;
        int max = (a > b) ? a : b;
        System.out.println("Max of " + a + " and " + b + ": " + max);

        // Ternary with strings
        int age = 17;
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("\\nAge " + age + " is: " + status);

        // Nested ternary operators
        int score = 85;
        String grade = (score >= 90) ? "A" :
                       (score >= 80) ? "B" :
                       (score >= 70) ? "C" :
                       (score >= 60) ? "D" : "F";
        System.out.println("\\nScore " + score + " gets grade: " + grade);

        // Ternary in method calls
        int x = -5;
        System.out.println("\\nAbsolute value of " + x + ": " + ((x < 0) ? -x : x));

        // Ternary for null checking
        String name = null;
        String displayName = (name != null) ? name : "Guest";
        System.out.println("\\nDisplay name: " + displayName);
    }
}
