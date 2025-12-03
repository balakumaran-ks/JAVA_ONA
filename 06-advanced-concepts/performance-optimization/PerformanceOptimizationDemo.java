/**
 * PERFORMANCE OPTIMIZATION DEMONSTRATION
 * 
 * This module explores:
 * - JVM memory management (heap, stack, GC)
 * - Garbage collection tuning
 * - Profiling and benchmarking
 * - Micro-optimizations
 * - Common performance anti-patterns
 * - Performance best practices
 * 
 * KEY INSIGHT: Understand where time is spent before optimizing.
 * 80% of time in 20% of code. Profile first, optimize second.
 */

public class PerformanceOptimizationDemo {
    
    // ========== PART 1: MEMORY MANAGEMENT ==========
    
    /**
     * JVM Memory Layout:
     * 
     * [Heap]                          [Stack]
     * - Objects created with new()    - Primitive variables
     * - Reference types (String, etc) - Method calls & parameters
     * - Shared between threads        - Automatic cleanup when method ends
     * - Garbage collected             - Limited size (stack overflow if exceeded)
     * - Thread-safe (thread-local)    - Fast (just pointer increment)
     * 
     * Heap allocation cost:
     * 1. Find free memory
     * 2. Allocate space
     * 3. Initialize fields
     * 4. ~15-20 CPU cycles (modern CPU: 4-5 GHz = 3-5 ns)
     * 
     * Example:
     * int x = 5;              // Stack: 4 bytes, instant
     * Integer x = new Integer(5);  // Heap: 16+ bytes + allocation cost
     */
    static void memoryManagementDemo() {
        System.out.println("=== MEMORY MANAGEMENT ===");
        
        System.out.println("\nStack vs Heap:");
        System.out.println("Stack allocation: int[] arr = {1,2,3};");
        System.out.println("  - Very fast (just pointer increment)");
        System.out.println("  - Limited size (typically 1-8 MB per thread)");
        System.out.println("  - Automatic cleanup");
        
        System.out.println("\nHeap allocation: Integer i = new Integer(5);");
        System.out.println("  - Slower (find free space, initialize)");
        System.out.println("  - Large size (typically 128MB to 4GB+)");
        System.out.println("  - Garbage collected (non-deterministic timing)");
        
        System.out.println("\nMemory usage examples:");
        System.out.println("  Object reference: 8 bytes (64-bit JVM)");
        System.out.println("  Object header: 12-16 bytes");
        System.out.println("  Integer object: 16 bytes total");
        System.out.println("  ArrayList(10): ~88 bytes + array 40 bytes");
        
        System.out.println("\nString interning (saves memory):");
        String s1 = "hello";
        String s2 = "hello";
        System.out.println("  s1 == s2: " + (s1 == s2));  // true (same object)
        System.out.println("  String constants are interned automatically");
    }
    
    // ========== PART 2: GARBAGE COLLECTION ==========
    
    /**
     * Garbage Collection Process:
     * 
     * 1. Mark phase: Traverse from GC roots, mark reachable objects
     *    - GC roots: Stack variables, static fields, running threads
     *    - Time: O(heap size)
     * 
     * 2. Sweep phase: Deallocate unreachable objects
     *    - Time: O(dead objects)
     * 
     * 3. Compact phase (optional): Move objects together
     *    - Reduces fragmentation
     *    - Improves cache locality
     *    - Time: O(live objects)
     * 
     * Generational GC (Java default):
     * - Young generation: Most objects die young
     *   - Frequent, fast minor GC
     *   - Small collection size
     * 
     * - Old generation: Long-lived objects
     *   - Infrequent, slow full GC
     *   - Large collection size
     * 
     * JVM flags for tuning:
     * -Xmx4G           → Max heap 4GB
     * -Xms4G           → Initial heap 4GB (avoid resizing)
     * -XX:+UseG1GC    → G1 garbage collector (low latency)
     * -XX:+PrintGCDetails → Log GC events
     */
    static void garbageCollectionDemo() {
        System.out.println("\n=== GARBAGE COLLECTION ===");
        
        System.out.println("Garbage collection phases:");
        System.out.println("1. Mark: Find reachable objects from roots");
        System.out.println("   - GC roots: stack, static fields, threads");
        System.out.println("   - Time: proportional to heap size");
        
        System.out.println("\n2. Sweep: Delete unreachable objects");
        System.out.println("   - Time: proportional to dead objects");
        
        System.out.println("\n3. Compact: Move objects together (optional)");
        System.out.println("   - Reduces fragmentation");
        System.out.println("   - Improves cache efficiency");
        System.out.println("   - Time: proportional to live objects");
        
        System.out.println("\nGenerational hypothesis:");
        System.out.println("- 'Most objects die young' - create in Young Gen");
        System.out.println("- Minor GC: Young Gen frequent, fast (young objects)");
        System.out.println("- Major GC: Old Gen infrequent, slow (old objects)");
        
        System.out.println("\nGC tuning tips:");
        System.out.println("- Minimize object allocation (reuse, object pools)");
        System.out.println("- Avoid promoting objects to Old Gen (long-lived)");
        System.out.println("- Use object pools for frequently created objects");
        System.out.println("- Profile GC pauses, adjust heap size accordingly");
    }
    
    // ========== PART 3: PROFILING & BENCHMARKING ==========
    
    /**
     * Types of profiling:
     * 
     * 1. CPU profiling: Which methods consume most CPU?
     *    - jstat: JVM statistics
     *    - JProfiler: GUI profiler
     *    - YourKit: Continuous profiler
     *    - Chrome DevTools: JavaScript (for comparison)
     * 
     * 2. Memory profiling: Which objects consume most memory?
     *    - jmap: Heap dump
     *    - Eclipse MAT: Memory analyzer
     *    - YourKit: Memory profiler
     * 
     * 3. Lock profiling: Where is contention?
     *    - JProfiler: Lock contention view
     *    - Thread dump analysis
     * 
     * Benchmarking best practices:
     * - Use JMH (Java Microbenchmark Harness)
     * - Warm up JIT before measuring
     * - Multiple iterations
     * - Measure wall-clock time, not just code
     * - Account for GC pauses
     */
    static void profilingBenchmarkingDemo() {
        System.out.println("\n=== PROFILING & BENCHMARKING ===");
        
        System.out.println("Profiling tools:");
        System.out.println("- jstat: Monitor heap, GC, class loading");
        System.out.println("  Usage: jstat -gc -h10 <pid> 1000 (every 1 second)");
        
        System.out.println("\n- jmap: Dump heap to file");
        System.out.println("  Usage: jmap -dump:live,format=b,file=heap.bin <pid>");
        
        System.out.println("\n- jprofile: CPU + memory profiling");
        System.out.println("  Usage: java -agentlib:jdwp=transport=dt_socket ... Main");
        
        System.out.println("\n- JMH: Java Microbenchmark Harness");
        System.out.println("  Best for precise timing of code snippets");
        System.out.println("  Handles JIT compilation, GC, warmup");
        
        // Simple benchmark example
        System.out.println("\nSimple benchmark (string concatenation):");
        
        int iterations = 100000;
        
        // String concatenation with +
        long start = System.nanoTime();
        String result = "";
        for (int i = 0; i < iterations; i++) {
            result += i;  // Creates new String each iteration
        }
        long naiveTime = System.nanoTime() - start;
        
        // StringBuilder (better)
        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append(i);
        }
        long sbTime = System.nanoTime() - start;
        
        System.out.println("String concat (+):  " + (naiveTime / 1_000_000) + " ms");
        System.out.println("StringBuilder:      " + (sbTime / 1_000_000) + " ms");
        System.out.println("Speedup: " + String.format("%.1f", (double) naiveTime / sbTime) + "x faster");
    }
    
    // ========== PART 4: MICRO-OPTIMIZATIONS ==========
    
    /**
     * Common micro-optimizations:
     * 
     * 1. Use StringBuilder for string concatenation
     *    String s = "";
     *    for (int i = 0; i < n; i++) s += i;  // Creates n strings
     *    
     *    StringBuilder sb = new StringBuilder();
     *    for (int i = 0; i < n; i++) sb.append(i);  // 1 StringBuilder
     *    String s = sb.toString();
     * 
     * 2. Cache array length in loops
     *    for (int i = 0; i < array.length; i++)  // Reads length each iteration
     *    
     *    int len = array.length;
     *    for (int i = 0; i < len; i++)  // Length cached
     * 
     * 3. Use enhanced for loop when possible
     *    for (int i = 0; i < list.size(); i++)  // Calls size() each iteration
     *    
     *    for (Integer val : list)  // No size() calls
     * 
     * 4. Avoid boxing/unboxing
     *    Integer i = 5;  // Boxing (new Integer)
     *    int j = i;      // Unboxing (i.intValue())
     *    Use int when possible, Integer only for collections
     * 
     * 5. Use primitive arrays
     *    Integer[] arr = new Integer[1000];  // 16KB + 8000 bytes = 8.02KB per element
     *    int[] arr = new int[1000];          // 4000 bytes = 4 bytes per element
     */
    static void microOptimizationsDemo() {
        System.out.println("\n=== MICRO-OPTIMIZATIONS ===");
        
        System.out.println("1. String concatenation:");
        optimizationComparison("String concat", () -> {
            String s = "";
            for (int i = 0; i < 10000; i++) {
                s += i;
            }
        }, "StringBuilder", () -> {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 10000; i++) {
                sb.append(i);
            }
        });
        
        System.out.println("\n2. Array length caching:");
        int[] arr = new int[1000];
        optimizationComparison("Without cache", () -> {
            int sum = 0;
            for (int i = 0; i < arr.length; i++) {
                sum += arr[i];
            }
        }, "With cache", () -> {
            int sum = 0;
            int len = arr.length;
            for (int i = 0; i < len; i++) {
                sum += arr[i];
            }
        });
        
        System.out.println("\n3. Boxing overhead:");
        optimizationComparison("Integer boxing", () -> {
            Integer sum = 0;
            for (int i = 0; i < 100000; i++) {
                sum += i;
            }
        }, "Primitive int", () -> {
            int sum = 0;
            for (int i = 0; i < 100000; i++) {
                sum += i;
            }
        });
    }
    
    static void optimizationComparison(String name1, Runnable r1, String name2, Runnable r2) {
        // Warmup
        for (int w = 0; w < 5; w++) {
            r1.run();
            r2.run();
        }
        
        // Measure
        long start = System.nanoTime();
        for (int i = 0; i < 1000; i++) r1.run();
        long time1 = System.nanoTime() - start;
        
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) r2.run();
        long time2 = System.nanoTime() - start;
        
        System.out.println("  " + name1 + ": " + (time1 / 1_000_000) + " ms");
        System.out.println("  " + name2 + ": " + (time2 / 1_000_000) + " ms");
        System.out.println("  Difference: " + String.format("%.2f", (double) time1 / time2) + "x");
    }
    
    // ========== PART 5: PERFORMANCE ANTI-PATTERNS ==========
    
    /**
     * Things that kill performance:
     * 
     * 1. Creating objects in tight loops
     *    List objects = new ArrayList<>();  // Outside loop
     *    for (int i = 0; i < 1000000; i++) {
     *        objects.add(new Object());  // Creates 1M objects!
     *    }
     *    Solution: Reuse objects, object pools
     * 
     * 2. String concatenation with +
     *    String s = a + b + c + d;  // Creates 6 intermediate strings
     *    Solution: Use StringBuilder
     * 
     * 3. Synchronization on hot path
     *    public synchronized int get() { return value; }
     *    Solution: Use ConcurrentHashMap, volatile, atomics
     * 
     * 4. ArrayList.add(0, item) in loop
     *    for (int i = 0; i < n; i++) {
     *        list.add(0, i);  // O(n) each iteration = O(n²) total!
     *    }
     *    Solution: Use LinkedList for head insertion, or build differently
     * 
     * 5. Exception handling in normal path
     *    try {
     *        return map.get(key).getValue();
     *    } catch (NullPointerException e) {
     *        return defaultValue;
     *    }
     *    Solution: Use containsKey() or getOrDefault()
     */
    static void antiPatternsDemo() {
        System.out.println("\n=== PERFORMANCE ANTI-PATTERNS ===");
        
        System.out.println("\n1. AVOID: List.add(0, item) in loop (O(n²)):");
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        long start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list.add(0, i);  // Each add shifts all elements!
        }
        long badTime = System.nanoTime() - start;
        
        System.out.println("   Time: " + (badTime / 1_000_000) + " ms for 1000 elements");
        System.out.println("   Solution: Use LinkedList or build in reverse");
        
        System.out.println("\n2. AVOID: String concat in loop:");
        System.out.println("   String s = \"\";");
        System.out.println("   for (int i = 0; i < n; i++) s += i;  // Creates n strings");
        System.out.println("   Solution: Use StringBuilder");
        
        System.out.println("\n3. AVOID: Synchronization on hot path:");
        System.out.println("   public synchronized int getValue() { ... }");
        System.out.println("   Solution: Use ConcurrentHashMap, volatile, atomics");
        
        System.out.println("\n4. AVOID: Exception-based control flow:");
        System.out.println("   try { return map.get(key).value; }");
        System.out.println("   catch (NPE e) { return default; }");
        System.out.println("   Solution: Use containsKey() or getOrDefault()");
    }
    
    // ========== PART 6: PROFILING BEST PRACTICES ==========
    
    static void bestPractices() {
        System.out.println("\n=== BEST PRACTICES ===");
        
        System.out.println("Performance optimization checklist:");
        System.out.println("□ Profile first - don't guess");
        System.out.println("□ Measure wall-clock time, not just code");
        System.out.println("□ Account for GC, JIT warmup, OS scheduling");
        System.out.println("□ Optimize hot path (80/20 rule)");
        System.out.println("□ Use StringBuilder for string concatenation");
        System.out.println("□ Minimize object allocation in loops");
        System.out.println("□ Choose right collection (HashMap, ArrayList, etc)");
        System.out.println("□ Use primitive arrays when possible");
        System.out.println("□ Avoid unnecessary boxing/unboxing");
        System.out.println("□ Cache computed values");
        System.out.println("□ Use JMH for precise microbenchmarks");
        System.out.println("□ Monitor GC pauses in production");
        
        System.out.println("\nPerformance vs maintainability:");
        System.out.println("- Readable code > micro-optimizations");
        System.out.println("- Profile-driven optimization > guessing");
        System.out.println("- Algorithmic improvements > tweaks");
        System.out.println("- Good design > assembly-level hacks");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        memoryManagementDemo();
        garbageCollectionDemo();
        profilingBenchmarkingDemo();
        microOptimizationsDemo();
        antiPatternsDemo();
        bestPractices();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ Profile before optimizing");
        System.out.println("✓ Use StringBuilder for string concatenation");
        System.out.println("✓ Minimize object allocation in loops");
        System.out.println("✓ Choose the right data structure");
        System.out.println("✓ Use primitive arrays/types when possible");
        System.out.println("✓ Avoid synchronized on hot paths");
        System.out.println("✓ Cache array lengths and computed values");
        System.out.println("✓ Readable code > micro-optimizations");
        System.out.println("=".repeat(60));
    }
}
