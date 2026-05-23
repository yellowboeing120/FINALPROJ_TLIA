public class BreakContinue {
    public static void main(String[] args) {
        System.out.println("=== Break and Continue ===");

        // Break statement
        System.out.println("Break example (stop at 5):");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Breaking at " + i);
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // Continue statement
        System.out.println("\\nContinue example (skip even numbers):");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;  // Skip even numbers
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // Break in nested loops
        System.out.println("\\nBreak in nested loop:");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Breaking inner loop at i=" + i + ", j=" + j);
                    break;
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }

        // Labeled break (break outer loop)
        System.out.println("\\nLabeled break:");
        outer: for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Breaking outer loop at i=" + i + ", j=" + j);
                    break outer;
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }

        // Continue in while loop
        System.out.println("\\nContinue in while loop (skip multiples of 3):");
        int n = 0;
        while (n < 10) {
            n++;
            if (n % 3 == 0) {
                continue;
            }
            System.out.print(n + " ");
        }
        System.out.println();

        // Practical example: finding first prime
        System.out.println("\\nFind first prime after 20:");
        int num = 21;
        while (true) {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println("First prime after 20: " + num);
                break;
            }
            num++;
        }
    }
}
