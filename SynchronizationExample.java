public class SynchronizationExample {
    // Shared resource without synchronization (unsafe)
    static class UnsafeCounter {
        private int count = 0;

        public void increment() {
            count++;  // Not atomic!
        }

        public int getCount() {
            return count;
        }
    }

    // Shared resource with synchronization (safe)
    static class SafeCounter {
        private int count = 0;

        // Synchronized method
        public synchronized void increment() {
            count++;
        }

        public synchronized int getCount() {
            return count;
        }
    }

    // Bank account with synchronized methods
    static class BankAccount {
        private double balance;

        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        // Synchronized method for thread-safe withdrawal
        public synchronized boolean withdraw(double amount) {
            if (amount <= balance) {
                System.out.println(Thread.currentThread().getName() + 
                                 " withdrawing $" + amount);
                balance -= amount;
                System.out.println(Thread.currentThread().getName() + 
                                 " new balance: $" + balance);
                return true;
            }
            System.out.println(Thread.currentThread().getName() + 
                             " insufficient funds");
            return false;
        }

        public synchronized void deposit(double amount) {
            System.out.println(Thread.currentThread().getName() + 
                             " depositing $" + amount);
            balance += amount;
            System.out.println(Thread.currentThread().getName() + 
                             " new balance: $" + balance);
        }

        public synchronized double getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Synchronization and Thread Safety ===");

        // Demonstrate race condition (unsafe)
        System.out.println("--- Unsafe Counter (Race Condition) ---");
        UnsafeCounter unsafeCounter = new UnsafeCounter();

        Thread[] unsafeThreads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            unsafeThreads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    unsafeCounter.increment();
                }
            });
            unsafeThreads[i].start();
        }

        for (Thread t : unsafeThreads) {
            t.join();
        }

        System.out.println("Expected: 10000");
        System.out.println("Actual: " + unsafeCounter.getCount());
        System.out.println("Race condition occurred: " + 
                         (unsafeCounter.getCount() != 10000));

        // Demonstrate thread safety (safe)
        System.out.println("\n--- Safe Counter (Synchronized) ---");
        SafeCounter safeCounter = new SafeCounter();

        Thread[] safeThreads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            safeThreads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    safeCounter.increment();
                }
            });
            safeThreads[i].start();
        }

        for (Thread t : safeThreads) {
            t.join();
        }

        System.out.println("Expected: 10000");
        System.out.println("Actual: " + safeCounter.getCount());
        System.out.println("Thread-safe: " + (safeCounter.getCount() == 10000));

        // Bank account example
        System.out.println("\n--- Bank Account (Synchronized Methods) ---");
        BankAccount account = new BankAccount(1000);

        // Multiple threads trying to withdraw
        Thread t1 = new Thread(() -> account.withdraw(600), "Thread-1");
        Thread t2 = new Thread(() -> account.withdraw(600), "Thread-2");
        Thread t3 = new Thread(() -> account.deposit(500), "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nFinal balance: $" + account.getBalance());
    }
}
