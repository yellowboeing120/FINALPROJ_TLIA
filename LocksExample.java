import java.util.concurrent.locks.*;
import java.util.concurrent.*;

public class LocksExample {
    // Example with ReentrantLock
    static class BankAccountWithLock {
        private double balance;
        private final ReentrantLock lock = new ReentrantLock();

        public BankAccountWithLock(double initialBalance) {
            this.balance = initialBalance;
        }

        public void withdraw(double amount) {
            lock.lock();  // Acquire lock
            try {
                if (amount <= balance) {
                    System.out.println(Thread.currentThread().getName() + 
                                     " withdrawing $" + amount);
                    Thread.sleep(100);  // Simulate processing
                    balance -= amount;
                    System.out.println(Thread.currentThread().getName() + 
                                     " completed. Balance: $" + balance);
                } else {
                    System.out.println(Thread.currentThread().getName() + 
                                     " insufficient funds");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();  // Always release lock
            }
        }

        public boolean tryWithdraw(double amount, long timeout) {
            try {
                // Try to acquire lock with timeout
                if (lock.tryLock(timeout, TimeUnit.MILLISECONDS)) {
                    try {
                        if (amount <= balance) {
                            System.out.println(Thread.currentThread().getName() + 
                                             " withdrawing $" + amount);
                            balance -= amount;
                            System.out.println(Thread.currentThread().getName() + 
                                             " success. Balance: $" + balance);
                            return true;
                        }
                        return false;
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println(Thread.currentThread().getName() + 
                                     " couldn't acquire lock");
                    return false;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }

        public double getBalance() {
            lock.lock();
            try {
                return balance;
            } finally {
                lock.unlock();
            }
        }
    }

    // ReadWriteLock example
    static class SharedData {
        private int value = 0;
        private final ReadWriteLock rwLock = new ReentrantReadWriteLock();
        private final Lock readLock = rwLock.readLock();
        private final Lock writeLock = rwLock.writeLock();

        public int read() {
            readLock.lock();
            try {
                System.out.println(Thread.currentThread().getName() + " reading: " + value);
                Thread.sleep(100);
                return value;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return -1;
            } finally {
                readLock.unlock();
            }
        }

        public void write(int newValue) {
            writeLock.lock();
            try {
                System.out.println(Thread.currentThread().getName() + 
                                 " writing: " + newValue);
                Thread.sleep(200);
                value = newValue;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Locks and ReentrantLock ===");

        // 1. Basic ReentrantLock
        System.out.println("--- ReentrantLock Example ---");
        BankAccountWithLock account = new BankAccountWithLock(1000);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 0; i < 5; i++) {
            executor.execute(() -> account.withdraw(300));
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Final balance: $" + account.getBalance());

        // 2. tryLock with timeout
        System.out.println("\n--- tryLock with Timeout ---");
        BankAccountWithLock account2 = new BankAccountWithLock(500);

        ExecutorService executor2 = Executors.newFixedThreadPool(3);

        for (int i = 0; i < 5; i++) {
            executor2.execute(() -> account2.tryWithdraw(200, 500));
        }

        executor2.shutdown();
        executor2.awaitTermination(5, TimeUnit.SECONDS);

        // 3. ReadWriteLock
        System.out.println("\n--- ReadWriteLock (Multiple Readers) ---");
        SharedData data = new SharedData();

        ExecutorService executor3 = Executors.newFixedThreadPool(5);

        // Multiple readers
        for (int i = 0; i < 3; i++) {
            executor3.execute(() -> data.read());
        }

        // One writer
        executor3.execute(() -> data.write(42));

        // More readers
        for (int i = 0; i < 2; i++) {
            executor3.execute(() -> data.read());
        }

        executor3.shutdown();
        executor3.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("\nLocks demonstration completed!");
    }
}
