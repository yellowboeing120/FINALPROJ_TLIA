public class BasicThreads {
    // Method 1: Extending Thread class
    static class MyThread extends Thread {
        private String threadName;

        public MyThread(String name) {
            this.threadName = name;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(threadName + ": Count " + i);
                try {
                    Thread.sleep(500);  // Sleep for 500ms
                } catch (InterruptedException e) {
                    System.out.println(threadName + " interrupted");
                }
            }
            System.out.println(threadName + " finished");
        }
    }

    // Method 2: Implementing Runnable interface
    static class MyRunnable implements Runnable {
        private String taskName;

        public MyRunnable(String name) {
            this.taskName = name;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(taskName + ": Step " + i);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    System.out.println(taskName + " interrupted");
                }
            }
            System.out.println(taskName + " completed");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Basic Threads ===");

        // Creating threads by extending Thread class
        System.out.println("--- Method 1: Extending Thread ---");
        MyThread thread1 = new MyThread("Thread-1");
        MyThread thread2 = new MyThread("Thread-2");

        thread1.start();  // Start thread execution
        thread2.start();

        // Wait for threads to complete
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Creating threads with Runnable
        System.out.println("\n--- Method 2: Implementing Runnable ---");
        Thread thread3 = new Thread(new MyRunnable("Task-A"));
        Thread thread4 = new Thread(new MyRunnable("Task-B"));

        thread3.start();
        thread4.start();

        try {
            thread3.join();
            thread4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Using lambda with Runnable
        System.out.println("\n--- Method 3: Lambda Expression ---");
        Thread thread5 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Lambda-Thread: " + i);
                try {
                    Thread.sleep(400);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        thread5.start();

        try {
            thread5.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nMain thread finished");
    }
}
