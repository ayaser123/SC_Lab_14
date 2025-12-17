/**
 * Lab Task 2: Thread Synchronization
 * Objective: To implement thread synchronization to avoid race conditions.
 * 
 * This program demonstrates:
 * - Creating three threads
 * - All threads access a shared counter variable and increment it 100 times
 * - Using synchronized keyword to ensure thread safety
 * - Proper handling of race conditions
 */

public class Lab_Task_2_ThreadSynchronization {

    // Shared resource with synchronization
    static class Counter {
        private int count = 0;

        // Synchronized method to ensure only one thread can execute at a time
        public synchronized void increment() {
            count++;
        }

        // Synchronized method to get the current count value
        public synchronized int getCount() {
            return count;
        }

        // Synchronized method to reset the counter
        public synchronized void reset() {
            count = 0;
        }
    }

    // Thread that increments the shared counter 100 times
    static class CounterIncrementer implements Runnable {
        private Counter counter;
        private int threadId;

        public CounterIncrementer(Counter counter, int threadId) {
            this.counter = counter;
            this.threadId = threadId;
        }

        @Override
        public void run() {
            System.out.println("Thread " + threadId + " started.");
            for (int i = 0; i < 100; i++) {
                counter.increment();
                // Optional: print progress every 25 increments
                if ((i + 1) % 25 == 0) {
                    System.out.println("Thread " + threadId + " incremented " + (i + 1) + " times.");
                }
            }
            System.out.println("Thread " + threadId + " completed.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Task 2: Thread Synchronization ===\n");

        // Create a shared counter
        Counter counter = new Counter();

        // Create three threads
        Thread thread1 = new Thread(new CounterIncrementer(counter, 1), "Counter-Thread-1");
        Thread thread2 = new Thread(new CounterIncrementer(counter, 2), "Counter-Thread-2");
        Thread thread3 = new Thread(new CounterIncrementer(counter, 3), "Counter-Thread-3");

        // Start all threads
        thread1.start();
        thread2.start();
        thread3.start();

        // Wait for all threads to complete
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted: " + e.getMessage());
        }

        // Print the final counter value
        System.out.println("\n--- Results ---");
        System.out.println("Final Counter Value: " + counter.getCount());
        System.out.println("Expected Value: 300 (3 threads × 100 increments each)");

        if (counter.getCount() == 300) {
            System.out.println("✓ Success: Counter value is correct!");
        } else {
            System.out.println("✗ Error: Counter value is incorrect. Race condition may have occurred.");
        }

        System.out.println("\n=== Thread Synchronization Demo completed. ===");
    }
}
