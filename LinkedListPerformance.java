import java.util.LinkedList;

public class LinkedListPerformance {
    public static void main(String[] args) {
        System.out.println("=== LinkedList Performance Test ===\n");

        // Create LinkedList with 100,000 elements
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i < 100000; i++) {
            list.add(i);
        }

        // Measure memory
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();
        long memoryBefore = runtime.totalMemory() - runtime.freeMemory();

        // Measure execution time for 10,000 random access operations
        long startTime = System.nanoTime();

        long sum = 0;
        for (int i = 0; i < 10000; i++) {
            int index = (int) (Math.random() * list.size());
            sum += list.get(index);
        }

        long endTime = System.nanoTime();
        long duration = endTime - startTime;

        // Measure memory after
        long memoryAfter = runtime.totalMemory() - runtime.freeMemory();
        long memoryUsed = memoryAfter - memoryBefore;

        // Display results
        System.out.println("Data Structure: LinkedList");
        System.out.println("Elements: 100,000");
        System.out.println("Random Access Operations: 10,000");
        System.out.println("---");
        System.out.println("Execution Time: " + String.format("%.2f", duration / 1_000_000.0) + " ms");
        System.out.println("Memory Footprint: ~" + (memoryUsed / 1024) + " KB");
        System.out.println("Average Time per Access: " + String.format("%.4f", duration / 10000.0 / 1000.0) + " μs");
        System.out.println("Sum (verification): " + sum);
    }
}
