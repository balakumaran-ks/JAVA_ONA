/**
 * HASH TABLES DEMONSTRATION
 * 
 * This module explores:
 * - Hash functions and distribution
 * - Collision resolution strategies
 * - Load factor and resizing
 * - HashMap internal structure
 * - Performance characteristics
 * 
 * KEY INSIGHT: Hashing enables O(1) average-case lookup by
 * distributing keys across array indices. Understanding collisions
 * helps predict performance degradation.
 */

public class HashTablesDemo {
    
    // ========== PART 1: BASIC HASH FUNCTION ==========
    
    /**
     * Hash function: Maps arbitrary objects to array indices
     * 
     * Goals:
     * 1. Deterministic: Same key always maps to same index
     * 2. Uniform: Keys distributed evenly across array
     * 3. Fast: O(1) computation
     * 
     * Properties:
     * - If hashCode(a) != hashCode(b), objects are guaranteed different
     * - If hashCode(a) == hashCode(b), objects might be equal (collision)
     * - hashCode() result is an int, must map to array index [0, n-1]
     */
    static class SimpleHashTable<K, V> {
        private static final int INITIAL_CAPACITY = 16;
        private Entry<K, V>[] table;
        private int size;
        
        @SuppressWarnings("unchecked")
        public SimpleHashTable() {
            this.table = new Entry[INITIAL_CAPACITY];
            this.size = 0;
        }
        
        /**
         * Hash function: Convert key's hashCode() to valid index
         * 
         * Simple approach: Math.abs(key.hashCode()) % capacity
         * Problem: Negative hashCodes, potential collisions with same high bits
         * 
         * Better: (key.hashCode() & 0x7FFFFFFF) % capacity
         * Ensures positive value by masking sign bit
         */
        private int hash(K key) {
            if (key == null) return 0;
            return (key.hashCode() & 0x7FFFFFFF) % table.length;
        }
        
        /**
         * Put key-value pair with linear probing collision resolution
         * 
         * Algorithm:
         * 1. Compute hash index
         * 2. If slot empty, insert
         * 3. If occupied by same key, update value
         * 4. If occupied by different key (collision), probe next slot
         */
        public void put(K key, V value) {
            int index = hash(key);
            int originalIndex = index;
            
            // Linear probing: keep trying next slots until finding empty or matching key
            while (true) {
                if (table[index] == null) {
                    // Empty slot - insert here
                    table[index] = new Entry<>(key, value);
                    size++;
                    return;
                } else if (table[index].key.equals(key)) {
                    // Same key - update value
                    table[index].value = value;
                    return;
                } else {
                    // Collision - try next slot
                    index = (index + 1) % table.length;
                    if (index == originalIndex) {
                        // Wrapped around, table is full
                        throw new RuntimeException("Hash table full");
                    }
                }
            }
        }
        
        /**
         * Get value by key with linear probing
         * 
         * Time: O(1) average case, O(n) worst case (full table with collisions)
         */
        public V get(K key) {
            int index = hash(key);
            int originalIndex = index;
            
            while (true) {
                if (table[index] == null) {
                    // Hit empty slot - key not found
                    return null;
                } else if (table[index].key.equals(key)) {
                    // Found matching key
                    return table[index].value;
                } else {
                    // Different key, probe next slot
                    index = (index + 1) % table.length;
                    if (index == originalIndex) {
                        // Wrapped around, key not in table
                        return null;
                    }
                }
            }
        }
        
        public int size() {
            return size;
        }
        
        static class Entry<K, V> {
            K key;
            V value;
            
            Entry(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }
    }
    
    static void basicHashTableDemo() {
        System.out.println("=== BASIC HASH TABLE (Linear Probing) ===");
        
        SimpleHashTable<String, Integer> table = new SimpleHashTable<>();
        
        table.put("apple", 5);
        table.put("banana", 3);
        table.put("cherry", 7);
        
        System.out.println("Get 'apple': " + table.get("apple"));
        System.out.println("Get 'banana': " + table.get("banana"));
        System.out.println("Get 'date': " + table.get("date"));  // null
        System.out.println("Size: " + table.size());
    }
    
    // ========== PART 2: COLLISION RESOLUTION STRATEGIES ==========
    
    /**
     * Different approaches to handle collisions
     */
    static void collisionResolutionDemo() {
        System.out.println("\n=== COLLISION RESOLUTION STRATEGIES ===");
        
        System.out.println("\n1. CHAINING (Most Common in Java)");
        System.out.println("   - Each table entry is a linked list");
        System.out.println("   - Collisions: Add to linked list at that index");
        System.out.println("   - Lookup: Hash to index, search linked list");
        System.out.println("   - Pros: No clustering, easy deletion");
        System.out.println("   - Cons: Extra memory for pointers");
        System.out.println("   - Time: O(1) avg, O(n) worst (all keys hash same)");
        System.out.println("   - Used in: Java HashMap");
        
        System.out.println("\n2. LINEAR PROBING");
        System.out.println("   - If slot taken, try next slot: i, i+1, i+2, ...");
        System.out.println("   - Pros: All data in one array, cache friendly");
        System.out.println("   - Cons: Primary clustering, deletion complex");
        System.out.println("   - Time: O(1) avg, O(n) worst (high load factor)");
        System.out.println("   - Problem: If hash('cat')=2 and 'cat' can't fit,");
        System.out.println("             it causes chain of occupied slots");
        
        System.out.println("\n3. QUADRATIC PROBING");
        System.out.println("   - If slot taken, try: i, i+1, i+4, i+9, i+16, ...");
        System.out.println("   - Reduces primary clustering vs linear probing");
        System.out.println("   - Still has secondary clustering");
        
        System.out.println("\n4. DOUBLE HASHING");
        System.out.println("   - Use second hash function: (i + k*hash2(key)) % capacity");
        System.out.println("   - Reduces clustering effectively");
        System.out.println("   - More complex computation");
    }
    
    // ========== PART 3: LOAD FACTOR & RESIZING ==========
    
    /**
     * Load Factor = size / capacity
     * 
     * Defines how "full" the hash table is.
     * 
     * Examples:
     * - LF = 0.5: Half the slots are occupied
     * - LF = 0.75: Three-quarters full
     * - LF = 1.0: Completely full (only in perfect hash, or chaining)
     * 
     * Problem: As load factor increases, collision probability increases
     * Expected chain length = load factor
     * So average O(1) lookup becomes O(1 + LF)
     * 
     * Solution: Resize (double capacity) when LF reaches threshold (often 0.75)
     */
    static void loadFactorDemo() {
        System.out.println("\n=== LOAD FACTOR & RESIZING ===");
        
        System.out.println("Load Factor = size / capacity");
        System.out.println();
        
        System.out.println("Impact on performance:");
        System.out.println("  Load Factor | Avg chain length | Expected lookup time");
        System.out.println("  ------------|------------------|----------------------");
        System.out.println("    0.1       |      0.1         | O(1)");
        System.out.println("    0.5       |      0.5         | O(1.5)");
        System.out.println("    0.75      |      0.75        | O(1.75)  <- Java HashMap threshold");
        System.out.println("    1.0       |      1.0         | O(2)");
        System.out.println("    2.0       |      2.0         | O(3)");
        System.out.println();
        
        System.out.println("Resizing strategy:");
        System.out.println("  - When LF >= 0.75, create new table with 2x capacity");
        System.out.println("  - Rehash all entries into new table");
        System.out.println("  - Time: O(n) for entire resize");
        System.out.println("  - Cost spread across many operations");
        System.out.println();
        
        System.out.println("Why double capacity?");
        System.out.println("  - Doubling: 1, 2, 4, 8, 16, 32, 64, 128, ...");
        System.out.println("  - k resizes for n elements: n/2 + n/4 + n/8 + ... = n");
        System.out.println("  - Total resize cost amortized to O(1) per insert");
    }
    
    // ========== PART 4: HASHMAP WITH CHAINING ==========
    
    /**
     * More realistic HashMap implementation with chaining
     */
    static class ChainedHashMap<K, V> {
        private static final int INITIAL_CAPACITY = 16;
        private static final float LOAD_FACTOR = 0.75f;
        
        private LinkedListBucket<K, V>[] table;
        private int size;
        
        @SuppressWarnings("unchecked")
        public ChainedHashMap() {
            this.table = new LinkedListBucket[INITIAL_CAPACITY];
            this.size = 0;
        }
        
        private int hash(K key) {
            if (key == null) return 0;
            return (key.hashCode() & 0x7FFFFFFF) % table.length;
        }
        
        /**
         * Put with automatic resizing
         * Time: O(1) amortized
         */
        public void put(K key, V value) {
            if (size >= LOAD_FACTOR * table.length) {
                resize();
            }
            
            int index = hash(key);
            if (table[index] == null) {
                table[index] = new LinkedListBucket<>();
            }
            
            boolean added = table[index].put(key, value);
            if (added) {
                size++;
            }
        }
        
        public V get(K key) {
            int index = hash(key);
            if (table[index] == null) {
                return null;
            }
            return table[index].get(key);
        }
        
        @SuppressWarnings("unchecked")
        private void resize() {
            LinkedListBucket<K, V>[] oldTable = table;
            this.table = new LinkedListBucket[oldTable.length * 2];
            this.size = 0;
            
            System.out.println("  🔄 Resizing: " + oldTable.length + " → " + table.length);
            
            // Rehash all entries
            for (LinkedListBucket<K, V> bucket : oldTable) {
                if (bucket != null) {
                    for (Entry<K, V> entry : bucket.entries) {
                        put(entry.key, entry.value);
                    }
                }
            }
        }
        
        public int size() {
            return size;
        }
        
        static class LinkedListBucket<K, V> {
            java.util.List<Entry<K, V>> entries = new java.util.ArrayList<>();
            
            boolean put(K key, V value) {
                for (Entry<K, V> entry : entries) {
                    if (entry.key.equals(key)) {
                        entry.value = value;
                        return false;  // Not added, just updated
                    }
                }
                entries.add(new Entry<>(key, value));
                return true;  // Added
            }
            
            V get(K key) {
                for (Entry<K, V> entry : entries) {
                    if (entry.key.equals(key)) {
                        return entry.value;
                    }
                }
                return null;
            }
        }
        
        static class Entry<K, V> {
            K key;
            V value;
            
            Entry(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }
    }
    
    static void chainedHashMapDemo() {
        System.out.println("\n=== CHAINED HASHMAP WITH AUTO-RESIZING ===");
        
        ChainedHashMap<String, Integer> map = new ChainedHashMap<>();
        
        System.out.println("Adding 20 elements (capacity starts at 16, resize at 12):");
        for (int i = 1; i <= 20; i++) {
            map.put("key" + i, i * 10);
            System.out.println("  Added key" + i);
        }
        
        System.out.println("\nSize: " + map.size());
        System.out.println("Get key5: " + map.get("key5"));
        System.out.println("Get key15: " + map.get("key15"));
        System.out.println("Get missing: " + map.get("key999"));
    }
    
    // ========== PART 5: HASH FUNCTION QUALITY ==========
    
    /**
     * Good hash functions:
     * 1. Fast computation
     * 2. Deterministic (same input = same output)
     * 3. Uniform distribution (no clustering)
     * 4. Sensitive to input (small changes cause different hash)
     */
    static void hashFunctionDemo() {
        System.out.println("\n=== HASH FUNCTION QUALITY ===");
        
        System.out.println("\nPoor hash function: size % 10");
        System.out.println("  'cat' = 1 (assume hashCode=121)");
        System.out.println("  'bat' = 1 (assume hashCode=121) - COLLISION!");
        System.out.println("  Problem: Low bits of hashCode used, similar strings cluster");
        System.out.println();
        
        System.out.println("Good hash function: Objects.hash()");
        String s1 = "cat";
        String s2 = "cat";
        String s3 = "dog";
        System.out.println("  'cat' hashCode: " + s1.hashCode());
        System.out.println("  'cat' hashCode: " + s2.hashCode() + " (same, deterministic)");
        System.out.println("  'dog' hashCode: " + s3.hashCode() + " (different)");
        System.out.println();
        
        System.out.println("Collision example:");
        String a = new String("FB");  // hashCode = -2058
        String b = new String("Ea");  // hashCode = -2058
        System.out.println("  'FB' hashCode: " + a.hashCode());
        System.out.println("  'Ea' hashCode: " + b.hashCode());
        System.out.println("  These are different strings with same hashCode!");
        System.out.println("  Why: hashCode = 31 * a[0] + a[1]");
        System.out.println("       31 * 70 + 66 = 2236");
        System.out.println("       31 * 69 + 97 = 2236 (collision!)");
    }
    
    // ========== PART 6: COMPLEXITY ANALYSIS ==========
    
    static void complexityAnalysis() {
        System.out.println("\n=== HASHMAP COMPLEXITY ANALYSIS ===");
        
        System.out.println("With chaining and good hash function:");
        System.out.println("  get(key):     O(1) average, O(n) worst");
        System.out.println("  put(key):     O(1) average, O(n) worst");
        System.out.println("  remove(key):  O(1) average, O(n) worst");
        System.out.println("  space:        O(n)");
        System.out.println();
        
        System.out.println("Worst case (when all keys hash to same index):");
        System.out.println("  All operations degrade to O(n)");
        System.out.println("  Very rare in practice with Java's String.hashCode()");
        System.out.println();
        
        System.out.println("vs other data structures:");
        System.out.println("  TreeMap: O(log n) guaranteed, O(n) space");
        System.out.println("  ArrayList: O(1) access, O(n) insertion");
        System.out.println("  LinkedList: O(n) access, O(1) insertion at head");
        System.out.println();
        
        System.out.println("When load factor high, expected lookup time:");
        System.out.println("  E[lookup] = O(1 + load_factor)");
        System.out.println("  If LF=0.75: ~1.75x average cost per probe");
    }
    
    // ========== PART 7: REAL JAVA HASHMAP FACTS ==========
    
    static void javaHashMapFacts() {
        System.out.println("\n=== JAVA HASHMAP INTERNALS ===");
        
        System.out.println("Capacity: Always power of 2 (16, 32, 64, 128, ...)");
        System.out.println("  Why? (n-1) & hashCode() is efficient mask operation");
        System.out.println();
        
        System.out.println("Load Factor: Default 0.75");
        System.out.println("  Resize when size >= 0.75 * capacity");
        System.out.println();
        
        System.out.println("Null keys: Allowed (single null key, hashCode=0)");
        System.out.println();
        
        System.out.println("Collision resolution: Chaining with red-black tree");
        System.out.println("  - Chains: Linked list");
        System.out.println("  - When chain length > 8: Convert to red-black tree");
        System.out.println("  - Reason: O(log n) lookup instead of O(n) if many collisions");
        System.out.println();
        
        System.out.println("Thread safety: HashMap not synchronized");
        System.out.println("  Use ConcurrentHashMap for multi-threaded code");
        System.out.println();
        
        System.out.println("Iteration order: Unpredictable (insertion order not guaranteed)");
        System.out.println("  Use LinkedHashMap to maintain insertion order");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        basicHashTableDemo();
        collisionResolutionDemo();
        loadFactorDemo();
        chainedHashMapDemo();
        hashFunctionDemo();
        complexityAnalysis();
        javaHashMapFacts();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ Hash tables: O(1) average, O(n) worst case");
        System.out.println("✓ Collisions handled by chaining or probing");
        System.out.println("✓ Load factor determines collision probability");
        System.out.println("✓ Resize (double capacity) when LF >= 0.75");
        System.out.println("✓ Good hash functions distribute keys uniformly");
        System.out.println("✓ Java HashMap uses chaining → red-black tree");
        System.out.println("✓ null keys allowed (single), null values allowed");
        System.out.println("=".repeat(60));
    }
}
