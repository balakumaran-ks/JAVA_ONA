package com.javalearning.projects.beginner;

import java.util.Scanner;

/**
 * BEGINNER PROJECT: Calculator Application
 * 
 * PURPOSE: Reinforce syntax, operators, methods, and exception handling
 * 
 * CONCEPTS DEMONSTRATED:
 * - Variables and data types (double for calculations)
 * - Operators (+, -, *, /, %)
 * - Methods (encapsulation of logic)
 * - Control flow (if/else for operation selection)
 * - Input/Output (Scanner for user input)
 * - Exception handling (NumberFormatException)
 * - String parsing (Double.parseDouble)
 * 
 * REQUIREMENTS:
 * ✓ Add, subtract, multiply, divide two numbers
 * ✓ Handle division by zero
 * ✓ Input validation
 * ✓ User-friendly interface
 * ✓ Ability to perform multiple calculations
 * 
 * LEARNING OUTCOMES:
 * - How to structure a program with methods
 * - Exception handling for robust applications
 * - User input/output for interactive programs
 * - Why input validation matters
 */
public class CalculatorApp {
    
    public static void main(String[] args) {
        System.out.println("===== JAVA CALCULATOR =====");
        System.out.println("Demonstrates: syntax, operators, methods, exception handling\n");
        
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculating = true;
        
        while (continueCalculating) {
            try {
                // Get first number
                System.out.print("Enter first number: ");
                double num1 = getDoubleInput(scanner);
                
                // Get operation
                System.out.print("Enter operation (+, -, *, /, %): ");
                String operation = scanner.nextLine().trim();
                
                // Get second number
                System.out.print("Enter second number: ");
                double num2 = getDoubleInput(scanner);
                
                // Perform calculation
                double result = calculate(num1, num2, operation);
                System.out.println("Result: " + num1 + " " + operation + " " + num2 + " = " + result);
                
                // Ask if continue
                System.out.print("\nPerform another calculation? (yes/no): ");
                String response = scanner.nextLine().trim().toLowerCase();
                continueCalculating = response.equals("yes") || response.equals("y");
                System.out.println();
                
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Please enter a valid number\n");
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("ERROR: Unexpected error - " + e.getMessage() + "\n");
            }
        }
        
        System.out.println("Thank you for using Calculator!");
        scanner.close();
    }
    
    /**
     * Validates and gets double input from user.
     * 
     * WHY SEPARATE METHOD:
     * - Encapsulates input validation logic
     * - Reusable (called twice for num1 and num2)
     * - Easier to test
     * 
     * THROWS: NumberFormatException if invalid input
     */
    private static double getDoubleInput(Scanner scanner) throws NumberFormatException {
        String input = scanner.nextLine().trim();
        
        if (input.isEmpty()) {
            throw new NumberFormatException("Input cannot be empty");
        }
        
        return Double.parseDouble(input);
    }
    
    /**
     * Performs calculation based on operation.
     * 
     * DEMONSTRATES:
     * - Switch statement for multiple operations
     * - Exception handling for division by zero
     * - Method returning computed value
     * 
     * THROWS: IllegalArgumentException for unknown operation
     *         ArithmeticException for division by zero
     */
    private static double calculate(double num1, double num2, String operation) 
            throws IllegalArgumentException, ArithmeticException {
        
        // WHY SWITCH: Cleaner than if-else for multiple exact value matches
        // Performance benefit: O(1) vs O(n) for if-else chain
        switch (operation) {
            case "+":
                return add(num1, num2);
            case "-":
                return subtract(num1, num2);
            case "*":
                return multiply(num1, num2);
            case "/":
                if (num2 == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                return divide(num1, num2);
            case "%":
                if (num2 == 0) {
                    throw new ArithmeticException("Cannot perform modulo with zero");
                }
                return modulo(num1, num2);
            default:
                throw new IllegalArgumentException("Unknown operation: " + operation);
        }
    }
    
    // ========== BASIC OPERATIONS ==========
    // WHY SEPARATE METHODS: Each operation could have validation/special logic
    // Makes code extensible (easy to add new operations)
    
    private static double add(double a, double b) {
        return a + b;
    }
    
    private static double subtract(double a, double b) {
        return a - b;
    }
    
    private static double multiply(double a, double b) {
        return a * b;
    }
    
    private static double divide(double a, double b) {
        return a / b;
    }
    
    private static double modulo(double a, double b) {
        return a % b;
    }
}
