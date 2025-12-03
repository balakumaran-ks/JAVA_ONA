/**
 * DYNAMIC PROGRAMMING DEMONSTRATION
 * 
 * This module explores:
 * - Memoization (top-down DP)
 * - Tabulation (bottom-up DP)
 * - Overlapping subproblems
 * - Optimal substructure
 * - Classic DP problems
 * 
 * KEY INSIGHT: Dynamic Programming solves problems by breaking them
 * into overlapping subproblems and storing results to avoid recomputation.
 * The difference between O(2^n) brute force and O(n) DP is dramatic.
 */

import java.util.*;

public class DynamicProgrammingDemo {
    
    // ========== PART 1: FIBONACCI - MEMOIZATION VS RECURSION ==========
    
    /**
     * Problem: Calculate Fibonacci number (naive recursive approach)
     * 
     * F(n) = F(n-1) + F(n-2)
     * F(1) = 1, F(0) = 0
     * 
     * Naive recursion issues:
     * - F(5) calls F(4) and F(3)
     * - F(4) calls F(3) and F(2)
     * - F(3) is computed twice! Same subproblem
     * - Overlapping subproblems
     * 
     * Time: O(2^n) - exponential, very slow for n > 40
     * Space: O(n) - recursion stack depth
     */
    static long fibonacciNaive(int n) {
        if (n <= 1) return n;
        return fibonacciNaive(n - 1) + fibonacciNaive(n - 2);
    }
    
    /**
     * Solution: Memoization (top-down DP)
     * 
     * Algorithm:
     * 1. Use Map to cache results
     * 2. Before computing, check if result cached
     * 3. If cached, return immediately
     * 4. If not, compute and store in cache
     * 
     * F(5):
     *   Compute F(4):
     *     Compute F(3):
     *       Compute F(2):
     *         Compute F(1): 1
     *         Compute F(0): 0
     *         Return 1 (cache)
     *       Compute F(1): 1 (cached!)
     *       Return 2 (cache)
     *     Compute F(2): 1 (cached!)
     *     Return 3 (cache)
     *   Compute F(3): 2 (cached!)
     *   Return 5
     * 
     * Time: O(n) - each F(i) computed only once
     * Space: O(n) - cache + recursion stack
     */
    static long fibonacciMemo(int n, Map<Integer, Long> memo) {
        if (n <= 1) return n;
        
        if (memo.containsKey(n)) {
            return memo.get(n);  // Return cached result
        }
        
        long result = fibonacciMemo(n - 1, memo) + fibonacciMemo(n - 2, memo);
        memo.put(n, result);  // Cache for future use
        return result;
    }
    
    /**
     * Solution: Tabulation (bottom-up DP)
     * 
     * Algorithm:
     * 1. Create array dp[] where dp[i] = F(i)
     * 2. Fill from bottom (F(0), F(1), ..., F(n))
     * 3. Each value computed exactly once, no recursion
     * 
     * Advantages:
     * - No recursion overhead (iterative)
     * - No function call stack
     * - Easier to optimize space
     * 
     * dp[0] = 0
     * dp[1] = 1
     * dp[2] = 1
     * dp[3] = 2
     * dp[4] = 3
     * dp[5] = 5
     * 
     * Time: O(n)
     * Space: O(n) array
     */
    static long fibonacciTabulation(int n) {
        if (n <= 1) return n;
        
        long[] dp = new long[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        
        return dp[n];
    }
    
    /**
     * Optimization: Space-optimized Fibonacci
     * 
     * Notice: dp[i] only depends on dp[i-1] and dp[i-2]
     * Don't need entire array, just keep last two values
     * 
     * Time: O(n)
     * Space: O(1) - constant space!
     */
    static long fibonacciOptimized(int n) {
        if (n <= 1) return n;
        
        long prev2 = 0;  // F(0)
        long prev1 = 1;  // F(1)
        
        for (int i = 2; i <= n; i++) {
            long current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        
        return prev1;
    }
    
    static void fibonacciDemo() {
        System.out.println("=== FIBONACCI: Exponential vs Polynomial ===");
        
        int n = 35;
        System.out.println("Computing F(" + n + "):\n");
        
        long startTime = System.nanoTime();
        long naiveResult = fibonacciNaive(n);
        long naiveTime = System.nanoTime() - startTime;
        System.out.println("Naive (O(2^n)):     " + naiveResult + " in " + (naiveTime / 1_000_000) + " ms");
        
        startTime = System.nanoTime();
        long memoResult = fibonacciMemo(n, new HashMap<>());
        long memoTime = System.nanoTime() - startTime;
        System.out.println("Memoization (O(n)): " + memoResult + " in " + (memoTime / 1_000_000) + " ms");
        
        startTime = System.nanoTime();
        long tabResult = fibonacciTabulation(n);
        long tabTime = System.nanoTime() - startTime;
        System.out.println("Tabulation (O(n)):  " + tabResult + " in " + (tabTime / 1_000_000) + " ms");
        
        startTime = System.nanoTime();
        long optResult = fibonacciOptimized(n);
        long optTime = System.nanoTime() - startTime;
        System.out.println("Optimized (O(n)):   " + optResult + " in " + (optTime / 1_000) + " μs");
        
        System.out.println("\nSpeedup: " + (naiveTime / memoTime) + "x faster with memoization!");
    }
    
    // ========== PART 2: COIN CHANGE PROBLEM ==========
    
    /**
     * Problem: Minimum coins needed to make amount
     * 
     * Given: Coins = {1, 2, 5}, Amount = 11
     * Find: Minimum number of coins to make 11
     * Answer: 3 coins (5 + 5 + 1)
     * 
     * Approach:
     * dp[i] = minimum coins needed to make amount i
     * 
     * For each amount from 1 to target:
     *   For each coin denomination:
     *     If coin <= amount:
     *       dp[amount] = min(dp[amount], dp[amount - coin] + 1)
     * 
     * Example:
     * dp[0] = 0 (no coins needed for 0)
     * dp[1] = dp[0] + 1 = 1 (coin 1)
     * dp[2] = min(dp[1], dp[0]) + 1 = 1 (coin 2)
     * dp[3] = min(dp[2], dp[1]) + 1 = 2 (coins 2+1)
     * dp[5] = 1 (coin 5)
     * ...
     * dp[11] = 3 (coins 5+5+1)
     * 
     * Time: O(amount * coins.length)
     * Space: O(amount)
     */
    static int minCoinsToMakeAmount(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        
        // Initialize with max values (impossible amounts)
        for (int i = 1; i <= amount; i++) {
            dp[i] = Integer.MAX_VALUE;
        }
        dp[0] = 0;  // 0 coins needed for amount 0
        
        // For each amount from 1 to target
        for (int i = 1; i <= amount; i++) {
            // Try each coin
            for (int coin : coins) {
                if (coin <= i && dp[i - coin] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }
    
    /**
     * Reconstruct the coins used to make amount
     * Track not just minimum count, but which coin was used
     */
    static List<Integer> coinsUsed(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        int[] parent = new int[amount + 1];  // Track which coin was used
        
        for (int i = 1; i <= amount; i++) {
            dp[i] = Integer.MAX_VALUE;
        }
        dp[0] = 0;
        
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i && dp[i - coin] != Integer.MAX_VALUE) {
                    if (dp[i - coin] + 1 < dp[i]) {
                        dp[i] = dp[i - coin] + 1;
                        parent[i] = coin;  // Remember which coin led to this state
                    }
                }
            }
        }
        
        // Reconstruct path
        List<Integer> result = new ArrayList<>();
        int current = amount;
        while (current > 0) {
            int coin = parent[current];
            result.add(coin);
            current -= coin;
        }
        return result;
    }
    
    static void coinChangeDemo() {
        System.out.println("\n=== COIN CHANGE PROBLEM ===");
        
        int[] coins = {1, 2, 5};
        int amount = 11;
        
        int minCoins = minCoinsToMakeAmount(coins, amount);
        System.out.println("Coins: " + Arrays.toString(coins));
        System.out.println("Amount: " + amount);
        System.out.println("Minimum coins: " + minCoins);
        
        List<Integer> used = coinsUsed(coins, amount);
        System.out.println("Coins used: " + used);
        System.out.println("Verification: " + used.stream().mapToInt(Integer::intValue).sum() + " = " + amount);
    }
    
    // ========== PART 3: LONGEST INCREASING SUBSEQUENCE ==========
    
    /**
     * Problem: Find length of longest increasing subsequence
     * 
     * Array: [10, 9, 2, 5, 3, 7, 101, 18]
     * LIS: [2, 3, 7, 101] or [2, 3, 7, 18] - length 4
     * 
     * Note: Subsequence (not contiguous), but must be increasing
     * 
     * DP approach:
     * dp[i] = length of LIS ending at index i
     * 
     * For each position i:
     *   dp[i] = 1 (element itself)
     *   For each j < i:
     *     If arr[j] < arr[i]:
     *       dp[i] = max(dp[i], dp[j] + 1)
     * 
     * Example:
     * arr: [10, 9, 2, 5, 3, 7, 101, 18]
     * dp:  [1,  1, 1, 2, 2, 3, 4,   4]
     * 
     * Time: O(n²)
     * Space: O(n)
     */
    static int longestIncreasingSubsequence(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        
        // dp[i] = length of LIS ending at index i
        for (int i = 0; i < n; i++) {
            dp[i] = 1;  // Minimum: element itself
            
            // Check all previous elements
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) {
                    // Can extend LIS ending at j
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        
        // Return maximum length found
        return Arrays.stream(dp).max().orElse(0);
    }
    
    static void lisDemo() {
        System.out.println("\n=== LONGEST INCREASING SUBSEQUENCE ===");
        
        int[] arr = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("Array: " + Arrays.toString(arr));
        
        int lis = longestIncreasingSubsequence(arr);
        System.out.println("LIS length: " + lis);
        System.out.println("Example: [2, 3, 7, 101]");
    }
    
    // ========== PART 4: 0/1 KNAPSACK PROBLEM ==========
    
    /**
     * Problem: Maximize value with weight constraint
     * 
     * Items: {(weight, value)} = {(2,3), (3,4), (4,5), (5,6)}
     * Capacity: 5
     * 
     * Can we choose item? YES (1) or NO (0) - 0/1 decision
     * Maximize: Total value
     * Constraint: Total weight <= capacity
     * 
     * DP approach:
     * dp[i][w] = max value using first i items with weight limit w
     * 
     * For each item i and weight w:
     *   Option 1: Don't take item - dp[i-1][w]
     *   Option 2: Take item - value[i] + dp[i-1][w - weight[i]]
     *   dp[i][w] = max(Option 1, Option 2)
     * 
     * Time: O(n * capacity)
     * Space: O(n * capacity) - can optimize to O(capacity)
     */
    static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        
        // dp[i][w] = max value with first i items and weight limit w
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                int dontTake = dp[i - 1][w];  // Don't take item i-1
                int take = 0;
                
                if (weights[i - 1] <= w) {
                    // Can take item i-1
                    take = values[i - 1] + dp[i - 1][w - weights[i - 1]];
                }
                
                dp[i][w] = Math.max(dontTake, take);
            }
        }
        
        return dp[n][capacity];
    }
    
    static void knapsackDemo() {
        System.out.println("\n=== 0/1 KNAPSACK PROBLEM ===");
        
        int[] weights = {2, 3, 4, 5};
        int[] values = {3, 4, 5, 6};
        int capacity = 5;
        
        System.out.println("Weights: " + Arrays.toString(weights));
        System.out.println("Values:  " + Arrays.toString(values));
        System.out.println("Capacity: " + capacity);
        
        int maxValue = knapsack(weights, values, capacity);
        System.out.println("Maximum value: " + maxValue);
        System.out.println("(Best combination: items with weight 2+3=5, value 3+4=7)");
    }
    
    // ========== PART 5: COMPLEXITY COMPARISON ==========
    
    static void complexityAnalysis() {
        System.out.println("\n=== DYNAMIC PROGRAMMING COMPLEXITY ===");
        
        System.out.println("Fibonacci (n=40):");
        System.out.println("  Naive:          O(2^n) = 1.1 billion operations");
        System.out.println("  DP Memoization: O(n)   = 40 operations");
        System.out.println("  Speedup:        ~27 million times faster!");
        System.out.println();
        
        System.out.println("Coin Change:");
        System.out.println("  Brute force: Try all combinations - exponential");
        System.out.println("  DP:          O(amount × coins.length)");
        System.out.println();
        
        System.out.println("Longest Increasing Subsequence:");
        System.out.println("  Brute force: Check all subsequences - O(2^n)");
        System.out.println("  DP:          O(n²) - practical");
        System.out.println();
        
        System.out.println("0/1 Knapsack:");
        System.out.println("  Brute force: Try all subsets - O(2^n)");
        System.out.println("  DP:          O(n × capacity)");
    }
    
    // ========== PART 6: WHEN TO USE DYNAMIC PROGRAMMING ==========
    
    static void whenToUseDP() {
        System.out.println("\n=== WHEN TO USE DYNAMIC PROGRAMMING ===");
        
        System.out.println("Two key properties:");
        System.out.println("1. Optimal substructure:");
        System.out.println("   Optimal solution contains optimal solutions to subproblems");
        System.out.println("   Example: Shortest path = shortest subpath + last edge");
        System.out.println();
        
        System.out.println("2. Overlapping subproblems:");
        System.out.println("   Same subproblems computed multiple times");
        System.out.println("   Example: F(5) calls F(3) twice, F(3) called F(2) twice");
        System.out.println();
        
        System.out.println("Problems that HAVE these properties:");
        System.out.println("  ✓ Fibonacci, factorial");
        System.out.println("  ✓ Coin change, unbounded knapsack");
        System.out.println("  ✓ LCS, LIS, edit distance");
        System.out.println("  ✓ Shortest path (Bellman-Ford)");
        System.out.println("  ✓ Matrix chain multiplication");
        System.out.println();
        
        System.out.println("Problems that DO NOT:");
        System.out.println("  ✗ Merge sort, quick sort (no overlapping subproblems)");
        System.out.println("  ✗ Binary search (same - single subproblem each time)");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        fibonacciDemo();
        coinChangeDemo();
        lisDemo();
        knapsackDemo();
        complexityAnalysis();
        whenToUseDP();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ DP transforms exponential brute force to polynomial time");
        System.out.println("✓ Memoization: Cache results of subproblems (top-down)");
        System.out.println("✓ Tabulation: Build solution bottom-up (iterative)");
        System.out.println("✓ Overlapping subproblems = profit from DP");
        System.out.println("✓ Optimal substructure = DP applicable");
        System.out.println("✓ Space optimization: Keep only needed states");
        System.out.println("=".repeat(60));
    }
}
