/**
 * Lab Task 1: Introduction to Multithreading
 * Objective: To create and execute multiple threads in Java.
 * 
 * This program demonstrates:
 * - Creating threads using both Thread class and Runnable interface
 * - One thread prints numbers from 1 to 10
 * - Another thread prints squares of numbers from 1 to 10
 * - Both threads run concurrently
 */

public class Lab_Task_1_Multithreading {

    // Thread 1: Prints numbers from 1 to 10
    static class NumberPrinter implements Runnable {
        @Override
        public void run() {
            System.out.println("NumberPrinter Thread: " + Thread.currentThread().getName());
            for (int i = 1; i <= 10; i++) {
                System.out.println("Number: " + i);
                try {
                    Thread.sleep(100); // Simulate some work
                } catch (InterruptedException e) {
                    System.err.println("Thread interrupted: " + e.getMessage());
                }
            }
            System.out.println("NumberPrinter Thread completed.");
        }
    }

    // Thread 2: Prints squares of numbers from 1 to 10
    static class SquarePrinter extends Thread {
        @Override
        public void run() {
            System.out.println("SquarePrinter Thread: " + Thread.currentThread().getName());
            for (int i = 1; i <= 10; i++) {
                System.out.println("Square: " + (i * i));
                try {
                    Thread.sleep(150); // Simulate some work
                } catch (InterruptedException e) {
                    System.err.println("Thread interrupted: " + e.getMessage());
                }
            }
            System.out.println("SquarePrinter Thread completed.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Task 1: Introduction to Multithreading ===\n");

        // Create Thread 1 using Runnable interface
        Thread numberThread = new Thread(new NumberPrinter(), "NumberPrinter");

        // Create Thread 2 by extending Thread class
        Thread squareThread = new SquarePrinter();
        squareThread.setName("SquarePrinter");

        // Start both threads
        numberThread.start();
        squareThread.start();

        // Wait for both threads to complete
        try {
            numberThread.join();
            squareThread.join();
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted: " + e.getMessage());
        }

        System.out.println("\n=== All threads completed. Main thread exiting. ===");
    }
}
