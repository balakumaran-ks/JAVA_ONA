package com.javalearning.fundamentals;

/**
 * Demonstrates all operator types and operator precedence.
 * 
 * OPERATOR PRECEDENCE (highest to lowest):
 * 1. Postfix: expr++, expr--
 * 2. Prefix/Unary: ++expr, --expr, +expr, -expr, !expr
 * 3. Multiplicative: *, /, %
 * 4. Additive: +, -
 * 5. Shift: <<, >>, >>>
 * 6. Relational: <, >, <=, >=, instanceof
 * 7. Equality: ==, !=
 * 8. Bitwise AND: &
 * 9. Bitwise XOR: ^
 * 10. Bitwise OR: |
 * 11. Logical AND: &&
 * 12. Logical OR: ||
 * 13. Ternary: ?:
 * 14. Assignment: =, +=, -=, *=, /=, %=, etc.
 * 
 * WHY THIS MATTERS: Operator precedence determines evaluation order.
 * Without understanding precedence, expressions produce unexpected results.
 * Use parentheses to clarify intent: result = (a + b) * c vs result = a + (b * c)
 */
public class OperatorsDemo {
    
    public static void main(String[] args) {
        demonstrateArithmeticOperators();
        demonstrateRelationalOperators();
        demonstrateLogicalOperators();
        demonstrateBitwiseOperators();
        demonstrateUnaryOperators();
        demonstrateTernaryOperator();
    }
    
    /**
     * Arithmetic operators: +, -, *, /, %
     * 
     * IMPORTANT: Integer division truncates (5 / 2 = 2, not 2.5)
     * To get accurate division, at least one operand must be floating-point
     */
    private static void demonstrateArithmeticOperators() {
        System.out.println("=== ARITHMETIC OPERATORS ===");
        
        int a = 10, b = 3;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));      // 13
        System.out.println("a - b = " + (a - b));      // 7
        System.out.println("a * b = " + (a * b));      // 30
        System.out.println("a / b = " + (a / b));      // 3 (truncated, not 3.33)
        System.out.println("a % b = " + (a % b));      // 1 (remainder)
        
        // WHY: Understanding integer division is crucial for:
        // - Avoiding rounding errors in integer-only calculations
        // - Correct modulo operations for cycling and distribution
        
        // Floating-point division gives precise result
        System.out.println("(double)a / b = " + ((double)a / b));  // 3.333...
        
        // Modulo with negative numbers: result takes sign of dividend
        System.out.println("-10 % 3 = " + (-10 % 3));  // -1
        System.out.println("10 % -3 = " + (10 % -3));  // 1
        
        System.out.println();
    }
    
    /**
     * Relational operators: <, >, <=, >=, ==, !=
     * Return boolean true or false
     * 
     * IMPORTANT: Use == for primitives, .equals() for objects
     * WHY: == checks reference equality for objects, not value equality
     */
    private static void demonstrateRelationalOperators() {
        System.out.println("=== RELATIONAL OPERATORS ===");
        
        int x = 15, y = 20;
        System.out.println("x = " + x + ", y = " + y);
        System.out.println("x < y = " + (x < y));      // true
        System.out.println("x > y = " + (x > y));      // false
        System.out.println("x <= y = " + (x <= y));    // true
        System.out.println("x >= y = " + (x >= y));    // false
        System.out.println("x == y = " + (x == y));    // false
        System.out.println("x != y = " + (x != y));    // true
        
        // Object comparison - common mistake
        String str1 = new String("hello");
        String str2 = new String("hello");
        String str3 = "hello";
        String str4 = "hello";
        
        // WHY THESE DIFFERENCES:
        // == checks if references point to same object (memory address)
        // .equals() checks if content is equivalent
        System.out.println("\nString comparison:");
        System.out.println("str1 == str2: " + (str1 == str2));        // false (different objects)
        System.out.println("str1.equals(str2): " + (str1.equals(str2))); // true (same content)
        System.out.println("str3 == str4: " + (str3 == str4));        // true (same String Pool entry)
        
        System.out.println();
    }
    
    /**
     * Logical operators: &&, ||, !
     * 
     * CRITICAL: && and || are SHORT-CIRCUIT operators
     * - && stops evaluating if first operand is false
     * - || stops evaluating if first operand is true
     * 
     * WHY THIS MATTERS: 
     * - Performance: Avoid unnecessary computation
     * - Safety: Prevents null pointer exceptions
     *   Example: (obj != null && obj.getValue() > 5) safe from NPE
     */
    private static void demonstrateLogicalOperators() {
        System.out.println("=== LOGICAL OPERATORS ===");
        
        boolean p = true, q = false;
        System.out.println("p = " + p + ", q = " + q);
        System.out.println("p && q = " + (p && q));    // false (AND)
        System.out.println("p || q = " + (p || q));    // true (OR)
        System.out.println("!p = " + (!p));            // false (NOT)
        System.out.println("!q = " + (!q));            // true
        
        // Short-circuit demonstration
        System.out.println("\nShort-circuit evaluation:");
        System.out.println("false && expensive(): " + (false && expensiveOperation()));
        // Note: expensiveOperation() NOT called because && short-circuits on false
        
        System.out.println("true || expensive(): " + (true || expensiveOperation()));
        // Note: expensiveOperation() NOT called because || short-circuits on true
        
        System.out.println("true && expensive(): " + (true && expensiveOperation()));
        // expensiveOperation() IS called because && evaluates both with true first
        
        System.out.println();
    }
    
    /**
     * Bitwise operators: &, |, ^, ~, <<, >>, >>>
     * 
     * These operators work on individual bits of integers.
     * WHY KNOW THIS:
     * - Bit manipulation for flags and permissions (Unix chmod: 755 = rwxr-xr-x)
     * - Optimization of tight loops and performance-critical code
     * - Cryptography and compression algorithms
     * - Graphics and game development (pixel manipulation)
     * 
     * TIME COMPLEXITY: O(1) - hardware operation
     * SPACE COMPLEXITY: O(1) - operates on fixed-size integers
     */
    private static void demonstrateBitwiseOperators() {
        System.out.println("=== BITWISE OPERATORS ===");
        
        int a = 5;      // 0101 in binary
        int b = 3;      // 0011 in binary
        
        System.out.println("a = " + a + " (binary: " + Integer.toBinaryString(a) + ")");
        System.out.println("b = " + b + " (binary: " + Integer.toBinaryString(b) + ")");
        
        // Bitwise AND: both bits must be 1
        // 0101 & 0011 = 0001 = 1
        System.out.println("a & b = " + (a & b) + " (binary: " + Integer.toBinaryString(a & b) + ")");
        
        // Bitwise OR: at least one bit must be 1
        // 0101 | 0011 = 0111 = 7
        System.out.println("a | b = " + (a | b) + " (binary: " + Integer.toBinaryString(a | b) + ")");
        
        // Bitwise XOR: bits must be different
        // 0101 ^ 0011 = 0110 = 6
        System.out.println("a ^ b = " + (a ^ b) + " (binary: " + Integer.toBinaryString(a ^ b) + ")");
        
        // Bitwise NOT: flip all bits (~5 = -6, due to two's complement)
        System.out.println("~a = " + (~a) + " (binary: " + Integer.toBinaryString(~a) + ")");
        
        // Left shift (<<): multiply by 2^n
        // 0101 << 1 = 1010 = 10 (5 * 2 = 10)
        System.out.println("a << 1 = " + (a << 1));    // 10 (equivalent to 5 * 2)
        
        // Right shift (>>): divide by 2^n (preserve sign)
        // 0101 >> 1 = 0010 = 2 (5 / 2 = 2)
        System.out.println("a >> 1 = " + (a >> 1));    // 2 (equivalent to 5 / 2)
        
        // Unsigned right shift (>>>): divide by 2^n (don't preserve sign)
        int neg = -5;
        System.out.println("(-5) >> 1 = " + (neg >> 1));      // -3 (preserves sign)
        System.out.println("(-5) >>> 1 = " + (neg >>> 1));    // Large positive (fills with 0)
        
        System.out.println();
    }
    
    /**
     * Unary operators: ++, --, +, -, !
     * 
     * Pre vs Post increment:
     * - Pre (++i): increment first, then return value
     * - Post (i++): return value first, then increment
     * 
     * WHY: In loops, ++i is slightly faster than i++ because:
     * - ++i returns the incremented value directly
     * - i++ creates temporary object with old value, increments, returns temp
     * (Modern compilers optimize this away, but ++i is still best practice)
     */
    private static void demonstrateUnaryOperators() {
        System.out.println("=== UNARY OPERATORS ===");
        
        int i = 5;
        System.out.println("i = " + i);
        System.out.println("++i = " + (++i));          // 6 (increment first)
        System.out.println("i = " + i);
        
        i = 5;
        System.out.println("\ni = " + i);
        System.out.println("i++ = " + (i++));          // 5 (return first, then increment)
        System.out.println("i = " + i);
        
        // Practical difference in loops
        System.out.println("\nLoop performance consideration:");
        System.out.println("Use ++i instead of i++ in loops");
        System.out.println("for (int j = 0; j < 10; ++j) { }  // Preferred");
        System.out.println("for (int j = 0; j < 10; j++) { }  // Fine, but slower conceptually");
        
        System.out.println();
    }
    
    /**
     * Ternary conditional operator: condition ? valueIfTrue : valueIfFalse
     * 
     * Equivalent to: if (condition) valueIfTrue; else valueIfFalse;
     * 
     * WHY: More concise for simple conditionals, but can reduce readability
     * if overused (nested ternaries are hard to read)
     */
    private static void demonstrateTernaryOperator() {
        System.out.println("=== TERNARY OPERATOR ===");
        
        int age = 25;
        String status = age >= 18 ? "Adult" : "Minor";
        System.out.println("age = " + age + ", status = " + status);
        
        age = 15;
        status = age >= 18 ? "Adult" : "Minor";
        System.out.println("age = " + age + ", status = " + status);
        
        // Nested ternaries - generally avoid for readability
        int score = 85;
        String grade = score >= 90 ? "A" : 
                      score >= 80 ? "B" : 
                      score >= 70 ? "C" : "F";
        System.out.println("score = " + score + ", grade = " + grade);
        
        System.out.println();
    }
    
    /**
     * Simulates an expensive operation to demonstrate short-circuit evaluation.
     */
    private static boolean expensiveOperation() {
        System.out.print("(expensive operation called) ");
        // In reality, this might query database, call API, etc.
        return true;
    }
}
