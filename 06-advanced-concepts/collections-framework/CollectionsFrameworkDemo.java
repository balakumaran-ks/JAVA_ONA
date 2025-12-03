/**
 * COLLECTIONS FRAMEWORK DEEP DIVE
 * 
 * This module explores:
 * - ArrayList internals (resizing strategy, capacity vs size)
 * - HashMap internals (hashing, collision resolution, load factor)
 * - TreeMap internals (Red-Black trees, balanced operations)
 * - Choosing the right collection
 * - Thread safety in collections
 * 
 * KEY INSIGHT: Understanding internals helps predict performance
 * and choose optimal structures for specific use cases.
 */

import java.util.*;

public class CollectionsFrameworkDemo {
    
    // ========== PART 1: ARRAYLIST INTERNALS ==========
    
    /**
     * ArrayList structure:
     * - Backed by Object[] array
     * - Capacity: current allocated size
     * - Size: number of elements actually stored
     * 
     * Operations:
     * - get(i): O(1) - direct array access
     * - add(): O(1) amortized - append to end
     * - add(index, value): O(n) - must shift elements
     * - remove(index): O(n) - must shift elements
     * - contains(): O(n) - linear search
     */
    static void arrayListInternals() {
        System.out.println("=== ARRAYLIST INTERNALS ===");
        
        ArrayList<String> list = new ArrayList<>();
        System.out.println("New ArrayList created");
        
        // Adding elements - capacity grows as needed
        System.out.println("\nAdding elements (capacity expands automatically):");
        for (int i = 1; i <= 15; i++) {
            list.add("Item" + i);
            // In real ArrayList, capacity doubles when full
            // Capacity: 10 → 15 → 22 → 33 → ...
        }
        System.out.println("Size: " + list.size() + " elements");
        
        // Access is fast
        System.out.println("\nAccessing elements (O(1)):");
        long start = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            String s = list.get(0);  // First
            s = list.get(list.size() - 1);  // Last
        }
        long accessTime = System.nanoTime() - start;
        System.out.println("2M accesses: " + (accessTime / 1_000_000) + " ms");
        
        // Insertion in middle is slow
        System.out.println("\nInsertion in middle (O(n) - must shift elements):");
        list.add(0, "FirstItem");  // Adds at beginning, shifts all others
        System.out.println("Added 'FirstItem' at index 0");
        System.out.println("All elements after index 0 shifted right");
        
        // Iteration
        System.out.println("\nIteration (using enhanced for):");
        int count = 0;
        for (String item : list) {
            count++;
            if (count > 3) break;
        }
        System.out.println("Iterated first 3 items");
    }
    
    // ========== PART 2: HASHMAP INTERNALS ==========
    
    /**
     * HashMap structure:
     * - Hash table with chaining (or red-black trees for long chains)
     * - Capacity: number of buckets
     * - Load factor: size / capacity (default 0.75)
     * 
     * Hashing process:
     * 1. key.hashCode() → hash value (int)
     * 2. hash % capacity → bucket index [0, capacity-1]
     * 3. In bucket: search chain (or tree) for matching key
     * 
     * Load factor impact:
     * - LF = 0.5: Low collisions, more memory wasted
     * - LF = 0.75: Good balance (Java default)
     * - LF = 1.0: High collisions, slower access
     * 
     * Resizing:
     * - When size >= capacity × load_factor
     * - Create new table with 2× capacity
     * - Rehash all entries
     */
    static void hashMapInternals() {
        System.out.println("\n=== HASHMAP INTERNALS ===");
        
        HashMap<String, Integer> map = new HashMap<>();
        
        // Initial capacity is 16, load factor is 0.75
        // Resize at 12 elements
        System.out.println("Adding elements (resize at 12):");
        for (int i = 1; i <= 20; i++) {
            map.put("key" + i, i * 10);
            if (i == 12) {
                System.out.println("  └─ Reached 12 elements, resize to capacity 32");
            }
        }
        
        // Lookup is fast on average
        System.out.println("\nLookup performance (O(1) average):");
        long start = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            Integer value = map.get("key10");
        }
        long time = System.nanoTime() - start;
        System.out.println("1M lookups: " + (time / 1_000_000) + " ms");
        
        // But worst case exists (all keys hash same)
        System.out.println("\nWorst case: O(n) if many hash collisions");
        System.out.println("Java 8+: Converts long chains to red-black trees");
        System.out.println("  When chain length > 8, use tree for O(log n)");
        
        // Null key/value handling
        System.out.println("\nNull handling:");
        map.put(null, 0);  // Allowed: single null key
        map.put("nullValue", null);  // Allowed: values can be null
        System.out.println("null key: " + map.get(null));
        System.out.println("null value: " + map.get("nullValue"));
        
        // Iteration order is unpredictable
        System.out.println("\nIteration order is undefined (hash-based):");
        System.out.println("Use LinkedHashMap to preserve insertion order");
    }
    
    // ========== PART 3: TREEMAP INTERNALS ==========
    
    /**
     * TreeMap structure:
     * - Red-Black tree (self-balancing binary search tree)
     * - All operations: O(log n) guaranteed
     * - Maintains sorted order
     * 
     * Red-Black tree properties:
     * - Every node is red or black
     * - Root is black
     * - Leaves (null) are black
     * - Red nodes have black children
     * - Every path from root to leaf has same black count
     * 
     * These properties ensure height ≤ 2 × log(n)
     * → O(log n) guaranteed for all operations
     * 
     * Trade-offs:
     * Pros:
     * - O(log n) guaranteed (vs HashMap's O(1) average, O(n) worst)
     * - Sorted iteration
     * - Range queries (subMap, headMap, tailMap)
     * 
     * Cons:
     * - Slower than HashMap for random access
     * - More memory overhead for tree structure
     * - Need Comparable or Comparator
     */
    static void treeMapInternals() {
        System.out.println("\n=== TREEMAP INTERNALS ===");
        
        TreeMap<String, Integer> map = new TreeMap<>();
        
        // Adding elements (automatically maintains sorted order)
        System.out.println("Adding elements in random order:");
        map.put("zebra", 3);
        map.put("apple", 1);
        map.put("mango", 2);
        map.put("banana", 4);
        System.out.println("Order: " + map.keySet());
        System.out.println("Automatically sorted!");
        
        // All operations are O(log n)
        System.out.println("\nTime complexity:");
        System.out.println("  get: O(log n)");
        System.out.println("  put: O(log n)");
        System.out.println("  remove: O(log n)");
        System.out.println("  Contains: O(log n)");
        
        // Sorted traversal
        System.out.println("\nSorted traversal:");
        for (String key : map.keySet()) {
            System.out.println("  " + key + " → " + map.get(key));
        }
        
        // Range queries (can't do with HashMap)
        System.out.println("\nRange queries:");
        System.out.println("  subMap('a', 'n'): " + map.subMap("a", "n").keySet());
        System.out.println("  headMap('m'): " + map.headMap("m").keySet());
        System.out.println("  tailMap('m'): " + map.tailMap("m").keySet());
    }
    
    // ========== PART 4: LINKEDLIST VS ARRAYLIST ==========
    
    /**
     * LinkedList: Doubly-linked list
     * - add(value): O(1) amortized (append to end)
     * - add(0, value): O(1) - just update pointers
     * - get(i): O(n) - must traverse from start/end
     * - remove(i): O(n) - must find position first
     * 
     * When to use LinkedList:
     * - Frequent insertions/deletions at head/tail
     * - When you use add/remove frequently (not random access)
     * - Stack/Queue implementations
     * 
     * When NOT to use LinkedList:
     * - Random access needed (get(i))
     * - Memory space matters (pointers overhead)
     * - Cache locality matters (ArrayList better)
     * - Iteration (ArrayList faster due to cache)
     */
    static void linkedListVsArrayList() {
        System.out.println("\n=== LINKEDLIST VS ARRAYLIST ===");
        
        System.out.println("ArrayList:");
        System.out.println("  get(i):    O(1)  ← Direct array access");
        System.out.println("  add():     O(1)  ← Append to end");
        System.out.println("  add(0):    O(n)  ← Must shift all elements");
        System.out.println("  remove():  O(n)  ← Must shift remaining");
        System.out.println("  Best for: Random access, occasional modification");
        
        System.out.println("\nLinkedList:");
        System.out.println("  get(i):    O(n)  ← Must traverse from start");
        System.out.println("  add():     O(1)  ← Append to end (quick)");
        System.out.println("  add(0):    O(1)  ← Prepend to start (quick)");
        System.out.println("  remove():  O(1)  ← Remove front/back (quick)");
        System.out.println("  Best for: Head/tail operations, queues, stacks");
        
        // Performance test
        System.out.println("\nPerformance comparison (10,000 operations):");
        
        // Head insertion: LinkedList wins
        long start = System.nanoTime();
        LinkedList<Integer> ll = new LinkedList<>();
        for (int i = 0; i < 10000; i++) {
            ll.add(0, i);  // Add to head
        }
        long llTime = System.nanoTime() - start;
        
        start = System.nanoTime();
        ArrayList<Integer> al = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            al.add(0, i);  // Add to head
        }
        long alTime = System.nanoTime() - start;
        
        System.out.println("  Head insertion: LinkedList " + (llTime / 1_000) + " μs vs ArrayList " + (alTime / 1_000) + " μs");
        System.out.println("  LinkedList faster: " + (alTime / llTime) + "x");
    }
    
    // ========== PART 5: THREAD-SAFE COLLECTIONS ==========
    
    /**
     * Thread safety options:
     * 
     * 1. Synchronized collections (old style):
     *    Collections.synchronizedList(new ArrayList<>())
     *    - Synchronizes all methods
     *    - Poor concurrency (locks entire collection)
     *    - Old approach, not recommended
     * 
     * 2. ConcurrentHashMap (better for maps):
     *    - Segment-level locking (not full lock)
     *    - Multiple threads can access different segments
     *    - Better concurrency than synchronized
     *    - Default in Java 8+: uses buckets
     * 
     * 3. CopyOnWriteArrayList (for reads >> writes):
     *    - Creates copy on write operations
     *    - Reads are fast and non-blocking
     *    - Writes expensive but safe
     *    - Use when reads far exceed writes
     * 
     * 4. Immutable collections:
     *    Collections.unmodifiableList(list)
     *    - Throws exception on modification
     *    - Thread-safe by definition
     *    - Can't be modified
     */
    static void threadSafeCollections() {
        System.out.println("\n=== THREAD-SAFE COLLECTIONS ===");
        
        System.out.println("Options:");
        
        System.out.println("\n1. ConcurrentHashMap (best for concurrent access):");
        Map<String, Integer> concurrent = new java.util.concurrent.ConcurrentHashMap<>();
        concurrent.put("a", 1);
        System.out.println("  Multiple threads can access different segments");
        System.out.println("  Better than full synchronization");
        
        System.out.println("\n2. Collections.synchronizedList (full locking):");
        List<String> sync = Collections.synchronizedList(new ArrayList<>());
        System.out.println("  Locks entire collection for each operation");
        System.out.println("  Poor concurrency, rarely use");
        
        System.out.println("\n3. CopyOnWriteArrayList (read-heavy):");
        List<String> copyOnWrite = new java.util.concurrent.CopyOnWriteArrayList<>();
        System.out.println("  Fast reads, slow writes (copies data)");
        System.out.println("  Use when reads >> writes (e.g., event listeners)");
        
        System.out.println("\n4. Immutable collections:");
        List<String> immutable = Collections.unmodifiableList(Arrays.asList("a", "b"));
        System.out.println("  Thread-safe by definition");
        System.out.println("  Can't be modified (throws exception on change)");
    }
    
    // ========== PART 6: CHOOSING THE RIGHT COLLECTION ==========
    
    static void choosingRightCollection() {
        System.out.println("\n=== CHOOSING THE RIGHT COLLECTION ===");
        
        System.out.println("List (ordered, allows duplicates):");
        System.out.println("  ArrayList:   Random access needed, infrequent modifications");
        System.out.println("  LinkedList:  Frequent head/tail operations");
        
        System.out.println("\nSet (unordered, no duplicates):");
        System.out.println("  HashSet:     Fast lookup, don't care about order");
        System.out.println("  TreeSet:     Sorted order, range queries needed");
        System.out.println("  LinkedHashSet: Maintain insertion order");
        
        System.out.println("\nMap (key-value pairs):");
        System.out.println("  HashMap:     Fast lookup, don't care about order");
        System.out.println("  TreeMap:     Sorted by key, range queries needed");
        System.out.println("  Hashtable:   Legacy (synchronized), don't use");
        System.out.println("  ConcurrentHashMap: Multiple threads accessing");
        System.out.println("  WeakHashMap: Keys can be garbage collected");
        System.out.println("  EnumMap:     Keys are enum values");
        
        System.out.println("\nQueue/Deque:");
        System.out.println("  LinkedList:  General purpose queue");
        System.out.println("  ArrayDeque:  Double-ended queue, faster than LinkedList");
        System.out.println("  PriorityQueue: Elements ordered by priority");
    }
    
    // ========== PART 7: COMPLEXITY REFERENCE TABLE ==========
    
    static void complexityTable() {
        System.out.println("\n=== COLLECTIONS COMPLEXITY ===");
        
        System.out.println("\nOperation | ArrayList | LinkedList | HashMap | TreeMap");
        System.out.println("-----------|-----------|------------|---------|--------");
        System.out.println("get        | O(1)      | O(n)       | O(1)*   | O(log n)");
        System.out.println("add        | O(1) amz  | O(1)       | O(1)*   | O(log n)");
        System.out.println("add(i)     | O(n)      | O(n)       | -       | -");
        System.out.println("remove     | O(n)      | O(1)       | O(1)*   | O(log n)");
        System.out.println("contains   | O(n)      | O(n)       | O(1)*   | O(log n)");
        System.out.println("Space      | O(n)      | O(n)+ptr   | O(n)    | O(n)");
        System.out.println("\n* HashMap average case; worst: O(n)");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        arrayListInternals();
        hashMapInternals();
        treeMapInternals();
        linkedListVsArrayList();
        threadSafeCollections();
        choosingRightCollection();
        complexityTable();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ ArrayList: Fast random access, slow insertion");
        System.out.println("✓ LinkedList: Fast head/tail ops, slow random access");
        System.out.println("✓ HashMap: O(1) average, O(n) worst, unsorted");
        System.out.println("✓ TreeMap: O(log n) guaranteed, sorted, range queries");
        System.out.println("✓ Know the complexity of your operations");
        System.out.println("✓ Choose collection based on use case");
        System.out.println("=".repeat(60));
    }
}
