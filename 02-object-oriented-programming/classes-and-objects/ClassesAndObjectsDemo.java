package com.javalearning.oop;

/**
 * Demonstrates class declaration, object instantiation, and encapsulation.
 * 
 * CLASS BASICS:
 * Classes are blueprints for creating objects. Each object has:
 * - STATE: Variables (fields) holding data
 * - BEHAVIOR: Methods defining what object can do
 * 
 * MEMORY LAYOUT (when creating new Person("John", 30)):
 * STACK: Reference variable 'person' holds address (e.g., 0x7f123456)
 * HEAP: Object instance at address 0x7f123456 contains:
 *       - name: "John" (reference to String object)
 *       - age: 30 (primitive value)
 *       - object metadata (class info, monitor for synchronization)
 * 
 * WHY THIS MATTERS: Object creation has memory and performance cost
 * - Creating objects is slower than using primitives
 * - Each object has memory overhead (header, padding)
 * - Garbage collection pauses can occur when memory fills up
 */
public class ClassesAndObjectsDemo {
    
    public static void main(String[] args) {
        demonstrateClassDefinition();
        demonstrateObjectCreation();
        demonstrateFields();
        demonstrateConstructors();
        demonstrateThis();
    }
    
    private static void demonstrateClassDefinition() {
        System.out.println("=== CLASS DEFINITION ===");
        System.out.println("Person class has:");
        System.out.println("- Instance variables: name (String), age (int)");
        System.out.println("- Constructor: Person(String name, int age)");
        System.out.println("- Methods: getInfo(), celebrate()");
        System.out.println();
    }
    
    private static void demonstrateObjectCreation() {
        System.out.println("=== OBJECT CREATION ===");
        
        // 'new' keyword allocates memory on heap
        // Constructor is called to initialize the object
        Person person1 = new Person("Alice", 25);
        Person person2 = new Person("Bob", 30);
        
        // Two different objects with different data
        System.out.println("person1: " + person1.getInfo());
        System.out.println("person2: " + person2.getInfo());
        
        // Multiple references to same object
        Person person3 = person1;  // person3 and person1 reference same object
        person3.celebrate();  // Modifies the object that person1 also references
        System.out.println("After person3.celebrate(): " + person1.getInfo());
        
        System.out.println();
    }
    
    private static void demonstrateFields() {
        System.out.println("=== INSTANCE VARIABLES (FIELDS) ===");
        
        Person person = new Person("Charlie", 28);
        
        // Access instance variables through reference
        System.out.println("person.name: " + person.name);
        System.out.println("person.age: " + person.age);
        
        // Modify instance variables (direct access, not recommended in production)
        person.age = 29;
        System.out.println("After modification: " + person.getInfo());
        
        System.out.println("WHY ENCAPSULATION: Direct field access allows invalid states");
        System.out.println("Better: use setters that validate before setting");
        System.out.println();
    }
    
    private static void demonstrateConstructors() {
        System.out.println("=== CONSTRUCTORS ===");
        System.out.println("Constructors initialize object state when created.");
        System.out.println("Used in: Person p = new Person(\"Diana\", 32)");
        System.out.println();
    }
    
    private static void demonstrateThis() {
        System.out.println("=== 'this' KEYWORD ===");
        System.out.println("'this' refers to current object instance.");
        System.out.println("Used to: distinguish instance variables from parameters");
        System.out.println("Example: this.name = name; (in setter method)");
        System.out.println();
    }
    
    /**
     * Simple Person class demonstrating OOP concepts.
     * 
     * MEMBERS:
     * - Instance variables (fields): name, age
     * - Constructor: initializes fields
     * - Instance methods: getInfo(), celebrate()
     */
    public static class Person {
        // Instance variables: each object has its own copy
        public String name;  // Public - direct access (not recommended)
        public int age;      // Public - direct access (not recommended)
        
        /**
         * Constructor: special method called when 'new' keyword used.
         * 
         * NAME: Must match class name exactly
         * RETURN TYPE: None (implicitly returns this object)
         * PURPOSE: Initialize object state to valid values
         * 
         * WHY CONSTRUCTORS MATTER:
         * - Prevent objects from being in invalid state
         * - Perform one-time setup (allocate resources, load data)
         * - Can have multiple overloaded versions
         */
        public Person(String name, int age) {
            // 'this.name' refers to instance variable
            // 'name' refers to parameter
            this.name = name;
            this.age = age;
        }
        
        /**
         * Instance method: has access to 'this' (current object).
         * 
         * Note: Without 'static' keyword, method belongs to instances not class
         */
        public String getInfo() {
            // Can access instance variables through 'this'
            return this.name + " (Age: " + this.age + ")";
        }
        
        /**
         * Method modifying object state.
         */
        public void celebrate() {
            this.age++;  // Increment current object's age
        }
    }
}
