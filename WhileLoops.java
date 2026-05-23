public class WhileLoops {
    public static void main(String[] args) {
        System.out.println("=== While and Do-While Loops ===");

        // Basic while loop
        System.out.println("While loop (1 to 5):");
        int i = 1;
        while (i <= 5) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        // While loop with condition
        System.out.println("\\nSum until > 50:");
        int sum = 0;
        int num = 1;
        while (sum <= 50) {
            sum += num;
            System.out.println("Added " + num + ", sum = " + sum);
            num++;
        }

        // Do-while loop (executes at least once)
        System.out.println("\\nDo-while loop:");
        int count = 1;
        do {
            System.out.println("Count: " + count);
            count++;
        } while (count <= 3);

        // Do-while with false condition (still executes once)
        System.out.println("\\nDo-while with false condition:");
        int x = 10;
        do {
            System.out.println("This executes once even though x > 5");
        } while (x < 5);

        // Input validation pattern (simulated)
        System.out.println("\\nInput validation pattern:");
        int attempts = 0;
        int maxAttempts = 3;
        boolean valid = false;
        do {
            attempts++;
            System.out.println("Attempt " + attempts);
            // Simulate validation
            if (attempts == 2) {
                valid = true;
                System.out.println("Valid input received!");
            }
        } while (!valid && attempts < maxAttempts);

        // Infinite loop with break
        System.out.println("\\nInfinite loop with break:");
        int counter = 0;
        while (true) {
            counter++;
            System.out.println("Iteration: " + counter);
            if (counter >= 3) {
                System.out.println("Breaking out of loop");
                break;
            }
        }
    }
}
