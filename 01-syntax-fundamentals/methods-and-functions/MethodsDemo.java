package com.javalearning.fundamentals;

/**
 * Demonstrates method declaration, invocation, and parameter passing.
 * 
 * METHOD BASICS:
 * [access modifier] [static] [return type] methodName(parameters) { body }
 * 
 * UNDER THE HOOD - PASS-BY-VALUE IN JAVA:
 * - ALL parameters in Java are passed by value
 * - For primitives: copy of actual value passed
 * - For objects: copy of reference (address) passed
 * - This means you can't change what object variable points to in caller's scope
 *   BUT you CAN change the object's contents (it's the same object)
 * 
 * WHY THIS MATTERS:
 * - Prevents accidental modification of caller's primitive variables
 * - But allows methods to modify object state (expected behavior)
 * - Source of confusion for developers transitioning from C++/C# (pass-by-reference)
 */
public class MethodsDemo {
    
    public static void main(String[] args) {
        demonstrateBasicMethods();
        demonstrateParameterPassing();
        demonstrateReturnTypes();
        demonstrateMethodOverloading();
        demonstrateVarargs();
    }
    
    /**
     * Basic method: takes parameters and returns a value.
     * 
     * COMPONENTS:
     * - public: accessible from anywhere
     * - static: belongs to class, not instances (no 'this')
     * - int: return type (this method returns an integer)
     * - add: method name (descriptive name)
     * - (int a, int b): parameters (inputs)
     * - return a + b: return statement (what the method outputs)
     */
    private static void demonstrateBasicMethods() {
        System.out.println("=== BASIC METHODS ===");
        
        // Calling a method: pass arguments, receive result
        int result = add(5, 3);
        System.out.println("add(5, 3) = " + result);
        
        // Method with no return value (void)
        greetUser("Alice");
        
        System.out.println();
    }
    
    /**
     * Demonstrates the critical concept of pass-by-value in Java.
     * 
     * This is perhaps THE most misunderstood aspect of Java.
     */
    private static void demonstrateParameterPassing() {
        System.out.println("=== PARAMETER PASSING (Pass-by-Value) ===");
        
        // ======== PRIMITIVES ARE PASSED BY VALUE (copy) ========
        System.out.println("Primitive type (pass-by-value):");
        int x = 10;
        System.out.println("Before method: x = " + x);
        modifyPrimitive(x);  // x is copied, not referenced
        System.out.println("After method: x = " + x);  // Still 10!
        System.out.println("WHY: Method received copy of value, changes don't affect caller");
        
        // ======== OBJECTS ARE PASSED BY REFERENCE VALUE ========
        System.out.println("\nObject type (pass-by-reference-value):");
        Person person = new Person("John");
        System.out.println("Before method: person.name = " + person.name);
        modifyObjectContent(person);  // Reference copied, but points to same object
        System.out.println("After method: person.name = " + person.name);  // "Jane"!
        System.out.println("WHY: Method received copy of reference, points to SAME object");
        
        // ======== CANNOT CHANGE WHAT REFERENCE POINTS TO ========
        System.out.println("\nCannot reassign object reference in caller:");
        Person person2 = new Person("Bob");
        System.out.println("Before method: person2.name = " + person2.name);
        tryToReassignReference(person2);  // Method receives copy of reference
        System.out.println("After method: person2.name = " + person2.name);  // Still "Bob"
        System.out.println("WHY: Method can change local copy of reference, not caller's reference");
        
        System.out.println();
    }
    
    /**
     * Different return types demonstrate method return values.
     */
    private static void demonstrateReturnTypes() {
        System.out.println("=== RETURN TYPES ===");
        
        // Returns int
        int sum = add(10, 20);
        System.out.println("add(10, 20) = " + sum);
        
        // Returns double
        double average = calculateAverage(10, 20, 30);
        System.out.println("calculateAverage(10, 20, 30) = " + average);
        
        // Returns String
        String message = formatMessage("Hello", "World");
        System.out.println("formatMessage(\"Hello\", \"World\") = " + message);
        
        // Returns boolean
        boolean isEven = isEven(4);
        System.out.println("isEven(4) = " + isEven);
        
        // Returns nothing (void)
        System.out.println("Calling void method:");
        printInfo("Alice", 25);
        
        System.out.println();
    }
    
    /**
     * Method overloading: multiple methods with same name, different parameters.
     * 
     * CRITICAL: Return type alone doesn't distinguish overloaded methods
     * must have DIFFERENT PARAMETER LISTS (different number, type, or order)
     * 
     * WHY OVERLOAD: Cleaner API - same operation, same method name
     * instead of: add(int, int), addDouble(double, double), addLong(long, long)
     * use: add(int, int), add(double, double), add(long, long)
     * 
     * UNDER THE HOOD (Method Overloading Resolution):
     * 1. Exact match: most specific type match wins
     * 2. Autoboxing: primitives converted to wrapper classes if needed
     * 3. Varargs: least preferred
     */
    private static void demonstrateMethodOverloading() {
        System.out.println("=== METHOD OVERLOADING ===");
        
        // All these call different "add" methods based on parameter types
        System.out.println("add(5, 3) = " + add(5, 3));                    // int version
        System.out.println("add(5.0, 3.0) = " + add(5.0, 3.0));           // double version
        System.out.println("add(5.5, 3, 2.5) = " + add(5.5, 3, 2.5));     // 3-param version
        
        System.out.println("\nJava compiler determines which method to call based on:");
        System.out.println("1. Number of parameters");
        System.out.println("2. Type of parameters");
        System.out.println("3. Order of parameters");
        System.out.println("4. Exact match wins (no unnecessary conversions)");
        
        System.out.println();
    }
    
    /**
     * Varargs (Variable arguments): method can accept variable number of parameters.
     * 
     * SYNTAX: type... paramName (three dots means varargs)
     * UNDER THE HOOD: Converted to array by compiler
     * sum(1, 2, 3, 4, 5) becomes sum(new int[]{1, 2, 3, 4, 5})
     * 
     * RULES: 
     * - Varargs must be last parameter
     * - Only one varargs per method
     * - Can be used with fixed parameters: method(String prefix, int... numbers)
     */
    private static void demonstrateVarargs() {
        System.out.println("=== VARARGS (Variable Arguments) ===");
        
        // Can pass any number of int arguments
        System.out.println("sum(1, 2, 3) = " + sum(1, 2, 3));
        System.out.println("sum(1, 2, 3, 4, 5) = " + sum(1, 2, 3, 4, 5));
        System.out.println("sum() = " + sum());  // Even zero arguments
        
        System.out.println("\nVarargs with prefix:");
        printWithPrefix("Prefix", "Hello", "World", "Java");
        
        System.out.println();
    }
    
    // ========== HELPER METHODS ==========
    
    /**
     * Simple addition method: adds two integers.
     * 
     * RETURN: Sum of a and b
     * COMPLEXITY: O(1) - single arithmetic operation
     */
    private static int add(int a, int b) {
        return a + b;
    }
    
    /**
     * Overloaded add for doubles.
     */
    private static double add(double a, double b) {
        return a + b;
    }
    
    /**
     * Overloaded add for three double parameters.
     */
    private static double add(double a, int b, double c) {
        return a + b + c;
    }
    
    /**
     * Greets a user by name.
     * RETURN: void (no return value)
     */
    private static void greetUser(String name) {
        System.out.println("Hello, " + name + "!");
    }
    
    /**
     * Modifies a primitive parameter.
     * 
     * WHY: Changes to x only affect local copy, not caller's variable.
     */
    private static void modifyPrimitive(int x) {
        x = 20;  // Changes local copy only
        System.out.println("Inside method: x = " + x);
    }
    
    /**
     * Modifies object content through reference.
     * 
     * WHY: Method receives copy of reference pointing to SAME object.
     * Changes to object are visible to caller.
     */
    private static void modifyObjectContent(Person person) {
        person.name = "Jane";  // Modifies the object that caller also references
    }
    
    /**
     * Attempts to reassign object reference.
     * 
     * WHY: Does NOT work - method has copy of reference, reassigns only the copy.
     */
    private static void tryToReassignReference(Person person) {
        person = new Person("Charlie");  // Changes local copy of reference only
        System.out.println("Inside method: person.name = " + person.name);
    }
    
    /**
     * Calculates average of three integers.
     * RETURN: Double value (result of division)
     */
    private static double calculateAverage(int a, int b, int c) {
        return (a + b + c) / 3.0;  // Note: /3.0 for floating-point division
    }
    
    /**
     * Formats two strings with a dash separator.
     * RETURN: String
     */
    private static String formatMessage(String a, String b) {
        return a + " - " + b;
    }
    
    /**
     * Checks if a number is even.
     * RETURN: boolean
     */
    private static boolean isEven(int n) {
        return n % 2 == 0;
    }
    
    /**
     * Prints person info.
     * RETURN: void
     */
    private static void printInfo(String name, int age) {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    
    /**
     * Sums variable number of integers using varargs.
     * 
     * IMPLEMENTATION: numbers is treated as int array
     * COMPLEXITY: O(n) where n is number of arguments
     */
    private static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }
    
    /**
     * Prints strings with a prefix using varargs.
     */
    private static void printWithPrefix(String prefix, String... items) {
        for (String item : items) {
            System.out.println(prefix + ": " + item);
        }
    }
    
    /**
     * Simple Person class to demonstrate object passing.
     */
    private static class Person {
        String name;
        
        Person(String name) {
            this.name = name;
        }
    }
}
