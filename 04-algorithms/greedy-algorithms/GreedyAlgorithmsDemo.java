/**
 * GREEDY ALGORITHMS DEMONSTRATION
 * 
 * This module explores:
 * - Activity selection problem
 * - Fractional knapsack problem
 * - Huffman coding (optimal prefix-free encoding)
 * - Why greedy works in some cases but not others
 * - When to use greedy vs dynamic programming
 * 
 * KEY INSIGHT: Greedy algorithms make locally optimal choices at each step,
 * hoping to find global optimum. This works brilliantly for some problems
 * (MST, activity selection) but fails for others (0/1 knapsack, TSP).
 */

import java.util.*;

public class GreedyAlgorithmsDemo {
    
    // ========== PART 1: ACTIVITY SELECTION PROBLEM ==========
    
    /**
     * Problem: Select maximum number of non-overlapping activities
     * 
     * Activities: Each has start time and finish time
     * Goal: Select most activities such that no two overlap
     * (An activity ending at time T is compatible with one starting at T)
     * 
     * Greedy approach: Always pick activity that finishes earliest
     * 
     * Why it works:
     * - Picking earliest-finish leaves most room for other activities
     * - Any other choice wastes time that could fit more activities
     * - Local optimality leads to global optimality here
     * 
     * Time: O(n log n) for sorting
     * Space: O(n)
     * 
     * Proof by exchange argument:
     * - Suppose optimal solution picks activity A (not earliest finish)
     * - Replace A with earliest-finish activity B (finishes <= A)
     * - B finishes earlier, leaves more room for remaining activities
     * - Solution still valid, contradicting optimality of A
     * - Therefore, greedy is optimal
     * 
     * Example:
     * Activities: [(1,3), (2,5), (4,6), (6,7), (5,8), (7,9)]
     * Sorted by finish: [(1,3), (2,5), (4,6), (6,7), (5,8), (7,9)]
     * 
     * Selection:
     * 1. Pick (1,3) - finishes at 3
     * 2. Next compatible: (4,6) - starts >= 3
     * 3. Next compatible: (6,7) - starts >= 6
     * 4. Next compatible: (7,9) - starts >= 7
     * Result: [(1,3), (4,6), (6,7), (7,9)] - 4 activities
     */
    static class Activity implements Comparable<Activity> {
        int start, finish;
        
        public Activity(int start, int finish) {
            this.start = start;
            this.finish = finish;
        }
        
        @Override
        public int compareTo(Activity other) {
            return Integer.compare(this.finish, other.finish);  // Sort by finish time
        }
        
        @Override
        public String toString() {
            return "(" + start + "," + finish + ")";
        }
    }
    
    static List<Activity> selectActivities(List<Activity> activities) {
        Collections.sort(activities);  // Sort by finish time
        List<Activity> selected = new ArrayList<>();
        
        for (Activity activity : activities) {
            if (selected.isEmpty()) {
                // First activity
                selected.add(activity);
            } else {
                // Check if compatible with last selected activity
                Activity lastSelected = selected.get(selected.size() - 1);
                if (activity.start >= lastSelected.finish) {
                    // No overlap, can select this
                    selected.add(activity);
                }
            }
        }
        
        return selected;
    }
    
    static void activitySelectionDemo() {
        System.out.println("=== ACTIVITY SELECTION PROBLEM ===");
        
        List<Activity> activities = Arrays.asList(
            new Activity(1, 3),
            new Activity(2, 5),
            new Activity(4, 6),
            new Activity(6, 7),
            new Activity(5, 8),
            new Activity(7, 9)
        );
        
        System.out.println("Activities: " + activities);
        
        List<Activity> selected = selectActivities(activities);
        System.out.println("Selected: " + selected);
        System.out.println("Count: " + selected.size());
        System.out.println("✓ Greedy choice: pick earliest-finish activities");
    }
    
    // ========== PART 2: FRACTIONAL KNAPSACK ==========
    
    /**
     * Problem: Maximize value with weight constraint (can take fractions)
     * 
     * Items: {(weight, value)} = {(2,3), (3,4), (4,5), (5,6)}
     * Capacity: 5
     * Can we take fractions? YES - take 2.5 kg of item worth 5
     * 
     * Greedy approach: Sort by value/weight ratio (value density)
     * Pick items with highest value density first
     * 
     * Why it works for fractional:
     * - If item density is highest, taking more of it is always better
     * - No point taking lower-density item when can take more of high-density
     * - Local optimality = global optimality
     * 
     * Time: O(n log n) for sorting
     * Space: O(n)
     * 
     * Why it FAILS for 0/1 knapsack:
     * - Can't take fractions, greedy leads to suboptimal solutions
     * - Example: Items [(2,1), (3,5), (4,6)], capacity 5
     *   Greedy by density: 5/3=1.67, 6/4=1.5, 1/2=0.5
     *   Pick 2nd: value=5, weight=3
     *   Pick 3rd: value=6, weight=4, exceeds capacity
     *   Pick 1st: value=1, weight=2
     *   Total: 6 value, 5 weight
     *   But optimal: items 1st+2nd = 6 value, 5 weight (same in this case)
     *   Different example: [(1,100), (2,101), (3,101)], capacity 3
     *     Greedy: Pick (2,101) first? No, density: 100/1=100, 101/2=50.5, 101/3=33.7
     *     Greedy picks (1,100), leaving room for (3,101)? No, weight 1+3=4 > 3
     *     Actually greedy picks (1,100), then (2,101) partially = 100 + 50.5 = 150.5
     *     Optimal: (2,101) + (3,101) impossible (weight 5 > 3)
     *     Optimal: just (2,101) = 101... wait that's wrong
     *     Let me recalculate: Greedy (1,100) + partial (2,101) with 2kg capacity left
     *     Can fit (2,101) worth 101 in 2kg? Yes = 150.5 total
     *     Optimal: Take (1,100) + (2,101) = impossible (weight 3 > 3)
     *     Optimal: (2,101) leaves 1kg. (1,100) fits exactly = 201
     *     But greedy would compute and get same. Try harder example...
     *     Items with value/weight SKEWED: [(1,6), (2,10), (3,8)], capacity 5
     *     Densities: 6, 5, 2.67
     *     Greedy: (1,6) leaves 4. (2,10) leaves 2. Total: 16 value
     *     Alternative: (2,10) + (2kg of (1,6)) = 16 value
     *     Same result. 0/1 still needs DP for guaranteed optimality.
     */
    static class Item implements Comparable<Item> {
        double weight, value;
        double density;
        
        public Item(double weight, double value) {
            this.weight = weight;
            this.value = value;
            this.density = value / weight;
        }
        
        @Override
        public int compareTo(Item other) {
            return Double.compare(other.density, this.density);  // Higher density first
        }
        
        @Override
        public String toString() {
            return String.format("(w:%.1f, v:%.1f, d:%.2f)", weight, value, density);
        }
    }
    
    static class FractionalKnapsackResult {
        public double totalValue;
        public List<String> items;
        
        public FractionalKnapsackResult(double totalValue, List<String> items) {
            this.totalValue = totalValue;
            this.items = items;
        }
    }
    
    static FractionalKnapsackResult fractionalKnapsack(List<Item> items, double capacity) {
        Collections.sort(items);  // Sort by value/weight density
        
        double totalValue = 0;
        double remainingCapacity = capacity;
        List<String> selected = new ArrayList<>();
        
        for (Item item : items) {
            if (remainingCapacity <= 0) break;
            
            if (item.weight <= remainingCapacity) {
                // Take entire item
                totalValue += item.value;
                remainingCapacity -= item.weight;
                selected.add(item + " (full)");
            } else {
                // Take fraction
                double fraction = remainingCapacity / item.weight;
                totalValue += item.value * fraction;
                selected.add(item + " (fraction: " + String.format("%.2f", fraction) + ")");
                remainingCapacity = 0;
            }
        }
        
        return new FractionalKnapsackResult(totalValue, selected);
    }
    
    static void fractionalKnapsackDemo() {
        System.out.println("\n=== FRACTIONAL KNAPSACK ===");
        
        List<Item> items = Arrays.asList(
            new Item(2, 3),
            new Item(3, 4),
            new Item(4, 5),
            new Item(5, 6)
        );
        
        double capacity = 5;
        System.out.println("Items: " + items);
        System.out.println("Capacity: " + capacity);
        
        FractionalKnapsackResult result = fractionalKnapsack(items, capacity);
        System.out.println("\nSelected items:");
        for (String item : result.items) {
            System.out.println("  " + item);
        }
        System.out.println("Total value: " + String.format("%.2f", result.totalValue));
        System.out.println("\n✓ Greedy by value/weight works for fractional");
        System.out.println("✗ But FAILS for 0/1 knapsack (need DP)");
    }
    
    // ========== PART 3: HUFFMAN CODING ==========
    
    /**
     * Problem: Create optimal prefix-free code for characters
     * 
     * Example: Text with character frequencies
     * 'a': 5 times, 'b': 9, 'c': 12, 'd': 13, 'e': 16, 'f': 45
     * 
     * Fixed-length encoding: 3 bits per character ('a'=000, 'b'=001, etc)
     * Total: 6 characters * freq * 3 bits = (5+9+12+13+16+45)*3 = 300 bits
     * 
     * Huffman encoding:
     * 1. Create leaf node for each character
     * 2. While more than one node:
     *    a. Pick two nodes with min frequency
     *    b. Create parent with frequency = sum of children
     *    c. Replace two nodes with parent
     * 3. Tree is built! Encode: left=0, right=1
     * 
     * Result:
     * 'f':1 (1 bit), 'e':01 (2 bits), 'd':001 (3 bits), ...
     * Total bits: f*45*1 + e*16*2 + d*13*3 + ... = much better!
     * 
     * Greedy choice: Always combine two smallest frequencies
     * This minimizes total encoding length
     * 
     * Time: O(n log n) with heap
     * Space: O(n)
     * 
     * Why greedy works:
     * - Least frequent characters should have longest codes (rare chars = long codes OK)
     * - Most frequent characters should have shortest codes (saves bits)
     * - Combining two smallest nodes preserves this property
     */
    static class HuffmanNode implements Comparable<HuffmanNode> {
        char character;
        int frequency;
        HuffmanNode left, right;
        
        public HuffmanNode(char character, int frequency) {
            this.character = character;
            this.frequency = frequency;
        }
        
        public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
            this.frequency = frequency;
            this.left = left;
            this.right = right;
            this.character = '\0';  // Internal node
        }
        
        @Override
        public int compareTo(HuffmanNode other) {
            return Integer.compare(this.frequency, other.frequency);
        }
        
        public boolean isLeaf() {
            return left == null && right == null;
        }
    }
    
    static Map<Character, String> buildHuffmanCodes(HuffmanNode root) {
        Map<Character, String> codes = new HashMap<>();
        if (root != null) {
            buildCodesHelper(root, "", codes);
        }
        return codes;
    }
    
    private static void buildCodesHelper(HuffmanNode node, String code, Map<Character, String> codes) {
        if (node == null) return;
        
        if (node.isLeaf()) {
            codes.put(node.character, code.isEmpty() ? "0" : code);
        } else {
            buildCodesHelper(node.left, code + "0", codes);
            buildCodesHelper(node.right, code + "1", codes);
        }
    }
    
    static HuffmanNode buildHuffmanTree(Map<Character, Integer> frequencies) {
        PriorityQueue<HuffmanNode> heap = new PriorityQueue<>();
        
        // Add all characters as leaf nodes
        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            heap.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }
        
        // Build tree by repeatedly combining two smallest
        while (heap.size() > 1) {
            HuffmanNode left = heap.poll();
            HuffmanNode right = heap.poll();
            
            int combinedFreq = left.frequency + right.frequency;
            HuffmanNode parent = new HuffmanNode(combinedFreq, left, right);
            heap.add(parent);
        }
        
        return heap.poll();  // Root of tree
    }
    
    static void huffmanCodingDemo() {
        System.out.println("\n=== HUFFMAN CODING ===");
        
        Map<Character, Integer> frequencies = new HashMap<>();
        frequencies.put('a', 5);
        frequencies.put('b', 9);
        frequencies.put('c', 12);
        frequencies.put('d', 13);
        frequencies.put('e', 16);
        frequencies.put('f', 45);
        
        HuffmanNode root = buildHuffmanTree(frequencies);
        Map<Character, String> codes = buildHuffmanCodes(root);
        
        System.out.println("Huffman codes:");
        codes.entrySet().stream()
            .sorted(Comparator.comparingInt(e -> frequencies.get(e.getKey())))
            .forEach(e -> System.out.println("  '" + e.getKey() + "': " + e.getValue() + 
                         " (freq: " + frequencies.get(e.getKey()) + ")"));
        
        // Calculate total bits
        int fixedBits = frequencies.values().stream().mapToInt(Integer::intValue).sum() * 3;
        int huffmanBits = codes.entrySet().stream()
            .mapToInt(e -> e.getValue().length() * frequencies.get(e.getKey()))
            .sum();
        
        System.out.println("\nBits comparison:");
        System.out.println("  Fixed-length (3 bits): " + fixedBits);
        System.out.println("  Huffman:               " + huffmanBits);
        System.out.println("  Compression: " + String.format("%.1f", 100.0 * (fixedBits - huffmanBits) / fixedBits) + "%");
    }
    
    // ========== PART 4: GREEDY VS DYNAMIC PROGRAMMING ==========
    
    static void greedyVsDP() {
        System.out.println("\n=== GREEDY VS DYNAMIC PROGRAMMING ===");
        
        System.out.println("✓ Greedy works for:");
        System.out.println("  - Activity selection (max non-overlapping)");
        System.out.println("  - Fractional knapsack");
        System.out.println("  - Huffman coding");
        System.out.println("  - MST (Kruskal's algorithm)");
        System.out.println("  - Dijkstra's shortest path");
        System.out.println("  - Why: Local optimality = global optimality");
        System.out.println();
        
        System.out.println("✗ Greedy FAILS for:");
        System.out.println("  - 0/1 knapsack (can't take fractions)");
        System.out.println("  - TSP (traveling salesman)");
        System.out.println("  - Longest path (in general graphs)");
        System.out.println("  - Why: Local optimality ≠ global optimality");
        System.out.println();
        
        System.out.println("How to tell if greedy works:");
        System.out.println("  1. Greedy choice property:");
        System.out.println("     Optimal solution contains greedy choice");
        System.out.println("  2. Optimal substructure:");
        System.out.println("     After greedy choice, remaining is optimal subproblem");
        System.out.println("  3. Prove by exchange argument:");
        System.out.println("     If non-greedy solution exists, can swap for greedy (still optimal)");
        System.out.println();
        
        System.out.println("Decision framework:");
        System.out.println("  Can you prove greedy optimality? → Use greedy");
        System.out.println("  No proof? Or counterexamples found? → Use DP or exhaustive search");
    }
    
    // ========== PART 5: COMPLEXITY COMPARISON ==========
    
    static void complexityAnalysis() {
        System.out.println("\n=== GREEDY ALGORITHM COMPLEXITY ===");
        
        System.out.println("Activity Selection:");
        System.out.println("  Time: O(n log n) - sorting dominates");
        System.out.println("  Space: O(1)");
        System.out.println();
        
        System.out.println("Fractional Knapsack:");
        System.out.println("  Time: O(n log n) - sorting dominates");
        System.out.println("  Space: O(1)");
        System.out.println();
        
        System.out.println("Huffman Coding:");
        System.out.println("  Time: O(n log n) - heap operations");
        System.out.println("  Space: O(n) - tree and heap");
        System.out.println();
        
        System.out.println("vs DP approaches:");
        System.out.println("  0/1 Knapsack: O(n × capacity) time, O(n × capacity) space");
        System.out.println("  TSP:          O(n² × 2^n) time - exponential!");
        System.out.println("  LCS:          O(m × n) time for strings of length m, n");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        activitySelectionDemo();
        fractionalKnapsackDemo();
        huffmanCodingDemo();
        greedyVsDP();
        complexityAnalysis();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ Greedy: Local optimality sometimes = global optimality");
        System.out.println("✓ Activity selection: Pick earliest-finish activities");
        System.out.println("✓ Fractional knapsack: Sort by value/weight density");
        System.out.println("✓ Huffman: Combine two smallest frequencies repeatedly");
        System.out.println("✓ Prove greedy works before trusting it!");
        System.out.println("✓ 0/1 knapsack CANNOT be solved greedily (need DP)");
        System.out.println("=".repeat(60));
    }
}
