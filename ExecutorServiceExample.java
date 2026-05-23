import java.util.concurrent.*;
import java.util.ArrayList;
import java.util.List;

public class ExecutorServiceExample {
    // Task that returns a result
    static class CalculationTask implements Callable<Integer> {
        private int number;

        public CalculationTask(int number) {
            this.number = number;
        }

        @Override
        public Integer call() throws Exception {
            System.out.println(Thread.currentThread().getName() + 
                             " calculating square of " + number);
            Thread.sleep(1000);  // Simulate work
            return number * number;
        }
    }

    // Simple runnable task
    static class PrintTask implements Runnable {
        private String message;

        public PrintTask(String message) {
            this.message = message;
        }

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName() + ": " + message);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== ExecutorService and Thread Pools ===");

        // 1. Fixed Thread Pool
        System.out.println("--- Fixed Thread Pool (3 threads) ---");
        ExecutorService fixedPool = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 6; i++) {
            fixedPool.execute(new PrintTask("Task " + i));
        }

        fixedPool.shutdown();
        try {
            fixedPool.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 2. Cached Thread Pool
        System.out.println("\n--- Cached Thread Pool ---");
        ExecutorService cachedPool = Executors.newCachedThreadPool();

        for (int i = 1; i <= 5; i++) {
            cachedPool.execute(new PrintTask("Cached Task " + i));
        }

        cachedPool.shutdown();
        try {
            cachedPool.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 3. Single Thread Executor
        System.out.println("\n--- Single Thread Executor ---");
        ExecutorService singleExecutor = Executors.newSingleThreadExecutor();

        for (int i = 1; i <= 3; i++) {
            singleExecutor.execute(new PrintTask("Sequential Task " + i));
        }

        singleExecutor.shutdown();
        try {
            singleExecutor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 4. Callable and Future
        System.out.println("\n--- Callable with Future ---");
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<Integer>> futures = new ArrayList<>();

        // Submit tasks that return results
        for (int i = 1; i <= 5; i++) {
            Future<Integer> future = executor.submit(new CalculationTask(i));
            futures.add(future);
        }

        // Get results
        System.out.println("\nResults:");
        for (int i = 0; i < futures.size(); i++) {
            try {
                Integer result = futures.get(i).get();  // Blocking call
                System.out.println("Task " + (i + 1) + " result: " + result);
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }

        executor.shutdown();

        // 5. Scheduled Executor
        System.out.println("\n--- Scheduled Executor ---");
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        // Schedule task with delay
        scheduler.schedule(() -> {
            System.out.println("Task executed after 2 seconds");
        }, 2, TimeUnit.SECONDS);

        // Schedule repeating task
        scheduler.scheduleAtFixedRate(() -> {
            System.out.println("Repeating task at " + System.currentTimeMillis());
        }, 1, 1, TimeUnit.SECONDS);

        // Let it run for a bit
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        scheduler.shutdown();

        System.out.println("\nAll executors completed");
    }
}
