package com.javalearning.oop;

/**
 * Demonstrates exception handling: managing errors and exceptional conditions.
 * 
 * EXCEPTION HIERARCHY:
 * Throwable (abstract)
 * ├── Error (serious problems, rarely catch: OutOfMemoryError, StackOverflowError)
 * └── Exception (recoverable issues)
 *     ├── Checked Exceptions (extends Exception, not RuntimeException)
 *     │   ├── IOException, SQLException, etc.
 *     │   └── MUST be caught or declared in method signature
 *     └── Unchecked Exceptions (extends RuntimeException)
 *         ├── NullPointerException, IndexOutOfBoundsException, etc.
 *         └── Don't NEED to catch (but should, for good code)
 * 
 * UNDER THE HOOD - Exception Handling Cost:
 * - Creating exception object is expensive (captures full stack trace)
 * - Unwinding stack looks for matching catch block (performance hit)
 * - Exception handlers are compiled to special code blocks
 * - Throwing exception is ~10-100x slower than returning error code
 * - BUT: Don't use exceptions for normal control flow (anti-pattern)
 * 
 * BEST PRACTICES:
 * 1. Catch specific exceptions, not generic Exception
 * 2. Clean up resources with try-with-resources
 * 3. Don't catch and ignore (silent failures)
 * 4. Don't use exceptions for normal control flow
 * 5. Preserve stack trace when re-throwing
 * 
 * WHY EXCEPTIONS MATTER:
 * - Separate error handling from normal logic (cleaner code)
 * - Propagate errors up call stack (don't handle at wrong level)
 * - Guarantee cleanup (finally block)
 * - Type-safe error handling (different exception types)
 */
public class ExceptionHandlingDemo {
    
    public static void main(String[] args) {
        demonstrateTryCatch();
        demonstrateMultipleCatch();
        demonstrateFinally();
        demonstrateTryWithResources();
        demonstrateThrowingExceptions();
    }
    
    /**
     * Basic try-catch: catch exceptions and handle them.
     */
    private static void demonstrateTryCatch() {
        System.out.println("=== TRY-CATCH ===");
        
        try {
            // Code that might throw exception
            int[] numbers = {1, 2, 3};
            System.out.println("Element at index 5: " + numbers[5]);  // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            // Handle specific exception
            System.out.println("ERROR: Index out of bounds - " + e.getMessage());
        }
        
        System.out.println("Program continues after exception handling");
        System.out.println();
    }
    
    /**
     * Multiple catch blocks: handle different exception types.
     * 
     * ORDER MATTERS: More specific exceptions first
     * If you catch general Exception first, other catches unreachable
     */
    private static void demonstrateMultipleCatch() {
        System.out.println("=== MULTIPLE CATCH BLOCKS ===");
        
        try {
            divideNumbers(10, 0);  // Will throw ArithmeticException
        } catch (ArithmeticException e) {
            // More specific catch
            System.out.println("ERROR: Math error - " + e.getMessage());
        } catch (IllegalArgumentException e) {
            // Another specific exception
            System.out.println("ERROR: Invalid argument - " + e.getMessage());
        } catch (Exception e) {
            // Generic catch (last resort)
            System.out.println("ERROR: Unexpected error - " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Finally block: guaranteed to execute, whether exception thrown or not.
     * 
     * WHEN TO USE:
     * - Resource cleanup (close file, database connection)
     * - Logging
     * - Setting state/flags
     * 
     * EXECUTION ORDER:
     * 1. Try block executes (or stops if exception)
     * 2. Matching catch block executes (if exception)
     * 3. Finally ALWAYS executes
     * 4. Method returns
     */
    private static void demonstrateFinally() {
        System.out.println("=== FINALLY BLOCK ===");
        
        try {
            System.out.println("In try block");
            // Example that will throw exception
            throw new RuntimeException("Something went wrong!");
        } catch (RuntimeException e) {
            System.out.println("In catch block: " + e.getMessage());
        } finally {
            // ALWAYS executes
            System.out.println("In finally block - cleanup happens here");
        }
        
        System.out.println("After try-catch-finally");
        System.out.println();
    }
    
    /**
     * Try-with-resources: automatically closes resources.
     * 
     * REQUIRES: Resource must implement AutoCloseable interface
     * 
     * BENEFITS:
     * - Automatic resource cleanup (no manual close() calls)
     * - Exception-safe (resource closed even if exception thrown)
     * - Cleaner code than try-finally with close()
     * 
     * Under the hood: compiler generates finally block that calls close()
     */
    private static void demonstrateTryWithResources() {
        System.out.println("=== TRY-WITH-RESOURCES ===");
        
        try (CustomResource resource = new CustomResource("ResourceA")) {
            // Resource automatically closed after try block
            resource.doSomething();
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        // Resource.close() called automatically here
        
        System.out.println();
    }
    
    /**
     * Throwing exceptions: propagate errors up call stack.
     */
    private static void demonstrateThrowingExceptions() {
        System.out.println("=== THROWING EXCEPTIONS ===");
        
        try {
            validateAge(15);  // Will throw exception
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // ========== HELPER METHODS ==========
    
    /**
     * Method that might throw an exception.
     * 
     * THROWS: Method signature declares it might throw exceptions
     * Caller must either catch or declare in their own throws clause
     */
    private static int divideNumbers(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }
    
    /**
     * Validates age and throws exception if invalid.
     * 
     * WHY: Using exceptions for validation is acceptable when:
     * - Invalid case is truly exceptional (not expected during normal flow)
     * - Need to propagate error up call stack
     * - Want to ensure caller handles error
     * 
     * NOT for: Expected cases like "user entered wrong password"
     */
    private static void validateAge(int age) throws IllegalArgumentException {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (age < 18) {
            throw new IllegalArgumentException("Must be 18 or older");
        }
    }
    
    /**
     * Custom resource that implements AutoCloseable.
     * 
     * Can be used with try-with-resources for automatic cleanup.
     */
    public static class CustomResource implements AutoCloseable {
        private String name;
        private boolean open = true;
        
        public CustomResource(String name) throws Exception {
            System.out.println("Opening resource: " + name);
            this.name = name;
        }
        
        public void doSomething() throws Exception {
            if (!open) {
                throw new Exception("Resource is closed");
            }
            System.out.println("Doing something with resource: " + name);
        }
        
        /**
         * AutoCloseable requirement: must implement close().
         * Called automatically by try-with-resources.
         */
        @Override
        public void close() throws Exception {
            System.out.println("Closing resource: " + name);
            open = false;
        }
    }
}
