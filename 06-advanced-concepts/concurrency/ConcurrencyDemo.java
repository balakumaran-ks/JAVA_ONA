/**
 * CONCURRENCY DEMONSTRATION
 * 
 * This module explores:
 * - Thread basics (creation, lifecycle, synchronization)
 * - Synchronization primitives (synchronized, volatile, atomic)
 * - Thread-safe collections (ConcurrentHashMap, CopyOnWriteArrayList)
 * - ExecutorService and thread pools
 * - Locks and condition variables
 * - Concurrent patterns (producer-consumer, reader-writer)
 * - Deadlock and prevention
 * - Best practices
 * 
 * KEY INSIGHT: Concurrency enables multiple tasks simultaneously, but
 * introduces complexity (race conditions, deadlock, visibility issues).
 * Use proper synchronization and high-level abstractions.
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

public class ConcurrencyDemo {
    
    // ========== PART 1: THREAD BASICS ==========
    
    /**
     * Thread lifecycle:
     * 
     * NEW → RUNNABLE → RUNNING → (BLOCKED/WAITING/TIMED_WAITING) → TERMINATED
     * 
     * States:
     * - NEW: Thread created but not started
     * - RUNNABLE: Ready to run (not necessarily running)
     * - RUNNING: Currently executing on CPU
     * - BLOCKED: Waiting for monitor lock
     * - WAITING: Waiting for another thread (wait(), join())
     * - TIMED_WAITING: Waiting with timeout (sleep(), wait(timeout))
     * - TERMINATED: Execution complete
     */
    
    static class MyThread extends Thread {
        private String name;
        
        public MyThread(String name) {
            this.name = name;
        }
        
        @Override
        public void run() {
            for (int i = 0; i < 3; i++) {
                System.out.println(name + " - iteration " + i);
                try {
                    Thread.sleep(100);  // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println(name + " - done");
        }
    }
    
    static void threadBasicsDemo() {
        System.out.println("=== THREAD BASICS ===");
        
        // Create threads
        Thread t1 = new MyThread("Thread-1");
        Thread t2 = new MyThread("Thread-2");
        
        System.out.println("Starting threads:");
        t1.start();  // Start execution (calls run() in new thread)
        t2.start();
        
        System.out.println("Main thread continues (not blocked)");
        
        try {
            t1.join();  // Wait for t1 to complete
            t2.join();  // Wait for t2 to complete
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("All threads done");
    }
    
    // ========== PART 2: RACE CONDITIONS & SYNCHRONIZATION ==========
    
    /**
     * Race condition: Multiple threads accessing shared data,
     * outcome depends on timing (non-deterministic)
     * 
     * Example: Counter without synchronization
     * Thread A reads count=5, adds 1, writes 6
     * Thread B reads count=5, adds 1, writes 6
     * Expected: 7, Actual: 6 (lost update)
     * 
     * Solutions:
     * 1. synchronized: Mutual exclusion (only one thread at a time)
     * 2. volatile: Visibility (changes seen by all threads)
     * 3. atomic: Compare-and-swap (lock-free)
     * 4. final: Immutable (can't change after construction)
     */
    
    // WRONG: Race condition
    static class UnsafeCounter {
        private int count = 0;
        
        public void increment() {
            count++;  // NOT atomic: read, add, write (3 steps)
        }
        
        public int getCount() {
            return count;
        }
    }
    
    // RIGHT: Synchronized
    static class SynchronizedCounter {
        private int count = 0;
        
        public synchronized void increment() {
            count++;  // Atomic: only one thread at a time
        }
        
        public synchronized int getCount() {
            return count;
        }
    }
    
    // RIGHT: Atomic
    static class AtomicCounter {
        private AtomicInteger count = new AtomicInteger(0);
        
        public void increment() {
            count.incrementAndGet();  // Lock-free atomic operation
        }
        
        public int getCount() {
            return count.get();
        }
    }
    
    static void raceConditionDemo() {
        System.out.println("\n=== RACE CONDITIONS ===");
        
        final int iterations = 10000;
        
        // Unsafe counter
        System.out.println("Unsafe counter (expected 20000):");
        UnsafeCounter unsafe = new UnsafeCounter();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < iterations; i++) unsafe.increment();
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < iterations; i++) unsafe.increment();
        });
        
        t1.start();
        t2.start();
        try { t1.join(); t2.join(); } catch (InterruptedException e) {}
        System.out.println("  Result: " + unsafe.getCount() + " (wrong!)");
        
        // Synchronized counter
        System.out.println("Synchronized counter (expected 20000):");
        SynchronizedCounter sync = new SynchronizedCounter();
        t1 = new Thread(() -> {
            for (int i = 0; i < iterations; i++) sync.increment();
        });
        t2 = new Thread(() -> {
            for (int i = 0; i < iterations; i++) sync.increment();
        });
        
        t1.start();
        t2.start();
        try { t1.join(); t2.join(); } catch (InterruptedException e) {}
        System.out.println("  Result: " + sync.getCount() + " (correct!)");
        
        // Atomic counter
        System.out.println("Atomic counter (expected 20000):");
        AtomicCounter atomic = new AtomicCounter();
        t1 = new Thread(() -> {
            for (int i = 0; i < iterations; i++) atomic.increment();
        });
        t2 = new Thread(() -> {
            for (int i = 0; i < iterations; i++) atomic.increment();
        });
        
        t1.start();
        t2.start();
        try { t1.join(); t2.join(); } catch (InterruptedException e) {}
        System.out.println("  Result: " + atomic.getCount() + " (correct!)");
    }
    
    // ========== PART 3: SYNCHRONIZATION PRIMITIVES ==========
    
    /**
     * Synchronization options (from high to low level):
     * 
     * 1. synchronized (built-in)
     *    - Simplest
     *    - No timeout, no interruption
     *    - Automatic unlock (exception-safe)
     *    - Uses OS-level monitors
     * 
     * 2. Lock (java.util.concurrent.locks)
     *    - More control
     *    - Timeout (tryLock)
     *    - Interruptible (lockInterruptibly)
     *    - Multiple conditions
     *    - Manual unlock (must use try-finally)
     * 
     * 3. Semaphore
     *    - Multiple permits
     *    - Useful for resource pools
     * 
     * 4. CountDownLatch
     *    - One-time barrier
     *    - Threads wait for count to reach 0
     * 
     * 5. CyclicBarrier
     *    - Reusable barrier
     *    - All threads wait for others
     * 
     * 6. Volatile
     *    - Visibility only, no atomicity
     *    - Use for flags
     * 
     * 7. Atomic classes
     *    - Lock-free
     *    - Compare-and-swap
     *    - Better performance when contention low
     */
    
    static void synchronizationPrimitivesDemo() {
        System.out.println("\n=== SYNCHRONIZATION PRIMITIVES ===");
        
        // 1. synchronized
        System.out.println("1. synchronized (built-in):");
        System.out.println("   - Simple mutual exclusion");
        System.out.println("   - No timeout or interruption");
        System.out.println("   - Automatic unlock");
        
        // 2. Lock
        System.out.println("\n2. Lock (ReentrantLock):");
        ReentrantLock lock = new ReentrantLock();
        new Thread(() -> {
            if (lock.tryLock(1, TimeUnit.SECONDS)) {
                try {
                    System.out.println("   Thread got lock");
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println("   Could not acquire lock");
            }
        }).start();
        
        // 3. CountDownLatch
        System.out.println("\n3. CountDownLatch (barrier, one-time):");
        CountDownLatch latch = new CountDownLatch(3);
        for (int i = 0; i < 3; i++) {
            new Thread(() -> {
                try {
                    System.out.println("   Thread starting");
                    Thread.sleep(100);
                    latch.countDown();
                    System.out.println("   Thread done");
                } catch (InterruptedException e) {}
            }).start();
        }
        try {
            latch.await();
            System.out.println("   All threads completed");
        } catch (InterruptedException e) {}
    }
    
    // ========== PART 4: THREAD-SAFE COLLECTIONS ==========
    
    /**
     * Thread-safe collection options:
     * 
     * 1. Collections.synchronizedList (full lock)
     *    - Locks entire collection
     *    - Poor concurrency
     *    - Old approach, rarely use
     * 
     * 2. ConcurrentHashMap (segment/bucket locking)
     *    - Multiple threads can access different buckets
     *    - Better concurrency than full lock
     *    - iteration: no resize guarantee
     *    - No null keys/values
     * 
     * 3. CopyOnWriteArrayList (copy on write)
     *    - Fast reads (no lock)
     *    - Slow writes (copies entire array)
     *    - Use when reads >> writes
     * 
     * 4. BlockingQueue (producer-consumer)
     *    - Thread-safe queue
     *    - put: wait if full
     *    - take: wait if empty
     *    - Perfect for producer-consumer
     */
    
    static void threadSafeCollectionsDemo() {
        System.out.println("\n=== THREAD-SAFE COLLECTIONS ===");
        
        System.out.println("1. ConcurrentHashMap:");
        Map<String, Integer> map = new ConcurrentHashMap<>();
        ExecutorService executor = Executors.newFixedThreadPool(4);
        
        for (int i = 0; i < 4; i++) {
            final int threadId = i;
            executor.submit(() -> {
                for (int j = 0; j < 5; j++) {
                    map.put("thread" + threadId + "_key" + j, j);
                }
            });
        }
        
        try { executor.awaitTermination(2, TimeUnit.SECONDS); } catch (InterruptedException e) {}
        System.out.println("   Added " + map.size() + " entries concurrently");
        
        System.out.println("\n2. BlockingQueue (producer-consumer):");
        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(5);
        
        // Producer
        new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    queue.put(i);
                    System.out.println("   Produced: " + i);
                }
            } catch (InterruptedException e) {}
        }).start();
        
        // Consumer
        new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    Integer value = queue.take();
                    System.out.println("   Consumed: " + value);
                }
            } catch (InterruptedException e) {}
        }).start();
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
    }
    
    // ========== PART 5: EXECUTOR SERVICE & THREAD POOLS ==========
    
    /**
     * ExecutorService advantages:
     * - Decouples task from execution mechanism
     * - Reuses threads (reduces creation overhead)
     * - Queues tasks if threads busy
     * - Can easily change thread pool size
     * 
     * Thread pool types:
     * 
     * newFixedThreadPool(n):
     * - Fixed n threads
     * - Queue unbounded
     * - Best for: Known workload
     * 
     * newCachedThreadPool():
     * - Create new threads as needed
     * - Reuse idle threads (60 seconds)
     * - Best for: Bursty workload
     * 
     * newSingleThreadExecutor():
     * - Single thread
     * - Sequential task execution
     * - Best for: Ordering matters
     * 
     * newScheduledThreadPool(n):
     * - Fixed n threads
     * - Scheduled execution
     * - delay, period execution
     * 
     * ForkJoinPool:
     * - Divide and conquer
     * - Work stealing
     * - Best for: Recursive tasks
     */
    
    static void executorServiceDemo() {
        System.out.println("\n=== EXECUTOR SERVICE ===");
        
        System.out.println("1. FixedThreadPool (4 threads):");
        ExecutorService executor = Executors.newFixedThreadPool(4);
        
        for (int i = 0; i < 10; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("   Task " + taskId + " on " + Thread.currentThread().getName());
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            });
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
            System.out.println("   All tasks completed");
        } catch (InterruptedException e) {}
        
        System.out.println("\n2. ScheduledExecutor (periodic tasks):");
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        
        scheduler.scheduleAtFixedRate(() -> {
            System.out.println("   Periodic task at " + System.currentTimeMillis() % 100000);
        }, 0, 200, TimeUnit.MILLISECONDS);
        
        try { Thread.sleep(700); } catch (InterruptedException e) {}
        scheduler.shutdown();
    }
    
    // ========== PART 6: LOCKS & CONDITION VARIABLES ==========
    
    /**
     * Condition variables (wait/notify):
     * - Wait: Relinquish lock, sleep until notified
     * - Notify: Wake up one waiting thread
     * - NotifyAll: Wake up all waiting threads
     * 
     * Use case: Coordinate between threads
     * Example: Producer adds item, waits if queue full
     *          Consumer removes item, notifies producer
     */
    
    static class BoundedQueue<T> {
        private final int capacity;
        private final Queue<T> queue = new LinkedList<>();
        private final Lock lock = new ReentrantLock();
        private final Condition notFull = lock.newCondition();
        private final Condition notEmpty = lock.newCondition();
        
        public BoundedQueue(int capacity) {
            this.capacity = capacity;
        }
        
        public void put(T item) throws InterruptedException {
            lock.lock();
            try {
                while (queue.size() >= capacity) {
                    notFull.await();  // Wait if queue full
                }
                queue.add(item);
                notEmpty.signal();  // Wake up consumer
            } finally {
                lock.unlock();
            }
        }
        
        public T take() throws InterruptedException {
            lock.lock();
            try {
                while (queue.isEmpty()) {
                    notEmpty.await();  // Wait if queue empty
                }
                T item = queue.remove();
                notFull.signal();  // Wake up producer
                return item;
            } finally {
                lock.unlock();
            }
        }
    }
    
    static void conditionVariablesDemo() {
        System.out.println("\n=== CONDITION VARIABLES ===");
        
        BoundedQueue<Integer> queue = new BoundedQueue<>(3);
        
        // Producer
        new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    queue.put(i);
                    System.out.println("   Produced: " + i);
                }
            } catch (InterruptedException e) {}
        }).start();
        
        // Consumer
        new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    Integer item = queue.take();
                    System.out.println("   Consumed: " + item);
                    Thread.sleep(100);  // Slow consumer
                }
            } catch (InterruptedException e) {}
        }).start();
        
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }
    
    // ========== PART 7: DEADLOCK & PREVENTION ==========
    
    /**
     * Deadlock: Two threads waiting for each other's locks
     * 
     * Example:
     * Thread A: Lock resource1, then lock resource2
     * Thread B: Lock resource2, then lock resource1
     * 
     * Scenario:
     * A locks resource1
     * B locks resource2
     * A waits for resource2 (B has it)
     * B waits for resource1 (A has it)
     * → DEADLOCK
     * 
     * Deadlock conditions (all must be true):
     * 1. Mutual exclusion (can't share resources)
     * 2. Hold and wait (hold resource while waiting for others)
     * 3. No preemption (can't force release)
     * 4. Circular wait (cycle of waiting)
     * 
     * Prevention strategies:
     * 1. Order locks (always acquire in same order)
     * 2. Timeout (release after timeout)
     * 3. Deadlock detection (detect and resolve)
     * 4. Use higher-level abstractions (avoid explicit locking)
     */
    
    static void deadlockDemo() {
        System.out.println("\n=== DEADLOCK ===");
        
        System.out.println("Deadlock occurs when:");
        System.out.println("1. Thread A locks resource1, waits for resource2");
        System.out.println("2. Thread B locks resource2, waits for resource1");
        System.out.println("3. Both threads deadlocked, neither can proceed");
        
        System.out.println("\nDeadlock prevention:");
        System.out.println("- Always acquire locks in same order");
        System.out.println("- Use tryLock with timeout (don't wait forever)");
        System.out.println("- Use higher-level constructs (ConcurrentHashMap, etc)");
        System.out.println("- Avoid nested locks when possible");
    }
    
    // ========== PART 8: CONCURRENCY BEST PRACTICES ==========
    
    static void bestPractices() {
        System.out.println("\n=== CONCURRENCY BEST PRACTICES ===");
        
        System.out.println("✓ Prefer high-level abstractions:");
        System.out.println("  - Use ConcurrentHashMap instead of synchronized");
        System.out.println("  - Use ExecutorService instead of manual threads");
        System.out.println("  - Use BlockingQueue for producer-consumer");
        
        System.out.println("\n✓ Keep critical sections small:");
        System.out.println("  - Minimize time holding locks");
        System.out.println("  - Do expensive work outside locks");
        
        System.out.println("\n✓ Use immutable objects:");
        System.out.println("  - No synchronization needed");
        System.out.println("  - Can be safely shared");
        
        System.out.println("\n✓ Avoid nested synchronization:");
        System.out.println("  - Risk of deadlock");
        System.out.println("  - Hard to understand");
        
        System.out.println("\n✓ Document thread safety:");
        System.out.println("  - Specify which fields are thread-safe");
        System.out.println("  - Specify synchronization mechanism");
        
        System.out.println("\n✓ Test with multiple threads:");
        System.out.println("  - Single-threaded testing misses race conditions");
        System.out.println("  - Use stress tests with many threads");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        threadBasicsDemo();
        raceConditionDemo();
        synchronizationPrimitivesDemo();
        threadSafeCollectionsDemo();
        executorServiceDemo();
        conditionVariablesDemo();
        deadlockDemo();
        bestPractices();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ Race conditions occur without synchronization");
        System.out.println("✓ Use high-level abstractions (ExecutorService, etc)");
        System.out.println("✓ Prefer ConcurrentHashMap over synchronized");
        System.out.println("✓ BlockingQueue perfect for producer-consumer");
        System.out.println("✓ Atomic classes for simple counters");
        System.out.println("✓ Keep critical sections small");
        System.out.println("✓ Avoid nested locks (deadlock risk)");
        System.out.println("=".repeat(60));
    }
}
