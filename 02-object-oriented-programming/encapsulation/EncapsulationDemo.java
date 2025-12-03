package com.javalearning.oop;

/**
 * Demonstrates encapsulation: bundling data and methods while hiding internal details.
 * 
 * ENCAPSULATION PRINCIPLES:
 * 1. Private fields: hide internal state from external access
 * 2. Public methods: provide controlled interface
 * 3. Validation: setters can validate before changing state
 * 4. Consistency: object maintains valid state through controlled access
 * 
 * ACCESS MODIFIERS:
 * - private: only this class can access (most restrictive)
 * - package-private (default): only classes in same package
 * - protected: same package + subclasses
 * - public: anyone can access (most permissive)
 * 
 * MEMORY IMPACT:
 * Encapsulated objects can be optimized by JVM:
 * - Escape analysis: determine if object is truly private
 * - Stack allocation: move heap object to stack if safe
 * - Scalar replacement: replace object with individual fields in registers
 * 
 * WHY ENCAPSULATION MATTERS:
 * - Prevents invalid states: age can't be negative, balance can't be negative
 * - Allows implementation changes: internal details can change without breaking clients
 * - Code maintainability: single place to add validation logic
 * - Real-world modeling: matches how we interact with systems (through interfaces)
 * 
 * WHEN TO APPLY:
 * - Always make fields private
 * - Provide getters/setters as needed
 * - Add validation in setters for critical data
 * - Consider immutability for data classes
 */
public class EncapsulationDemo {
    
    public static void main(String[] args) {
        demonstrateEncapsulation();
        demonstrateValidation();
        demonstrateBenefitsOfEncapsulation();
    }
    
    private static void demonstrateEncapsulation() {
        System.out.println("=== ENCAPSULATION BASICS ===");
        
        // Create account with initial balance
        BankAccount account = new BankAccount("Alice", 1000.0);
        
        // Access through public methods (not direct field access)
        System.out.println("Account holder: " + account.getHolder());
        System.out.println("Initial balance: $" + account.getBalance());
        
        // Modify through controlled interface
        account.deposit(500);
        System.out.println("After deposit: $" + account.getBalance());
        
        // Withdrawal with validation
        if (account.withdraw(200)) {
            System.out.println("After withdrawal: $" + account.getBalance());
        }
        
        System.out.println();
    }
    
    private static void demonstrateValidation() {
        System.out.println("=== VALIDATION IN ENCAPSULATION ===");
        
        BankAccount account = new BankAccount("Bob", 500.0);
        System.out.println("Initial balance: $" + account.getBalance());
        
        // Valid withdrawal
        System.out.print("Withdraw $300: ");
        if (account.withdraw(300)) {
            System.out.println("Success, balance: $" + account.getBalance());
        } else {
            System.out.println("Failed");
        }
        
        // Invalid withdrawal (insufficient funds)
        System.out.print("Withdraw $300: ");
        if (account.withdraw(300)) {
            System.out.println("Success, balance: $" + account.getBalance());
        } else {
            System.out.println("Failed - insufficient funds!");
        }
        
        // Invalid operation (negative deposit)
        System.out.print("Deposit -100: ");
        account.deposit(-100);
        // No output - validation prevented this
        
        System.out.println();
    }
    
    private static void demonstrateBenefitsOfEncapsulation() {
        System.out.println("=== BENEFITS OF ENCAPSULATION ===");
        System.out.println("1. Prevents invalid states");
        System.out.println("2. Centralizes validation logic");
        System.out.println("3. Allows implementation changes");
        System.out.println("4. Improves maintainability");
        System.out.println("5. Reduces coupling between classes");
        System.out.println();
    }
    
    /**
     * BankAccount example: properly encapsulated class.
     * 
     * DESIGN:
     * - Fields are private: cannot be accessed directly
     * - Getters provide read-only access
     * - Setters (withdrawal/deposit) provide controlled write access
     * - Validation prevents invalid states
     * 
     * WHY: Without encapsulation, someone could do:
     * account.balance = -1000000;  // Invalid state!
     * 
     * With encapsulation:
     * account.withdraw(1000000);  // Validated, prevented if insufficient
     */
    public static class BankAccount {
        // Private fields: hidden from outside
        private String holder;
        private double balance;
        private int transactionCount;
        
        public BankAccount(String holder, double initialBalance) {
            this.holder = holder;
            this.balance = initialBalance;
            this.transactionCount = 0;
        }
        
        // Getter: read-only access to holder
        public String getHolder() {
            return holder;
        }
        
        // Getter: read-only access to balance
        public double getBalance() {
            return balance;
        }
        
        /**
         * Deposit money: performs validation.
         * 
         * VALIDATION:
         * - Amount must be positive
         * - Updates transaction counter
         */
        public void deposit(double amount) {
            // VALIDATION: prevent invalid operation
            if (amount <= 0) {
                System.out.println("ERROR: Cannot deposit negative or zero amount");
                return;
            }
            
            this.balance += amount;
            this.transactionCount++;
            System.out.println("Deposited: $" + amount);
        }
        
        /**
         * Withdraw money: returns boolean to indicate success/failure.
         * 
         * VALIDATION:
         * - Amount must be positive
         * - Cannot exceed current balance
         * - Updates transaction counter
         * 
         * RETURN: true if successful, false if failed (insufficient funds)
         */
        public boolean withdraw(double amount) {
            // VALIDATION: prevent invalid operations
            if (amount <= 0) {
                System.out.println("ERROR: Cannot withdraw negative or zero amount");
                return false;
            }
            
            if (amount > balance) {
                System.out.println("ERROR: Insufficient funds");
                return false;
            }
            
            this.balance -= amount;
            this.transactionCount++;
            return true;
        }
        
        /**
         * Show account statement.
         */
        public void printStatement() {
            System.out.println("===== ACCOUNT STATEMENT =====");
            System.out.println("Holder: " + holder);
            System.out.println("Balance: $" + balance);
            System.out.println("Transactions: " + transactionCount);
        }
    }
}
