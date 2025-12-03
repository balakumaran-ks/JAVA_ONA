package com.javalearning.oop;

/**
 * Demonstrates inheritance: extending class functionality through hierarchy.
 * 
 * INHERITANCE BASICS:
 * - Subclass extends superclass: class Dog extends Animal { }
 * - Subclass inherits all public/protected members from superclass
 * - Subclass can override methods to change behavior
 * - Single inheritance in Java (one extends clause)
 * - Multiple inheritance through interfaces (not shown here)
 * 
 * UNDER THE HOOD - METHOD LOOKUP:
 * When calling object.method():
 * 1. Check if method exists in object's actual class
 * 2. If not, check parent class
 * 3. Keep going up inheritance chain
 * 4. If not found anywhere, compile error
 * 
 * This is called "method resolution" and requires runtime knowledge of actual object type.
 * 
 * WHY INHERITANCE MATTERS:
 * - Code reuse: common functionality in parent, specific in child
 * - Polymorphism: treat objects uniformly through parent interface
 * - Hierarchy modeling: represents real-world relationships
 * - Performance: shared implementation = smaller code
 * 
 * WHEN TO USE:
 * - IS-A relationship: Dog IS-A Animal (good inheritance)
 * - HAS-A relationship: Dog HAS-A Collar (use composition instead)
 */
public class InheritanceDemo {
    
    public static void main(String[] args) {
        demonstrateBasicInheritance();
        demonstrateMethodOverriding();
        demonstrateSuperKeyword();
        demonstrateInheritanceHierarchy();
    }
    
    private static void demonstrateBasicInheritance() {
        System.out.println("=== BASIC INHERITANCE ===");
        
        // Dog inherits from Animal
        Dog dog = new Dog("Buddy");
        System.out.println(dog.getInfo());           // Uses inherited method
        System.out.println("Bark: " + dog.speak());  // Uses overridden method
        
        // Cat also inherits from Animal
        Cat cat = new Cat("Whiskers");
        System.out.println(cat.getInfo());           // Uses inherited method
        System.out.println("Meow: " + cat.speak());  // Uses overridden method
        
        System.out.println();
    }
    
    private static void demonstrateMethodOverriding() {
        System.out.println("=== METHOD OVERRIDING ===");
        System.out.println("Dog.speak() overrides Animal.speak()");
        System.out.println("Cat.speak() overrides Animal.speak()");
        System.out.println("Each subclass provides its own implementation");
        System.out.println();
    }
    
    private static void demonstrateSuperKeyword() {
        System.out.println("=== SUPER KEYWORD ===");
        
        Dog dog = new Dog("Max");
        System.out.println("Dog constructor calls super(name)");
        System.out.println("This calls parent constructor: Animal(String)");
        System.out.println("Result: " + dog.getInfo());
        
        System.out.println("\nSuper can call parent methods:");
        dog.describeDetails();
        System.out.println();
    }
    
    private static void demonstrateInheritanceHierarchy() {
        System.out.println("=== INHERITANCE HIERARCHY ===");
        System.out.println("Animal (parent)");
        System.out.println("├── Dog (extends Animal)");
        System.out.println("└── Cat (extends Animal)");
        System.out.println();
    }
    
    /**
     * Parent class: defines common functionality.
     * 
     * DESIGN: Contains methods/fields used by all subclasses
     */
    public static class Animal {
        protected String name;  // Protected: accessible to subclasses
        
        public Animal(String name) {
            this.name = name;
        }
        
        /**
         * Template method: meant to be overridden by subclasses.
         * Provides default implementation, but subclasses typically override.
         */
        public String speak() {
            return "Animal sound";  // Generic sound
        }
        
        /**
         * Common method: used by all subclasses, no need to override.
         */
        public String getInfo() {
            return "Animal: " + name;
        }
    }
    
    /**
     * Subclass: extends Animal with specific behavior.
     * 
     * INHERITANCE:
     * - Inherits: name field, getInfo() method
     * - Overrides: speak() method
     * - Adds: method-specific implementation
     */
    public static class Dog extends Animal {
        /**
         * Constructor: calls parent constructor using super().
         * 
         * WHY: If parent has non-default constructor, must initialize it.
         * Java automatically calls super() if not explicit, but only if parent
         * has default constructor. Here, parent requires String, so must use super(name).
         */
        public Dog(String name) {
            super(name);  // Call parent constructor
        }
        
        /**
         * Override: provides specific implementation for Dog.
         * 
         * @Override annotation (optional) tells compiler to check this
         * really overrides parent method. Helps catch typos.
         */
        @Override
        public String speak() {
            return "Woof!";  // Dog-specific behavior
        }
        
        /**
         * New method specific to Dog (not in parent).
         */
        public void describeDetails() {
            System.out.println("Calling super.getInfo(): " + super.getInfo());
            System.out.println("This dog's speak(): " + speak());
        }
    }
    
    /**
     * Another subclass: also extends Animal.
     */
    public static class Cat extends Animal {
        public Cat(String name) {
            super(name);  // Initialize parent
        }
        
        @Override
        public String speak() {
            return "Meow!";  // Cat-specific behavior
        }
    }
}
