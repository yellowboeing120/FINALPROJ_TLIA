import java.util.concurrent.*;
import java.util.*;

public class ConcurrentCollections {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Concurrent Collections ===");

        // 1. ConcurrentHashMap
        System.out.println("--- ConcurrentHashMap ---");
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();

        // Multiple threads updating map
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 0; i < 3; i++) {
            final int threadNum = i;
            executor.execute(() -> {
                for (int j = 0; j < 5; j++) {
                    String key = "Key-" + threadNum + "-" + j;
                    concurrentMap.put(key, j);
                    System.out.println(Thread.currentThread().getName() + 
                                     " added: " + key);
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Map size: " + concurrentMap.size());
        System.out.println("Sample entries: " + concurrentMap.keySet().stream().limit(5).toList());

        // 2. CopyOnWriteArrayList
        System.out.println("\n--- CopyOnWriteArrayList ---");
        CopyOnWriteArrayList<String> cowList = new CopyOnWriteArrayList<>();

        // Add initial elements
        cowList.add("Item1");
        cowList.add("Item2");
        cowList.add("Item3");

        // Iterator won't see modifications
        Iterator<String> iterator = cowList.iterator();

        // Modify list while iterating (safe!)
        cowList.add("Item4");
        cowList.add("Item5");

        System.out.println("Iterator sees:");
        while (iterator.hasNext()) {
            System.out.println("  " + iterator.next());
        }

        System.out.println("Actual list: " + cowList);

        // 3. BlockingQueue
        System.out.println("\n--- BlockingQueue (ArrayBlockingQueue) ---");
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    queue.put(i);  // Blocks if queue is full
                    System.out.println("Produced: " + i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    Integer item = queue.take();  // Blocks if queue is empty
                    System.out.println("Consumed: " + item);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        // 4. ConcurrentLinkedQueue
        System.out.println("\n--- ConcurrentLinkedQueue ---");
        ConcurrentLinkedQueue<String> concurrentQueue = new ConcurrentLinkedQueue<>();

        ExecutorService queueExecutor = Executors.newFixedThreadPool(2);

        // Multiple threads adding to queue
        for (int i = 0; i < 2; i++) {
            final int threadNum = i;
            queueExecutor.execute(() -> {
                for (int j = 0; j < 5; j++) {
                    concurrentQueue.offer("Thread-" + threadNum + "-Item-" + j);
                }
            });
        }

        queueExecutor.shutdown();
        queueExecutor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Queue size: " + concurrentQueue.size());
        System.out.println("Polling items:");
        while (!concurrentQueue.isEmpty()) {
            System.out.println("  " + concurrentQueue.poll());
        }

        // 5. ConcurrentSkipListSet
        System.out.println("\n--- ConcurrentSkipListSet ---");
        ConcurrentSkipListSet<Integer> skipListSet = new ConcurrentSkipListSet<>();

        ExecutorService setExecutor = Executors.newFixedThreadPool(3);

        for (int i = 0; i < 3; i++) {
            setExecutor.execute(() -> {
                for (int j = 0; j < 10; j++) {
                    skipListSet.add((int) (Math.random() * 50));
                }
            });
        }

        setExecutor.shutdown();
        setExecutor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Sorted set: " + skipListSet);
        System.out.println("First element: " + skipListSet.first());
        System.out.println("Last element: " + skipListSet.last());

        System.out.println("\nAll concurrent collections demonstrated!");
    }
}
