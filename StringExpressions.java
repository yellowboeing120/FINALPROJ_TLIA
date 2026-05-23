public class StringExpressions {
    public static void main(String[] args) {
        System.out.println("=== String Concatenation ===");

        // Basic concatenation
        String firstName = "John";
        String lastName = "Doe";
        String fullName = firstName + " " + lastName;
        System.out.println("Full name: " + fullName);

        // Concatenation with numbers
        int age = 25;
        String message = "Age: " + age;
        System.out.println(message);

        // Order of evaluation matters
        System.out.println("\\nOrder of evaluation:");
        System.out.println("Result: " + 1 + 2);        // "Result: 12" (string concat)
        System.out.println("Result: " + (1 + 2));      // "Result: 3" (arithmetic first)
        System.out.println(1 + 2 + " Result");        // "3 Result" (left-to-right)

        // StringBuilder for efficient concatenation
        StringBuilder sb = new StringBuilder();
        sb.append("Hello");
        sb.append(" ");
        sb.append("World");
        System.out.println("\\nStringBuilder: " + sb.toString());

        // String formatting
        String formatted = String.format("Name: %s, Age: %d, GPA: %.2f", "Alice", 20, 3.85);
        System.out.println("\\nFormatted: " + formatted);
    }
}
