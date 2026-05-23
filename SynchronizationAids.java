import java.util.concurrent.*;

public class SynchronizationAids {
    // CountDownLatch example
    static class Worker implements Runnable {
        private CountDownLatch latch;
        private String name;

        public Worker(CountDownLatch latch, String name) {
            this.latch = latch;
            this.name = name;
        }

        @Override
        public void run() {
            try {
                System.out.println(name + " starting work");
                Thread.sleep((long) (Math.random() * 2000));
                System.out.println(name + " finished work");
                latch.countDown();  // Decrement count
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // CyclicBarrier example
    static class RaceParticipant implements Runnable {
        private CyclicBarrier barrier;
        private String name;

        public RaceParticipant(CyclicBarrier barrier, String name) {
            this.barrier = barrier;
            this.name = name;
        }

        @Override
        public void run() {
            try {
                System.out.println(name + " preparing...");
                Thread.sleep((long) (Math.random() * 1000));
                System.out.println(name + " ready at starting line");

                barrier.await();  // Wait for all participants

                System.out.println(name + " RUNNING!");
                Thread.sleep((long) (Math.random() * 2000));
                System.out.println(name + " finished race");
            } catch (InterruptedException | BrokenBarrierException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // Phaser example
    static class PhasedTask implements Runnable {
        private Phaser phaser;
        private String name;

        public PhasedTask(Phaser phaser, String name) {
            this.phaser = phaser;
            this.name = name;
            phaser.register();  // Register with phaser
        }

        @Override
        public void run() {
            try {
                // Phase 1
                System.out.println(name + " - Phase 1: Initialization");
                Thread.sleep(500);
                phaser.arriveAndAwaitAdvance();

                // Phase 2
                System.out.println(name + " - Phase 2: Processing");
                Thread.sleep(500);
                phaser.arriveAndAwaitAdvance();

                // Phase 3
                System.out.println(name + " - Phase 3: Finalization");
                Thread.sleep(500);
                phaser.arriveAndDeregister();  // Deregister
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Synchronization Aids ===");

        // 1. CountDownLatch
        System.out.println("--- CountDownLatch ---");
        int workerCount = 3;
        CountDownLatch latch = new CountDownLatch(workerCount);

        System.out.println("Starting " + workerCount + " workers...");

        for (int i = 1; i <= workerCount; i++) {
            new Thread(new Worker(latch, "Worker-" + i)).start();
        }

        System.out.println("Main thread waiting for workers to complete...");
        latch.await();  // Wait until count reaches 0
        System.out.println("All workers completed! Main thread continuing.\n");

        // 2. CyclicBarrier
        System.out.println("--- CyclicBarrier ---");
        int participantCount = 4;

        CyclicBarrier barrier = new CyclicBarrier(participantCount, () -> {
            System.out.println("\n*** ALL PARTICIPANTS READY - RACE STARTS NOW! ***\n");
        });

        for (int i = 1; i <= participantCount; i++) {
            new Thread(new RaceParticipant(barrier, "Runner-" + i)).start();
        }

        Thread.sleep(5000);  // Wait for race to complete

        // 3. Phaser
        System.out.println("\n--- Phaser (Multi-Phase Synchronization) ---");
        Phaser phaser = new Phaser(1);  // Register main thread

        for (int i = 1; i <= 3; i++) {
            new Thread(new PhasedTask(phaser, "Task-" + i)).start();
        }

        // Main thread coordinates phases
        for (int phase = 0; phase < 3; phase++) {
            System.out.println("\n=== PHASE " + (phase + 1) + " STARTING ===");
            phaser.arriveAndAwaitAdvance();
        }

        phaser.arriveAndDeregister();  // Main thread done

        System.out.println("\n=== ALL PHASES COMPLETED ===");

        Thread.sleep(1000);
        System.out.println("\nSynchronization aids demonstration completed!");
    }
}
