import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {
    // Shared buffer with capacity limit
    static class SharedBuffer {
        private Queue<Integer> queue = new LinkedList<>();
        private int capacity;

        public SharedBuffer(int capacity) {
            this.capacity = capacity;
        }

        // Producer adds items
        public synchronized void produce(int item) throws InterruptedException {
            // Wait if buffer is full
            while (queue.size() == capacity) {
                System.out.println("Buffer full. Producer waiting...");
                wait();  // Release lock and wait
            }

            queue.add(item);
            System.out.println("Produced: " + item + " | Buffer size: " + queue.size());

            // Notify consumer that item is available
            notifyAll();
        }

        // Consumer removes items
        public synchronized int consume() throws InterruptedException {
            // Wait if buffer is empty
            while (queue.isEmpty()) {
                System.out.println("Buffer empty. Consumer waiting...");
                wait();  // Release lock and wait
            }

            int item = queue.poll();
            System.out.println("Consumed: " + item + " | Buffer size: " + queue.size());

            // Notify producer that space is available
            notifyAll();

            return item;
        }
    }

    // Producer thread
    static class Producer implements Runnable {
        private SharedBuffer buffer;
        private int itemCount;

        public Producer(SharedBuffer buffer, int itemCount) {
            this.buffer = buffer;
            this.itemCount = itemCount;
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= itemCount; i++) {
                    buffer.produce(i);
                    Thread.sleep(100);  // Simulate production time
                }
                System.out.println("Producer finished");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // Consumer thread
    static class Consumer implements Runnable {
        private SharedBuffer buffer;
        private int itemCount;

        public Consumer(SharedBuffer buffer, int itemCount) {
            this.buffer = buffer;
            this.itemCount = itemCount;
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= itemCount; i++) {
                    int item = buffer.consume();
                    Thread.sleep(150);  // Simulate consumption time
                }
                System.out.println("Consumer finished");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Producer-Consumer Pattern ===");

        // Create shared buffer with capacity 5
        SharedBuffer buffer = new SharedBuffer(5);

        // Create producer and consumer
        Thread producer = new Thread(new Producer(buffer, 10));
        Thread consumer = new Thread(new Consumer(buffer, 10));

        // Start both threads
        producer.start();
        consumer.start();

        // Wait for completion
        producer.join();
        consumer.join();

        System.out.println("\nAll items produced and consumed successfully!");
    }
}
