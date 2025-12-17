# SE-314: Software Construction - Lab 14: Concurrency

## Course Information
- **Faculty**: Computing
- **Course**: SE-314: Software Construction
- **Class**: BESE 14AB
- **Lab**: Lab 14 - Concurrency
- **Date**: 15th December 2025
- **Instructor**: Dr. Sidra Sultana
- **Lab Engineer**: Mr. Aftab Farooq

## CLOs Addressed
- **CLO-03**: Design and develop solutions based on Software Construction principles.
- **CLO-04**: Use modern tools such as Eclipse, NetBeans etc. for software construction.

---

## Lab Overview

This lab provides hands-on experience with concurrency concepts in Java. Students learn how to:
- Create and manage threads
- Synchronize access to shared resources
- Understand implications of concurrent programming

---

## Task Solutions

### Lab Task 1: Introduction to Multithreading

**Objective**: Create and execute multiple threads in Java.

**Key Concepts**:
- Thread creation using Thread class and Runnable interface
- Basic multithreading behavior
- Concurrent thread execution

**Implementation Details**:
- **NumberPrinter**: Implements Runnable interface, prints numbers 1-10
- **SquarePrinter**: Extends Thread class, prints squares of numbers 1-10
- Both threads run concurrently with slight delays to simulate work
- Main thread waits for both to complete using `join()`

**File**: [Lab_Task_1_Multithreading.java](src/Lab_Task_1_Multithreading.java)

**Output Sample**:
```
=== Lab Task 1: Introduction to Multithreading ===

NumberPrinter Thread: NumberPrinter
SquarePrinter Thread: SquarePrinter
Number: 1
Square: 1
Number: 2
Square: 4
...
```

---

### Lab Task 2: Thread Synchronization

**Objective**: Implement thread synchronization to avoid race conditions.

**Key Concepts**:
- Race conditions and their prevention
- Using `synchronized` keyword
- Shared resources management
- Thread safety

**Implementation Details**:
- **Counter Class**: Thread-safe shared counter with synchronized increment/get methods
- **CounterIncrementer**: Each thread increments counter 100 times
- Three threads work concurrently
- Synchronization ensures final value is exactly 300 (3 × 100)

**File**: [Lab_Task_2_ThreadSynchronization.java](src/Lab_Task_2_ThreadSynchronization.java)

**Output Sample**:
```
=== Lab Task 2: Thread Synchronization ===

Thread 1 started.
Thread 2 started.
Thread 3 started.
...
Final Counter Value: 300
Expected Value: 300 (3 threads × 100 increments each)
✓ Success: Counter value is correct!
```

---

### Lab Task 3: Concurrent Data Structures

**Objective**: Implement and use thread-safe data structures.

**Key Concepts**:
- CopyOnWriteArrayList for thread-safe list operations
- ConcurrentHashMap for thread-safe map operations
- Safe concurrent operations without explicit synchronization
- Multiple threads reading and writing concurrently

**Implementation Details**:

**Demo 1: CopyOnWriteArrayList**
- Two threads add items to a shared thread-safe list
- Each thread reads the entire list after writing
- No explicit synchronization needed

**Demo 2: ConcurrentHashMap**
- Three threads put key-value pairs into a shared thread-safe map
- Each thread reads its own entries
- Concurrent access without blocking

**File**: [Lab_Task_3_ConcurrentDataStructures.java](src/Lab_Task_3_ConcurrentDataStructures.java)

**Output Sample**:
```
--- Demo 1: CopyOnWriteArrayList ---
Thread 2 added: Thread-2-Item-0
Thread 1 added: Thread-1-Item-0
...
Total items in list: 10

--- Demo 2: ConcurrentHashMap ---
Thread 1 put: Thread-1-Key-1 = 101
Thread 3 put: Thread-3-Key-1 = 301
...
Total entries in map: 15
```

---

### Lab Task 4: Simulation of Bank Transaction System

**Objective**: Simulate a bank transaction system with concurrent deposits and withdrawals.

**Key Concepts**:
- Thread synchronization for critical sections
- Atomic operations using synchronized methods
- Multiple threads performing concurrent transactions
- Account balance consistency and accuracy

**Implementation Details**:
- **BankAccount Class**: Manages account balance with synchronized methods
  - `deposit(amount)`: Thread-safe deposit operation
  - `withdraw(amount)`: Thread-safe withdrawal with balance check
- **BankClient Class**: Simulates a client thread
  - Performs 3 random transactions (deposits or withdrawals)
  - Each transaction amount is between $50-$200
  - Random delays between transactions
- **Main**: Creates 5 client threads
  - Initial balance: $5000.00
  - Total transactions: 15 (5 clients × 3 transactions each)
  - All operations are thread-safe

**File**: [Lab_Task_4_BankTransactionSystem.java](src/Lab_Task_4_BankTransactionSystem.java)

**Output Sample**:
```
=== Lab Task 4: Bank Transaction System ===

Initial Balance: $5000.00

Client 1 started.
Client 2 started.
Client 3 started.
Client 4 started.
Client 5 started.

[DEPOSIT] Thread: Client-1 | Amount: $154.79 | Balance: $5000.00 -> $5154.79
[WITHDRAW] Thread: Client-3 | Amount: $82.66 | Balance: $5154.79 -> $5072.13
...

=== Final Report ===
Final Balance: $4674.99
Total Transactions: 15
Execution Time: 393 ms
```

---

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Java compiler (javac)

### Compilation
```bash
cd src
javac *.java
```

### Running Individual Tasks
```bash
# Task 1: Multithreading
java Lab_Task_1_Multithreading

# Task 2: Thread Synchronization
java Lab_Task_2_ThreadSynchronization

# Task 3: Concurrent Data Structures
java Lab_Task_3_ConcurrentDataStructures

# Task 4: Bank Transaction System
java Lab_Task_4_BankTransactionSystem
```

---

## Learning Outcomes

Upon completion of this lab, students will be able to:

1. **Create threads** using both Thread class extension and Runnable interface
2. **Manage concurrent execution** using `join()` and thread coordination
3. **Avoid race conditions** using `synchronized` keyword
4. **Use concurrent data structures** like CopyOnWriteArrayList and ConcurrentHashMap
5. **Design thread-safe operations** for shared resources
6. **Implement real-world scenarios** like bank transaction systems with concurrency

---

## Key Concepts Summary

| Concept | Description |
|---------|-------------|
| Thread | Lightweight process of execution within a program |
| Runnable | Interface for objects that can be run as threads |
| synchronized | Keyword to ensure only one thread executes a block/method |
| Race Condition | When multiple threads access shared data without coordination |
| CopyOnWriteArrayList | Thread-safe list implementation with copy-on-write semantics |
| ConcurrentHashMap | Thread-safe hash map without full synchronization overhead |
| Atomic Operations | Operations that complete without interruption |

---

## Notes

- All programs use appropriate error handling with try-catch blocks
- Thread names are used for clarity in output
- Each program includes progress indicators
- Synchronization is applied only where necessary
- Code includes comprehensive comments for educational purposes

---

## Submission

This documentation and all Java source files are provided as the solution to Lab 14: Concurrency.
All programs have been tested and compile successfully.
