/**
 * Lab Task 3: Concurrent Data Structures
 * Objective: To implement and use thread-safe data structures.
 * 
 * This program demonstrates:
 * - Using CopyOnWriteArrayList for thread-safe operations
 * - Using ConcurrentHashMap for concurrent access
 * - Multiple threads reading and writing concurrently
 * - Safe concurrent operations without explicit synchronization
 */

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class Lab_Task_3_ConcurrentDataStructures {

    // Demonstrates thread-safe list operations using CopyOnWriteArrayList
    static class ListProcessor implements Runnable {
        private List<String> sharedList;
        private int threadId;

        public ListProcessor(List<String> sharedList, int threadId) {
            this.sharedList = sharedList;
            this.threadId = threadId;
        }

        @Override
        public void run() {
            try {
                // Write operations
                for (int i = 0; i < 5; i++) {
                    String value = "Thread-" + threadId + "-Item-" + i;
                    sharedList.add(value);
                    System.out.println("Thread " + threadId + " added: " + value);
                    Thread.sleep(50);
                }

                // Read operations
                System.out.println("\nThread " + threadId + " reading list (size: " + sharedList.size() + "):");
                for (String item : sharedList) {
                    System.out.println("  " + item);
                }
            } catch (InterruptedException e) {
                System.err.println("Thread " + threadId + " interrupted: " + e.getMessage());
            }
        }
    }

    // Demonstrates thread-safe map operations using ConcurrentHashMap
    static class MapProcessor implements Runnable {
        private Map<String, Integer> sharedMap;
        private int threadId;

        public MapProcessor(Map<String, Integer> sharedMap, int threadId) {
            this.sharedMap = sharedMap;
            this.threadId = threadId;
        }

        @Override
        public void run() {
            try {
                // Write operations
                for (int i = 1; i <= 5; i++) {
                    String key = "Thread-" + threadId + "-Key-" + i;
                    int value = threadId * 100 + i;
                    sharedMap.put(key, value);
                    System.out.println("Thread " + threadId + " put: " + key + " = " + value);
                    Thread.sleep(50);
                }

                // Read operations
                System.out.println("\nThread " + threadId + " reading map entries:");
                sharedMap.forEach((key, value) -> {
                    if (key.startsWith("Thread-" + threadId)) {
                        System.out.println("  " + key + " : " + value);
                    }
                });
            } catch (InterruptedException e) {
                System.err.println("Thread " + threadId + " interrupted: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Task 3: Concurrent Data Structures ===\n");

        // Demo 1: CopyOnWriteArrayList
        System.out.println("--- Demo 1: CopyOnWriteArrayList ---\n");
        List<String> threadSafeList = new CopyOnWriteArrayList<>();

        Thread listThread1 = new Thread(new ListProcessor(threadSafeList, 1), "List-Thread-1");
        Thread listThread2 = new Thread(new ListProcessor(threadSafeList, 2), "List-Thread-2");

        listThread1.start();
        listThread2.start();

        try {
            listThread1.join();
            listThread2.join();
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted: " + e.getMessage());
        }

        System.out.println("\n--- Final List Contents ---");
        System.out.println("Total items in list: " + threadSafeList.size());
        System.out.println("List contents:");
        threadSafeList.forEach(item -> System.out.println("  " + item));

        // Demo 2: ConcurrentHashMap
        System.out.println("\n\n--- Demo 2: ConcurrentHashMap ---\n");
        Map<String, Integer> threadSafeMap = new ConcurrentHashMap<>();

        Thread mapThread1 = new Thread(new MapProcessor(threadSafeMap, 1), "Map-Thread-1");
        Thread mapThread2 = new Thread(new MapProcessor(threadSafeMap, 2), "Map-Thread-2");
        Thread mapThread3 = new Thread(new MapProcessor(threadSafeMap, 3), "Map-Thread-3");

        mapThread1.start();
        mapThread2.start();
        mapThread3.start();

        try {
            mapThread1.join();
            mapThread2.join();
            mapThread3.join();
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted: " + e.getMessage());
        }

        System.out.println("\n--- Final Map Contents ---");
        System.out.println("Total entries in map: " + threadSafeMap.size());
        System.out.println("Map contents:");
        threadSafeMap.forEach((key, value) -> System.out.println("  " + key + " : " + value));

        System.out.println("\n=== Concurrent Data Structures Demo completed. ===");
    }
}
