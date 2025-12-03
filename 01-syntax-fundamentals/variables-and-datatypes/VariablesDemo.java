package com.javalearning.fundamentals;

/**
 * Demonstrates variable declaration and memory allocation.
 * 
 * UNDER THE HOOD: When you declare a primitive variable, Java allocates
 * memory on the stack. The stack is faster but limited in size. Reference
 * variables store addresses pointing to objects on the heap, which is larger
 * but slower to access. Stack operations are O(1) and deallocated automatically
 * when scope ends, while heap objects are garbage collected when no references exist.
 * 
 * WHY THIS MATTERS: Understanding primitive vs reference types is critical for:
 * - Memory efficiency and performance optimization
 * - Understanding pass-by-value behavior in method calls
 * - Preventing memory leaks and NullPointerExceptions
 * - Writing efficient code with proper variable scope
 */
public class VariablesDemo {
    
    public static void main(String[] args) {
        // ======== PRIMITIVE TYPES ========
        // Primitive type: stored directly on stack (8 bytes for long)
        // Stack = contiguous memory, faster access, automatic cleanup
        long primitiveValue = 1000L;
        int count = 42;
        boolean flag = true;
        double pi = 3.14159;
        
        // WHY: Primitives are used for performance-critical operations
        // because they avoid heap allocation and garbage collection overhead
        
        // ======== REFERENCE TYPES ========
        // Reference type: variable on stack holds address to object on heap
        // Heap = sparse memory, garbage collected, allows flexibility
        String name = "John Doe";  // String literal stored in String Pool (special heap area)
        Integer boxedInt = 100;    // Wrapper class - boxed primitive on heap
        
        // WHY: Reference types allow:
        // - Object-oriented programming (methods, inheritance, polymorphism)
        // - Dynamic sizing and flexibility
        // - Multiple references to same object
        
        // ======== MEMORY DEMONSTRATION ========
        // When you create a new String, it goes on the heap
        String str1 = new String("Hello");  // Creates new object on heap
        String str2 = new String("Hello");  // Different object, same content
        String str3 = "Hello";              // Reuses literal from String Pool
        String str4 = "Hello";              // Also references String Pool
        
        // Why String Pool exists:
        // - Strings are immutable in Java
        // - Caching identical string literals saves memory
        // - String interning is automatic for literals, manual via intern()
        
        // WHY THIS MATTERS: str3 == str4 is true (same reference)
        // but str1 == str3 is false (different objects)
        System.out.println("str3 == str4: " + (str3 == str4));  // true
        System.out.println("str1.equals(str3): " + (str1.equals(str3)));  // true
        
        // ======== VARIABLE SCOPE ========
        // Variables only exist within their scope (block)
        {
            int scopedVariable = 50;
            // scopedVariable deallocated when block ends
        }
        // scopedVariable no longer accessible - memory freed
        
        // ======== TYPE CASTING ========
        // Implicit (widening) casting - always safe
        int intVal = 100;
        long longVal = intVal;  // Automatically widens - no precision loss
        
        // Explicit (narrowing) casting - may lose data
        longVal = 150000L;
        intVal = (int) longVal;  // Explicitly cast - could lose data if > Integer.MAX_VALUE
        
        // WHY: Widening is safe (smaller to larger type)
        // Narrowing may lose precision and requires explicit cast to show intent
        
        printMemoryInfo();
    }
    
    /**
     * Demonstrates how Java memory is organized and why it matters.
     * 
     * STACK:
     * - LIFO (Last In, First Out) structure
     * - Thread-specific (each thread has own stack)
     * - Size limited (typically 512KB - 1MB per thread)
     * - Memory freed automatically when methods return
     * - Stores: primitives, references to objects
     * - Access: O(1) time complexity
     * 
     * HEAP:
     * - Shared across threads (synchronized access needed)
     * - Size limited by JVM settings (can be very large)
     * - Memory freed by garbage collector (non-deterministic)
     * - Stores: all objects and arrays
     * - Access: O(1) average, but fragmentation possible
     * 
     * Performance implications:
     * - Stack is ~10x faster than heap for access
     * - Garbage collection pauses can impact latency
     * - Heap fragmentation can reduce allocation performance
     */
    private static void printMemoryInfo() {
        Runtime runtime = Runtime.getRuntime();
        long heapSize = runtime.totalMemory();      // Total heap allocated
        long heapUsed = heapSize - runtime.freeMemory();  // Currently used
        
        System.out.println("\n=== MEMORY USAGE ===");
        System.out.println("Total heap: " + heapSize / 1024 / 1024 + " MB");
        System.out.println("Used heap: " + heapUsed / 1024 / 1024 + " MB");
        System.out.println("Free heap: " + runtime.freeMemory() / 1024 / 1024 + " MB");
        
        // WHY: Understanding heap pressure helps optimize garbage collection
        // performance and predict application behavior at scale
    }
}
