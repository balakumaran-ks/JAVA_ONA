package com.javalearning.advanced;

import java.util.*;
import java.util.concurrent.*;

/**
 * GENERICS: Type-safe collections and methods.
 * 
 * PROBLEM: Before generics, collections stored Objects, requiring casting:
 * List list = new ArrayList();
 * list.add("hello");
 * String s = (String) list.get(0);  // Unsafe cast, runtime error if wrong type
 * 
 * SOLUTION: Generics add compile-time type checking:
 * List<String> list = new ArrayList<String>();
 * String s = list.get(0);  // No cast needed, type-safe
 * 
 * BENEFITS:
 * - Compile-time type safety: errors caught before runtime
 * - Eliminates casting: cleaner code
 * - Self-documenting: List<String> clear about contents
 * - Performance: no runtime casting overhead
 * 
 * UNDER THE HOOD - Type Erasure:
 * Generics are compile-time only. After compilation:
 * List<String> becomes List (generics removed)
 * This is for backward compatibility with pre-generics code.
 * 
 * IMPLICATIONS:
 * - Cannot check instanceof at runtime: (list instanceof List<String>) - compile error
 * - Cannot create generic arrays: new T[10] - doesn't work
 * - Primitive types must be boxed: List<int> invalid, use List<Integer>
 */
public class GenericsDemo {
    
    /**
     * Generic class: works with any type T.
     * 
     * TYPE PARAMETER: T is placeholder for any type
     * When instantiated: Container<String>, Container<Integer>, etc.
     */
    public static class Container<T> {
        private T value;
        
        public void setValue(T value) {
            this.value = value;
        }
        
        public T getValue() {
            return value;
        }
    }
    
    /**
     * Generic method: type parameter for specific method.
     * 
     * Return type <T> specifies T is type parameter (not same as class T)
     * Each call can have different T
     */
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.println(element);
        }
    }
    
    /**
     * Bounded type parameter: restricts T to subtypes of Number.
     * 
     * BENEFIT: Can use methods from Number class on T
     */
    public static <T extends Number> double sum(T[] numbers) {
        double total = 0;
        for (T number : numbers) {
            total += number.doubleValue();
        }
        return total;
    }
    
    /**
     * Wildcards: unknown types with flexibility.
     * 
     * <? extends Number>: accepts any subclass of Number
     * <? super String>: accepts any superclass of String
     * <?> unbounded: accepts anything
     */
    public static double sumList(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
    
    public static void main(String[] args) {
        System.out.println("===== GENERICS =====\n");
        
        // Type-safe container
        Container<String> stringContainer = new Container<>();
        stringContainer.setValue("Hello");
        System.out.println("String container: " + stringContainer.getValue());
        
        Container<Integer> intContainer = new Container<>();
        intContainer.setValue(42);
        System.out.println("Integer container: " + intContainer.getValue());
        
        // Generic method
        System.out.println("\nPrinting String array:");
        String[] words = {"Hello", "World", "Java"};
        printArray(words);
        
        // Bounded type parameter
        System.out.println("\nSum of [1, 2, 3, 4]:");
        Integer[] numbers = {1, 2, 3, 4};
        System.out.println(sum(numbers));
        
        // Wildcards
        System.out.println("\nSum of list [1.5, 2.5, 3.5]:");
        List<Double> doubleList = Arrays.asList(1.5, 2.5, 3.5);
        System.out.println(sumList(doubleList));
    }
}

/**
 * CONCURRENCY: Managing multiple threads safely.
 * 
 * PROBLEM: Modern CPUs have multiple cores
 * Single-threaded programs use only one core = wasted capacity
 * 
 * SOLUTION: Threads enable concurrent execution
 * 
 * CHALLENGES:
 * - Race conditions: multiple threads modify same data
 * - Deadlock: threads waiting for each other indefinitely
 * - Visibility: one thread doesn't see changes made by another
 * - Context switching overhead
 * 
 * JAVA CONCURRENCY:
 * - Threads: lightweight execution units
 * - Synchronized: mutual exclusion (only one thread at a time)
 * - Volatile: ensures visibility across threads
 * - Locks: ReentrantLock for fine-grained control
 * - Collections: ConcurrentHashMap, CopyOnWriteArrayList
 * - ExecutorService: thread pool management
 * - Futures: handle async results
 * 
 * REAL-WORLD USE:
 * - Web servers: handle multiple client connections
 * - Data processing: parallel computation on multi-core
 * - UI applications: keep UI responsive while computing
 * - Game engines: input, physics, rendering in parallel
 */
public class ConcurrencyDemo {
    
    /**
     * Shared counter with synchronization.
     * 
     * WITHOUT synchronized: race condition
     * Multiple threads might read/write simultaneously, causing lost updates
     * 
     * WITH synchronized: mutual exclusion
     * Only one thread can execute critical section at a time
     */
    static class Counter {
        private int count = 0;
        
        // Synchronized: ensures thread safety
        // Only one thread executes this method at a time
        public synchronized void increment() {
            // This operation is NOT atomic without synchronization:
            // 1. Read current value
            // 2. Add one
            // 3. Write new value
            // Multiple threads can interleave, losing updates
            count++;
        }
        
        public synchronized int getCount() {
            return count;
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("\n===== CONCURRENCY =====\n");
        
        Counter counter = new Counter();
        int threadCount = 10;
        int incrementsPerThread = 1000;
        
        // Create threads
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < threadCount; i++) {
            threads.add(new Thread(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    counter.increment();
                }
            }));
        }
        
        // Start all threads
        for (Thread t : threads) {
            t.start();
        }
        
        // Wait for completion
        for (Thread t : threads) {
            t.join();
        }
        
        System.out.println("Expected count: " + (threadCount * incrementsPerThread));
        System.out.println("Actual count: " + counter.getCount());
        System.out.println("(With synchronization, should match)");
        
        // ExecutorService example
        System.out.println("\n--- ExecutorService (Thread Pool) ---");
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Executing task " + taskId + " on " + 
                    Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);  // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Completed task " + taskId);
            });
        }
        
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("All tasks completed");
    }
}
