/**
 * Lab Task 4: Simulation of Bank Transaction System
 * Objective: To simulate a simple bank transaction system where multiple threads
 * perform deposits and withdrawals concurrently.
 * 
 * This program demonstrates:
 * - Thread-safe bank account operations
 * - Synchronized methods for critical sections
 * - Atomic operations using synchronized keyword
 * - Multiple client threads performing concurrent transactions
 * - Transaction logging and validation
 */

import java.util.concurrent.ThreadLocalRandom;

public class Lab_Task_4_BankTransactionSystem {

    // Thread-safe Bank Account
    static class BankAccount {
        private double balance;
        private int transactionCount;

        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
            this.transactionCount = 0;
        }

        // Synchronized deposit operation
        public synchronized void deposit(double amount) {
            if (amount <= 0) {
                System.err.println("Invalid deposit amount: " + amount);
                return;
            }
            double previousBalance = balance;
            balance += amount;
            transactionCount++;
            System.out.printf("[DEPOSIT] Thread: %s | Amount: $%.2f | Balance: $%.2f -> $%.2f%n",
                    Thread.currentThread().getName(), amount, previousBalance, balance);
        }

        // Synchronized withdrawal operation
        public synchronized void withdraw(double amount) {
            if (amount <= 0) {
                System.err.println("Invalid withdrawal amount: " + amount);
                return;
            }
            if (balance >= amount) {
                double previousBalance = balance;
                balance -= amount;
                transactionCount++;
                System.out.printf("[WITHDRAW] Thread: %s | Amount: $%.2f | Balance: $%.2f -> $%.2f%n",
                        Thread.currentThread().getName(), amount, previousBalance, balance);
            } else {
                System.err.printf("[WITHDRAW FAILED] Thread: %s | Amount: $%.2f | Insufficient funds. Balance: $%.2f%n",
                        Thread.currentThread().getName(), amount, balance);
            }
        }

        // Synchronized method to get current balance
        public synchronized double getBalance() {
            return balance;
        }

        // Synchronized method to get transaction count
        public synchronized int getTransactionCount() {
            return transactionCount;
        }
    }

    // Client thread that performs random transactions
    static class BankClient implements Runnable {
        private BankAccount account;
        private int clientId;
        private int numTransactions;

        public BankClient(BankAccount account, int clientId, int numTransactions) {
            this.account = account;
            this.clientId = clientId;
            this.numTransactions = numTransactions;
        }

        @Override
        public void run() {
            System.out.println("Client " + clientId + " started.");
            ThreadLocalRandom random = ThreadLocalRandom.current();

            for (int i = 0; i < numTransactions; i++) {
                // Randomly choose deposit or withdrawal
                boolean isDeposit = random.nextBoolean();
                double amount = random.nextDouble(50, 200); // Amount between $50 and $200

                if (isDeposit) {
                    account.deposit(amount);
                } else {
                    account.withdraw(amount);
                }

                try {
                    // Simulate some delay between transactions
                    Thread.sleep(random.nextInt(50, 150));
                } catch (InterruptedException e) {
                    System.err.println("Client " + clientId + " interrupted: " + e.getMessage());
                }
            }

            System.out.println("Client " + clientId + " completed.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Task 4: Bank Transaction System ===\n");

        // Create a shared bank account with initial balance
        double initialBalance = 5000.00;
        BankAccount account = new BankAccount(initialBalance);

        System.out.printf("Initial Balance: $%.2f%n%n", initialBalance);

        // Configuration
        int numClients = 5;
        int transactionsPerClient = 3;

        // Create and start client threads
        Thread[] clientThreads = new Thread[numClients];
        for (int i = 0; i < numClients; i++) {
            clientThreads[i] = new Thread(
                    new BankClient(account, i + 1, transactionsPerClient),
                    "Client-" + (i + 1)
            );
        }

        // Start all client threads
        long startTime = System.currentTimeMillis();
        for (Thread thread : clientThreads) {
            thread.start();
        }

        // Wait for all threads to complete
        try {
            for (Thread thread : clientThreads) {
                thread.join();
            }
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted: " + e.getMessage());
        }
        long endTime = System.currentTimeMillis();

        // Print final report
        System.out.println("\n=== Final Report ===");
        System.out.printf("Final Balance: $%.2f%n", account.getBalance());
        System.out.printf("Total Transactions: %d%n", account.getTransactionCount());
        System.out.printf("Execution Time: %d ms%n", (endTime - startTime));

        System.out.println("\n=== Bank Transaction System Demo completed. ===");
        System.out.println("Note: The final balance may be different from the initial balance");
        System.out.println("depending on the random deposits and withdrawals performed by clients.");
    }
}
