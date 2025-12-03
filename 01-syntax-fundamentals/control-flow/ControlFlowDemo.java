package com.javalearning.fundamentals;

/**
 * Demonstrates all control flow structures: if/else, switch, loops.
 * 
 * Control flow determines the execution path through your program.
 * 
 * WHY EFFICIENT CONTROL FLOW MATTERS:
 * - If/else chains vs switch: switch is faster for many cases (table lookup)
 * - Loop choice matters for performance: for > enhanced for > while > do-while (generally)
 * - Break/continue prevent unnecessary iterations (O(n) vs O(n²) difference!)
 * - Nested loops: O(n²) complexity is often a performance problem
 */
public class ControlFlowDemo {
    
    public static void main(String[] args) {
        demonstrateIfElse();
        demonstrateSwitch();
        demonstrateForLoop();
        demonstrateEnhancedForLoop();
        demonstrateWhileLoop();
        demonstrateDoWhileLoop();
        demonstrateBreakContinue();
        demonstrateNestedLoops();
    }
    
    /**
     * If-Else statements allow conditional execution.
     * 
     * EXECUTION: Evaluates condition top-to-bottom, executes first true block
     * 
     * BEST PRACTICE: Check most likely conditions first to minimize evaluations
     * Example: if (isNull) return; // Check fast condition first
     *         else if (isExpensive()) // Then check expensive operation
     */
    private static void demonstrateIfElse() {
        System.out.println("=== IF-ELSE STATEMENTS ===");
        
        int age = 25;
        
        if (age < 13) {
            System.out.println("Child");
        } else if (age < 18) {
            System.out.println("Teenager");
        } else if (age < 65) {
            System.out.println("Adult");
        } else {
            System.out.println("Senior");
        }
        
        // If with AND (&&) - short-circuits, evaluates left to right
        // WHY: Fail-fast approach for safety
        String person = "John";
        if (person != null && person.length() > 3) {
            System.out.println("Valid name");
        }
        // person != null is checked first - prevents NullPointerException
        
        System.out.println();
    }
    
    /**
     * Switch statement - more efficient than multiple if-else for many conditions.
     * 
     * EXECUTION: Computes hash/lookup table in most JVMs, O(1) access vs O(n) for if-else
     * FALL-THROUGH: Execution continues to next case unless 'break' is used
     * 
     * WHEN TO USE:
     * - 3+ conditions on same variable: use switch
     * - Complex conditions: use if-else
     * - Checking ranges: use if-else (switch works on exact values)
     * 
     * JAVA 12+: Can use "switch expressions" for cleaner syntax
     */
    private static void demonstrateSwitch() {
        System.out.println("=== SWITCH STATEMENT ===");
        
        int dayNumber = 3;
        String dayName;
        
        // Traditional switch (requires break to prevent fall-through)
        switch (dayNumber) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
            case 7:  // Fall-through: cases 6 and 7 both execute this
                dayName = "Weekend";
                break;
            default:
                dayName = "Invalid day";
        }
        
        System.out.println("Day " + dayNumber + " is " + dayName);
        
        // WHY PERFORMANCE MATTERS: Switch is O(1), if-else is O(n)
        // With 100 conditions, if-else checks up to 100 times
        // Switch checks in constant time (hash table lookup)
        
        System.out.println();
    }
    
    /**
     * Traditional for loop: for (init; condition; update)
     * 
     * EXECUTION ORDER:
     * 1. Initialization (execute once)
     * 2. Check condition (execute before each iteration)
     * 3. Execute loop body
     * 4. Update (execute after each iteration)
     * 5. Go back to step 2
     * 
     * MOST EFFICIENT loop when you know iteration count (O(n) complexity)
     */
    private static void demonstrateForLoop() {
        System.out.println("=== TRADITIONAL FOR LOOP ===");
        
        // Counting loop
        System.out.print("Count: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Common pattern: reverse loop
        System.out.print("Reverse: ");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Multiple initialization and update (valid but rarely used)
        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.println("i=" + i + ", j=" + j);
        }
        
        System.out.println();
    }
    
    /**
     * Enhanced for loop (for-each): for (type var : collection)
     * 
     * ADVANTAGES: Cleaner syntax, no manual index management
     * LIMITATION: Cannot modify collection during iteration (ConcurrentModificationException)
     * 
     * WHEN TO USE:
     * - Iterating through entire collection: use enhanced for
     * - Needing index: use traditional for
     * - Removing items during iteration: use iterator instead
     */
    private static void demonstrateEnhancedForLoop() {
        System.out.println("=== ENHANCED FOR LOOP (for-each) ===");
        
        int[] numbers = {10, 20, 30, 40, 50};
        
        // Clean syntax - no index
        System.out.print("Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // Works with any Iterable (ArrayList, HashSet, etc.)
        java.util.List<String> fruits = java.util.Arrays.asList("Apple", "Banana", "Orange");
        System.out.print("Fruits: ");
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
        System.out.println();
        
        System.out.println();
    }
    
    /**
     * While loop: while (condition)
     * 
     * EXECUTION: Check condition before each iteration
     * USE: When iteration count unknown (e.g., waiting for user input)
     * RISK: Infinite loop if condition never becomes false
     * 
     * EXAMPLE USE CASE:
     * while (!userQuits) {
     *     getUserInput();
     * }
     */
    private static void demonstrateWhileLoop() {
        System.out.println("=== WHILE LOOP ===");
        
        int count = 1;
        while (count <= 3) {
            System.out.println("Count: " + count);
            count++;
        }
        
        // Common pattern: sentinel value
        System.out.println("\nSimulating user input (using max iterations to prevent infinite loop):");
        int iterations = 0;
        int maxIterations = 3;
        while (iterations < maxIterations) {
            System.out.println("Iteration: " + (iterations + 1));
            iterations++;
        }
        
        System.out.println();
    }
    
    /**
     * Do-While loop: do { } while (condition)
     * 
     * KEY DIFFERENCE: Executes body at least once, then checks condition
     * USE: Menu systems, input validation (need at least one attempt)
     * 
     * EXAMPLE USE CASE:
     * do {
     *     getUserChoice();  // Runs at least once
     * } while (!validChoice);
     */
    private static void demonstrateDoWhileLoop() {
        System.out.println("=== DO-WHILE LOOP ===");
        
        int count = 1;
        do {
            System.out.println("Do-While Count: " + count);
            count++;
        } while (count <= 3);
        
        // Key point: body executes even if condition is initially false
        System.out.println("\nDo-while executes at least once:");
        int num = 10;
        do {
            System.out.println("This prints even though num > 5: num = " + num);
            num++;
        } while (num < 5);  // Condition is false, but body ran once
        
        System.out.println();
    }
    
    /**
     * Break and Continue statements optimize loop execution.
     * 
     * BREAK: Exits loop immediately (also used in switch)
     * CONTINUE: Skips to next iteration
     * 
     * WHY THESE MATTER:
     * - Prevent unnecessary iterations (saves CPU cycles)
     * - Example: Break when searching and item found (O(n) vs O(1) best case)
     * - Make code more readable and intent clear
     */
    private static void demonstrateBreakContinue() {
        System.out.println("=== BREAK AND CONTINUE ===");
        
        // BREAK: Find number and exit
        System.out.print("Search for 3 in [1,2,3,4,5]: ");
        int target = 3;
        for (int i = 1; i <= 5; i++) {
            if (i == target) {
                System.out.println("Found " + target);
                break;  // Exit immediately
            }
        }
        
        // Without break: would continue checking 4, 5 (unnecessary work)
        
        // CONTINUE: Skip even numbers
        System.out.print("Odd numbers in 1-5: ");
        for (int i = 1; i <= 5; i++) {
            if (i % 2 == 0) {
                continue;  // Skip this iteration
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        System.out.println();
    }
    
    /**
     * Nested loops demonstrate O(n²) complexity.
     * 
     * WHY THIS MATTERS: Nested loops are often performance bottlenecks.
     * Example: Comparing each element to every other element = O(n²)
     * 
     * OPTIMIZATION: Many O(n²) algorithms can be reduced to O(n log n)
     * with better algorithms (sort before comparing, use hash maps, etc.)
     */
    private static void demonstrateNestedLoops() {
        System.out.println("=== NESTED LOOPS (O(n²) COMPLEXITY) ===");
        
        // Multiplication table: O(n²) - n*n operations
        System.out.println("2x2 Multiplication Table:");
        for (int i = 1; i <= 2; i++) {
            for (int j = 1; j <= 2; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println();
        }
        
        // WHY: With n=2, executes 4 times. With n=1000, executes 1,000,000 times!
        // This is why nested loops are watched carefully in performance optimization
        
        // Breaking out of nested loop using labeled break
        System.out.println("\nLabeled break - exit nested loop:");
        outer:  // Label for outer loop
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Breaking out of nested loop at i=" + i + ", j=" + j);
                    break outer;  // Breaks from outer loop, not just inner
                }
                System.out.print("(" + i + "," + j + ") ");
            }
            System.out.println();
        }
        
        System.out.println();
    }
}
