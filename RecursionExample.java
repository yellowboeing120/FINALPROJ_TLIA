public class RecursionExample {
    // Simple recursion: factorial
    public static int factorial(int n) {
        // Base case
        if (n <= 1) {
            return 1;
        }
        // Recursive case
        return n * factorial(n - 1);
    }

    // Fibonacci sequence
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Sum of digits
    public static int sumDigits(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumDigits(n / 10);
    }

    // Power function
    public static int power(int base, int exponent) {
        if (exponent == 0) {
            return 1;
        }
        return base * power(base, exponent - 1);
    }

    // String reversal
    public static String reverse(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return reverse(str.substring(1)) + str.charAt(0);
    }

    // Binary search (recursive)
    public static int binarySearch(int[] arr, int target, int left, int right) {
        if (left > right) {
            return -1;  // Not found
        }

        int mid = left + (right - left) / 2;

        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] > target) {
            return binarySearch(arr, target, left, mid - 1);
        } else {
            return binarySearch(arr, target, mid + 1, right);
        }
    }

    // Tower of Hanoi
    public static void towerOfHanoi(int n, char from, char to, char aux) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
            return;
        }
        towerOfHanoi(n - 1, from, aux, to);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        towerOfHanoi(n - 1, aux, to, from);
    }

    public static void main(String[] args) {
        System.out.println("=== Recursion Examples ===");

        // Factorial
        System.out.println("Factorial of 5: " + factorial(5));
        System.out.println("Factorial of 7: " + factorial(7));

        // Fibonacci
        System.out.println("\nFibonacci sequence (first 10):");
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();

        // Sum of digits
        System.out.println("\nSum of digits in 12345: " + sumDigits(12345));

        // Power
        System.out.println("\n2^10 = " + power(2, 10));
        System.out.println("3^4 = " + power(3, 4));

        // String reversal
        System.out.println("\nReverse 'Hello': " + reverse("Hello"));
        System.out.println("Reverse 'Recursion': " + reverse("Recursion"));

        // Binary search
        int[] sortedArray = {1, 3, 5, 7, 9, 11, 13, 15};
        System.out.println("\nBinary search for 7: index " + 
            binarySearch(sortedArray, 7, 0, sortedArray.length - 1));
        System.out.println("Binary search for 10: index " + 
            binarySearch(sortedArray, 10, 0, sortedArray.length - 1));

        // Tower of Hanoi
        System.out.println("\nTower of Hanoi (3 disks):");
        towerOfHanoi(3, 'A', 'C', 'B');
    }
}
