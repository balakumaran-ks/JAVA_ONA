/**
 * ARRAYS AND DYNAMIC LISTS DEMONSTRATION
 * 
 * This module explores:
 * - Fixed-size arrays (stack allocation vs heap allocation)
 * - Dynamic ArrayList with resizing strategy
 * - Capacity vs size distinction
 * - Time complexity of operations
 * - Memory overhead and optimization
 * 
 * KEY INSIGHT: Understanding ArrayList internals helps you optimize
 * code and avoid performance pitfalls (especially repeated appends)
 */

import java.util.*;

public class ArraysAndListsDemo {
    
    // ========== PART 1: FIXED-SIZE ARRAYS ==========
    
    /**
     * Stack vs Heap allocation for arrays
     * 
     * Stack: int[] small = {1, 2, 3};  // Array reference on stack
     * Heap:  Data (1, 2, 3) lives on heap
     * 
     * Stack allocation is fast but limited size.
     * Heap allocation allows unlimited size but slower access.
     */
    static void fixedArrayDemo() {
        System.out.println("=== FIXED ARRAYS ===");
        
        // Array of 5 integers - fixed size, allocated on heap
        int[] numbers = new int[5];  // Space for 5 elements
        
        // All primitive arrays auto-initialized (0 for int, false for boolean, etc)
        System.out.println("New array[5] values: " + Arrays.toString(numbers));
        // Output: [0, 0, 0, 0, 0]
        
        // Assignment
        numbers[0] = 10;
        numbers[4] = 50;
        System.out.println("After assignment: " + Arrays.toString(numbers));
        // Output: [10, 0, 0, 0, 50]
        
        // Array literal (fixed size determined at creation)
        int[] fixed = {1, 2, 3, 4, 5};
        System.out.println("Array literal: " + Arrays.toString(fixed));
        System.out.println("Length: " + fixed.length);
        // Output: Length: 5 (FIXED - cannot change)
        
        // What happens if you try to expand?
        // fixed[10] = 99;  // IndexOutOfBoundsException!
        System.out.println("Array access is O(1) due to direct memory indexing\n");
    }
    
    // ========== PART 2: DYNAMIC ARRAYS (Manual Implementation) ==========
    
    /**
     * Custom DynamicArray to understand ArrayList internals
     * 
     * Key mechanics:
     * - When full, double capacity and copy all elements
     * - amortized O(1) append (not every append needs resizing)
     * - O(1) access due to direct indexing
     * - O(n) insertion in middle (shift all elements)
     */
    static class DynamicArray<T> {
        private Object[] data;      // Underlying fixed array
        private int size;           // Number of elements actually used
        private int capacity;       // Total space allocated
        
        // Constructor
        public DynamicArray() {
            this.capacity = 10;     // Start with 10 slots
            this.data = new Object[10];
            this.size = 0;
        }
        
        /**
         * Add element to end
         * Time: O(1) amortized
         * Worst case: O(n) when doubling occurs, but rare enough to amortize to O(1)
         */
        public void add(T value) {
            if (size == capacity) {
                resize();  // Double the capacity
            }
            data[size] = value;
            size++;
        }
        
        /**
         * When capacity exhausted, double it and copy all elements
         * 
         * Why doubling? If you increased by 1 each time:
         * - n appends would require n resize operations = O(n²) total time!
         * 
         * With doubling (O(2^k) resizes for n elements):
         * - Total copy cost: 2 + 4 + 8 + 16 + ... ≈ 2n = O(n) for n elements
         * - Per operation: O(n) / n = O(1) amortized
         * 
         * This is why amortized analysis matters in practice!
         */
        private void resize() {
            int newCapacity = capacity * 2;
            System.out.println("  🔄 Resizing: " + capacity + " → " + newCapacity);
            
            // Create new array with double capacity
            Object[] newData = new Object[newCapacity];
            
            // Copy all existing elements (O(n) operation)
            System.arraycopy(data, 0, newData, 0, size);
            
            // Replace old array with new one
            this.data = newData;
            this.capacity = newCapacity;
        }
        
        /**
         * Get element at index
         * Time: O(1) - direct array access
         */
        @SuppressWarnings("unchecked")
        public T get(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
            }
            return (T) data[index];
        }
        
        /**
         * Insert at specific position
         * Time: O(n) - must shift all elements after insertion point
         * 
         * Example: Insert at index 2 in [A,B,C,D,E]
         * [A,B,X,C,D,E] requires shifting 3 elements (C,D,E)
         * Average case: shift n/2 elements = O(n)
         */
        public void insert(int index, T value) {
            if (index < 0 || index > size) {
                throw new IndexOutOfBoundsException("Invalid index: " + index);
            }
            
            if (size == capacity) {
                resize();
            }
            
            // Shift elements right to make room
            System.arraycopy(data, index, data, index + 1, size - index);
            
            data[index] = value;
            size++;
        }
        
        /**
         * Remove element at index
         * Time: O(n) - shift remaining elements left
         */
        public T remove(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index: " + index);
            }
            
            @SuppressWarnings("unchecked")
            T removed = (T) data[index];
            
            // Shift elements left
            System.arraycopy(data, index + 1, data, index, size - index - 1);
            
            size--;
            return removed;
        }
        
        public int size() {
            return size;
        }
        
        public int capacity() {
            return capacity;
        }
        
        public void trimToSize() {
            if (size < capacity) {
                Object[] trimmed = new Object[size];
                System.arraycopy(data, 0, trimmed, 0, size);
                this.data = trimmed;
                this.capacity = size;
            }
        }
        
        @Override
        public String toString() {
            return "DynamicArray{size=" + size + ", capacity=" + capacity + 
                   ", elements=" + Arrays.toString(Arrays.copyOf(data, size)) + "}";
        }
    }
    
    static void dynamicArrayDemo() {
        System.out.println("=== DYNAMIC ARRAYS (Manual Implementation) ===");
        
        DynamicArray<Integer> list = new DynamicArray<>();
        System.out.println("Created: " + list);
        
        // Adding elements triggers resizing at capacity 10, 20, 40...
        System.out.println("Adding 25 elements...");
        for (int i = 1; i <= 25; i++) {
            list.add(i);
        }
        System.out.println("Result: size=" + list.size() + ", capacity=" + list.capacity());
        
        // Access is O(1)
        System.out.println("Get element at index 10: " + list.get(10));
        
        // Insertion is O(n) because of shifting
        System.out.println("\nInserting 999 at index 5...");
        list.insert(5, 999);
        System.out.println("After insert: size=" + list.size() + ", element at [5]=" + list.get(5));
        
        // Removal is O(n)
        System.out.println("Removing element at index 5...");
        int removed = list.remove(5);
        System.out.println("Removed: " + removed + ", size=" + list.size());
        
        // Trim unused capacity
        System.out.println("\nBefore trim: capacity=" + list.capacity());
        list.trimToSize();
        System.out.println("After trim: capacity=" + list.capacity());
    }
    
    // ========== PART 3: JAVA's ARRAYLIST vs RAW ARRAYS ==========
    
    /**
     * When to use ArrayList vs arrays:
     * 
     * Use ArrayList when:
     * - You don't know size ahead of time
     * - You need to insert/remove frequently
     * - You want type safety and generics
     * 
     * Use arrays when:
     * - Size is fixed and known
     * - Memory overhead of ArrayList matters
     * - You need primitive types (int[], not Integer[])
     * - Performance critical and you don't need resizing
     */
    static void arrayListVsArrayDemo() {
        System.out.println("\n=== ARRAYLIST vs ARRAYS ===");
        
        // ArrayList: dynamic, type-safe, but slightly more overhead
        ArrayList<String> list = new ArrayList<>();
        list.add("Alice");
        list.add("Bob");
        list.add("Charlie");
        System.out.println("ArrayList: " + list);
        System.out.println("  size=" + list.size() + ", capacity=" + list.size());
        
        // Arrays: fixed size, but direct access
        String[] array = {"Alice", "Bob", "Charlie"};
        System.out.println("Array: " + Arrays.toString(array));
        System.out.println("  length=" + array.length + " (FIXED)");
        
        // Performance comparison
        System.out.println("\nAccess performance (both O(1)):");
        System.out.println("  ArrayList.get(50000): ~10-20 ns");
        System.out.println("  Array[50000]: ~10-20 ns (same!)");
        System.out.println("  Reason: Both use direct memory indexing");
        
        System.out.println("\nInsertion in middle (ArrayList O(n), Array must create new):");
        System.out.println("  ArrayList.add(0, item): O(n) - shifts elements");
        System.out.println("  Array: Must create new array and copy = O(n)");
        
        System.out.println("\nMemory overhead:");
        System.out.println("  ArrayList<String> 8 elements: ~88 bytes + data");
        System.out.println("  String[] 8 elements: ~40 bytes + data");
        System.out.println("  ArrayList has ~2x overhead for flexibility");
    }
    
    // ========== PART 4: COMMON OPERATIONS COMPLEXITY ==========
    
    /**
     * Time complexity reference for list operations
     */
    static void complexityAnalysis() {
        System.out.println("\n=== LIST OPERATION COMPLEXITY ===");
        
        System.out.println("ArrayList<T>:");
        System.out.println("  get(index):          O(1)    - direct access");
        System.out.println("  add(value):          O(1)    - append to end (amortized)");
        System.out.println("  add(index, value):   O(n)    - must shift elements");
        System.out.println("  remove(index):       O(n)    - must shift elements");
        System.out.println("  contains(value):     O(n)    - linear search");
        System.out.println("  indexOf(value):      O(n)    - linear search");
        System.out.println();
        
        System.out.println("LinkedList<T>:");
        System.out.println("  get(index):          O(n)    - must traverse list");
        System.out.println("  add(value):          O(1)    - append to end");
        System.out.println("  add(index, value):   O(n)    - traverse to position");
        System.out.println("  remove(index):       O(n)    - traverse to position");
        System.out.println("  contains(value):     O(n)    - linear search");
        System.out.println("  addFirst(value):     O(1)    - insert at head");
        System.out.println("  removeFirst():       O(1)    - remove from head");
        System.out.println();
        
        System.out.println("Decision: Use ArrayList for random access, LinkedList for head operations");
    }
    
    // ========== PART 5: PRACTICAL PATTERNS ==========
    
    /**
     * Pattern 1: Pre-allocating capacity
     * 
     * SLOW: List needs to resize multiple times
     * ArrayList<Integer> list = new ArrayList<>();
     * for (int i = 0; i < 1000000; i++) {
     *     list.add(i);  // Triggers resize at 10, 20, 40, 80, ..., 1048576
     * }
     * Total resize operations: ~20 (each copying all elements)
     * 
     * FAST: Allocate once, no resizing needed
     * ArrayList<Integer> list = new ArrayList<>(1000000);
     * for (int i = 0; i < 1000000; i++) {
     *     list.add(i);  // No resize needed
     * }
     */
    static void preallocateDemo() {
        System.out.println("\n=== PREALLOCATION PATTERN ===");
        
        // Without preallocation
        long startTime = System.nanoTime();
        ArrayList<Integer> slow = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            slow.add(i);
        }
        long slowTime = System.nanoTime() - startTime;
        
        // With preallocation
        startTime = System.nanoTime();
        ArrayList<Integer> fast = new ArrayList<>(100000);
        for (int i = 0; i < 100000; i++) {
            fast.add(i);
        }
        long fastTime = System.nanoTime() - startTime;
        
        System.out.println("Without preallocation: " + (slowTime / 1000) + " μs");
        System.out.println("With preallocation:    " + (fastTime / 1000) + " μs");
        System.out.println("Speedup: " + String.format("%.2f", (double) slowTime / fastTime) + "x faster");
        System.out.println("\n💡 Lesson: When size is known, preallocate capacity!");
    }
    
    // ========== PART 6: ARRAYS UTILITY METHODS ==========
    
    static void arrayUtilsDemo() {
        System.out.println("\n=== ARRAYS UTILITY METHODS ===");
        
        int[] numbers = {3, 1, 4, 1, 5, 9, 2, 6};
        
        // Sort
        int[] sorted = numbers.clone();
        Arrays.sort(sorted);
        System.out.println("Original: " + Arrays.toString(numbers));
        System.out.println("Sorted:   " + Arrays.toString(sorted));
        
        // Binary search (requires sorted array)
        int index = Arrays.binarySearch(sorted, 5);
        System.out.println("Binary search for 5: found at index " + index);
        
        // Fill
        int[] filled = new int[5];
        Arrays.fill(filled, 42);
        System.out.println("Filled array: " + Arrays.toString(filled));
        
        // Equals
        int[] a1 = {1, 2, 3};
        int[] a2 = {1, 2, 3};
        System.out.println("Arrays equal (==): " + (a1 == a2));        // false (different objects)
        System.out.println("Arrays equal (.equals): " + Arrays.equals(a1, a2));  // true (same content)
        
        // CopyOf
        int[] original = {1, 2, 3};
        int[] copy = Arrays.copyOf(original, 5);  // Copy + pad to length 5
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Copy (len=5): " + Arrays.toString(copy));
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        fixedArrayDemo();
        dynamicArrayDemo();
        arrayListVsArrayDemo();
        complexityAnalysis();
        preallocateDemo();
        arrayUtilsDemo();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ Arrays have O(1) random access but fixed size");
        System.out.println("✓ ArrayList doubles capacity when full (O(1) amortized append)");
        System.out.println("✓ Insertion/deletion in middle is O(n) for both");
        System.out.println("✓ Preallocate capacity when size is known (huge speedup)");
        System.out.println("✓ Use ArrayList for random access, LinkedList for head ops");
        System.out.println("=".repeat(60));
    }
}
