import java.util.concurrent.atomic.*;
import java.util.concurrent.*;

public class AtomicVariables {
    // Counter using AtomicInteger
    static class AtomicCounter {
        private AtomicInteger count = new AtomicInteger(0);

        public void increment() {
            count.incrementAndGet();
        }

        public void decrement() {
            count.decrementAndGet();
        }

        public int get() {
            return count.get();
        }

        public boolean compareAndSet(int expected, int newValue) {
            return count.compareAndSet(expected, newValue);
        }
    }

    // Using AtomicReference
    static class Node {
        String data;
        Node next;

        public Node(String data) {
            this.data = data;
        }
    }

    static class LockFreeStack {
        private AtomicReference<Node> head = new AtomicReference<>(null);

        public void push(String data) {
            Node newNode = new Node(data);
            Node oldHead;
            do {
                oldHead = head.get();
                newNode.next = oldHead;
            } while (!head.compareAndSet(oldHead, newNode));

            System.out.println(Thread.currentThread().getName() + " pushed: " + data);
        }

        public String pop() {
            Node oldHead;
            Node newHead;
            do {
                oldHead = head.get();
                if (oldHead == null) {
                    return null;
                }
                newHead = oldHead.next;
            } while (!head.compareAndSet(oldHead, newHead));

            System.out.println(Thread.currentThread().getName() + " popped: " + oldHead.data);
            return oldHead.data;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Atomic Variables ===");

        // 1. AtomicInteger
        System.out.println("--- AtomicInteger ---");
        AtomicCounter counter = new AtomicCounter();

        ExecutorService executor = Executors.newFixedThreadPool(10);

        // Multiple threads incrementing
        for (int i = 0; i < 10; i++) {
            executor.execute(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter.increment();
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Expected: 10000");
        System.out.println("Actual: " + counter.get());
        System.out.println("Correct: " + (counter.get() == 10000));

        // 2. Compare and Set
        System.out.println("\n--- Compare and Set ---");
        AtomicInteger value = new AtomicInteger(10);
        System.out.println("Initial value: " + value.get());

        boolean result1 = value.compareAndSet(10, 20);
        System.out.println("CAS(10, 20): " + result1 + ", value: " + value.get());

        boolean result2 = value.compareAndSet(10, 30);
        System.out.println("CAS(10, 30): " + result2 + ", value: " + value.get());

        // 3. AtomicLong
        System.out.println("\n--- AtomicLong ---");
        AtomicLong atomicLong = new AtomicLong(0);

        ExecutorService executor2 = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 5; i++) {
            executor2.execute(() -> {
                for (int j = 0; j < 1000; j++) {
                    atomicLong.addAndGet(1);
                }
            });
        }

        executor2.shutdown();
        executor2.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("AtomicLong final value: " + atomicLong.get());

        // 4. AtomicBoolean
        System.out.println("\n--- AtomicBoolean ---");
        AtomicBoolean flag = new AtomicBoolean(false);

        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 trying to set flag...");
            boolean wasSet = flag.compareAndSet(false, true);
            System.out.println("Thread 1 " + (wasSet ? "succeeded" : "failed"));
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 trying to set flag...");
            boolean wasSet = flag.compareAndSet(false, true);
            System.out.println("Thread 2 " + (wasSet ? "succeeded" : "failed"));
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        // 5. Lock-Free Stack with AtomicReference
        System.out.println("\n--- Lock-Free Stack (AtomicReference) ---");
        LockFreeStack stack = new LockFreeStack();

        ExecutorService executor3 = Executors.newFixedThreadPool(3);

        // Push items
        for (int i = 1; i <= 10; i++) {
            final int num = i;
            executor3.execute(() -> stack.push("Item-" + num));
        }

        Thread.sleep(1000);

        // Pop items
        for (int i = 0; i < 10; i++) {
            executor3.execute(() -> stack.pop());
        }

        executor3.shutdown();
        executor3.awaitTermination(5, TimeUnit.SECONDS);

        // 6. AtomicIntegerArray
        System.out.println("\n--- AtomicIntegerArray ---");
        AtomicIntegerArray array = new AtomicIntegerArray(5);

        ExecutorService executor4 = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 5; i++) {
            final int index = i;
            executor4.execute(() -> {
                for (int j = 0; j < 100; j++) {
                    array.incrementAndGet(index);
                }
            });
        }

        executor4.shutdown();
        executor4.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Array values:");
        for (int i = 0; i < array.length(); i++) {
            System.out.println("  Index " + i + ": " + array.get(i));
        }

        System.out.println("\nAtomic variables demonstration completed!");
    }
}
