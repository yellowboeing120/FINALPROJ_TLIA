public class IfElseStatements {
    public static void main(String[] args) {
        System.out.println("=== If-Else Statements ===");

        // Simple if statement
        int age = 20;
        if (age >= 18) {
            System.out.println("You are an adult");
        }

        // If-else statement
        int number = -5;
        if (number >= 0) {
            System.out.println("\\n" + number + " is positive");
        } else {
            System.out.println("\\n" + number + " is negative");
        }

        // If-else-if ladder
        int score = 85;
        if (score >= 90) {
            System.out.println("\\nGrade: A");
        } else if (score >= 80) {
            System.out.println("\\nGrade: B");
        } else if (score >= 70) {
            System.out.println("\\nGrade: C");
        } else if (score >= 60) {
            System.out.println("\\nGrade: D");
        } else {
            System.out.println("\\nGrade: F");
        }

        // Nested if statements
        int x = 10, y = 20;
        if (x > 0) {
            if (y > 0) {
                System.out.println("\\nBoth x and y are positive");
            }
        }

        // Complex conditions
        boolean hasTicket = true;
        int ticketAge = 25;
        if (hasTicket && ticketAge >= 18) {
            System.out.println("\\nEntry allowed");
        } else {
            System.out.println("\\nEntry denied");
        }
    }
}
