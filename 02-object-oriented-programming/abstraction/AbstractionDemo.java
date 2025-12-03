package com.javalearning.oop;

/**
 * Demonstrates abstraction: hiding complexity and showing only essential features.
 * 
 * ABSTRACTION MECHANISMS:
 * 1. Abstract classes: partially implemented templates (can have some concrete methods)
 * 2. Interfaces: fully abstract contracts (all methods were abstract, now some can be concrete)
 * 
 * ABSTRACT CLASS:
 * - Can have abstract methods (no implementation, subclass must implement)
 * - Can have concrete methods (implementation provided)
 * - Can have fields, constructors, static members
 * - Cannot be instantiated directly
 * - Use 'extends' to inherit from abstract class
 * 
 * INTERFACE:
 * - All methods abstract by default (prior to Java 8)
 * - Java 8+: can have default and static methods with implementation
 * - Cannot have fields (only constants)
 * - Cannot have constructors
 * - Use 'implements' to inherit from interface
 * - Single class can implement multiple interfaces
 * 
 * UNDER THE HOOD - Interface Method Lookup:
 * When calling interface method on object:
 * 1. Check if concrete class implements interface
 * 2. Look for method in that class
 * 3. If not found, check parent classes
 * 4. If still not found, check interface hierarchy
 * 5. Use default method from interface if available
 * 
 * WHY ABSTRACTION MATTERS:
 * - Simplifies complex systems: users see interface, not implementation
 * - Enables extension: new implementations without breaking existing code
 * - Defines contracts: all implementations must follow interface
 * - Reduces coupling: depend on abstractions, not concrete classes
 */
public class AbstractionDemo {
    
    public static void main(String[] args) {
        demonstrateAbstractClass();
        demonstrateInterface();
        demonstrateInterfaceMultipleImplementation();
    }
    
    private static void demonstrateAbstractClass() {
        System.out.println("=== ABSTRACT CLASS ===");
        
        // Cannot instantiate: Shape shape = new Shape();  // COMPILE ERROR
        
        // Must use concrete subclass
        Shape circle = new Circle(5.0);
        Shape square = new Square(4.0);
        
        System.out.println("Circle area: " + circle.getArea());      // Calls Circle.getArea()
        System.out.println("Square area: " + square.getArea());      // Calls Square.getArea()
        
        System.out.println("\nCalling concrete method from abstract class:");
        System.out.println("Circle info: " + circle.getInfo());      // Uses Shape.getInfo()
        
        System.out.println();
    }
    
    private static void demonstrateInterface() {
        System.out.println("=== INTERFACE ===");
        
        // Drawable interface defines contract: anything drawable must have draw() method
        Drawable circle = new Circle(5.0);
        Drawable rectangle = new Rectangle(4.0, 6.0);
        
        circle.draw();      // Calls Circle.draw()
        rectangle.draw();   // Calls Rectangle.draw()
        
        System.out.println();
    }
    
    private static void demonstrateInterfaceMultipleImplementation() {
        System.out.println("=== INTERFACE MULTIPLE IMPLEMENTATION ===");
        
        Circle circle = new Circle(5.0);
        
        // Circle implements both Shape and Drawable interfaces
        // Can be used as either type
        if (circle instanceof Shape) {
            System.out.println("Circle is a Shape");
        }
        if (circle instanceof Drawable) {
            System.out.println("Circle is Drawable");
        }
        
        System.out.println();
    }
    
    // ========== ABSTRACT CLASS EXAMPLE ==========
    
    /**
     * Abstract class: partial template for shape calculations.
     * 
     * DESIGN:
     * - Abstract methods: subclasses must implement (getArea)
     * - Concrete methods: provided implementation (getInfo)
     * - Shared fields: radius/side stored in subclass
     * 
     * WHY ABSTRACT:
     * - Each shape calculates area differently (can't provide single implementation)
     * - But all shapes have common behavior (info display)
     */
    public static abstract class Shape {
        // Abstract method: no implementation
        // Subclass must provide concrete implementation
        public abstract double getArea();
        
        // Concrete method: implementation provided
        // All subclasses can use this without modification
        public String getInfo() {
            return "Shape with area: " + getArea();
        }
    }
    
    public static class Circle extends Shape {
        private double radius;
        
        public Circle(double radius) {
            this.radius = radius;
        }
        
        @Override
        public double getArea() {
            // Circle-specific calculation
            return Math.PI * radius * radius;
        }
    }
    
    public static class Square extends Shape {
        private double side;
        
        public Square(double side) {
            this.side = side;
        }
        
        @Override
        public double getArea() {
            // Square-specific calculation
            return side * side;
        }
    }
    
    // ========== INTERFACE EXAMPLE ==========
    
    /**
     * Interface: contract defining behavior.
     * 
     * DESIGN:
     * - Declares what implementers must do (have draw() method)
     * - No implementation details
     * - Allows different implementations to coexist
     * 
     * WHY INTERFACE:
     * - Different things can be drawable (shapes, buttons, images)
     * - Each implements draw() differently
     * - Code can work with any Drawable without knowing concrete type
     */
    public interface Drawable {
        void draw();
        
        // Java 8+: default methods can have implementation
        default void describe() {
            System.out.println("This is a drawable object");
        }
    }
    
    /**
     * Circle implements both Shape (abstract class) and Drawable (interface).
     * 
     * This demonstrates how Java allows single inheritance but multiple interface implementation.
     */
    public static class Circle extends Shape implements Drawable {
        private double radius;
        
        public Circle(double radius) {
            this.radius = radius;
        }
        
        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }
        
        @Override
        public void draw() {
            System.out.println("Drawing circle with radius: " + radius);
        }
    }
    
    public static class Rectangle extends Shape implements Drawable {
        private double width, height;
        
        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
        
        @Override
        public double getArea() {
            return width * height;
        }
        
        @Override
        public void draw() {
            System.out.println("Drawing rectangle: " + width + " x " + height);
        }
    }
}
