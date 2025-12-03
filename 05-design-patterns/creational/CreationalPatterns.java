package com.javalearning.designpatterns;

/**
 * CREATIONAL PATTERNS: Creating objects in flexible, reusable ways.
 * 
 * SINGLETON PATTERN:
 * Problem: Some classes should have only one instance (database connection, logger)
 * Solution: Control instantiation and provide global access point
 * 
 * USES:
 * - Database connection pools
 * - Logger instances
 * - Cache managers
 * - Spring ApplicationContext
 * 
 * THREAD SAFETY: Important consideration for multi-threaded applications
 * Multiple approaches with different performance characteristics
 */
public class CreationalPatterns {
    
    /**
     * SINGLETON: Eager initialization (thread-safe by class loading).
     * 
     * WHEN TO USE: When singleton is likely needed
     * PROS: Thread-safe, simple
     * CONS: Instantiated even if never used (wastes memory)
     */
    public static class DatabaseConnection {
        // Static final ensures single instance loaded at class load time
        private static final DatabaseConnection INSTANCE = new DatabaseConnection();
        
        private String connectionString;
        
        private DatabaseConnection() {
            // Private constructor prevents instantiation
            System.out.println("DatabaseConnection singleton created");
            this.connectionString = "Connected to database";
        }
        
        public static DatabaseConnection getInstance() {
            return INSTANCE;
        }
        
        public void executeQuery(String query) {
            System.out.println("Executing: " + query);
        }
    }
    
    /**
     * SINGLETON: Lazy initialization (Bill Pugh solution).
     * 
     * WHEN TO USE: When singleton might not be used, or initialization is expensive
     * PROS: Thread-safe, lazy-loaded, efficient
     * CONS: Slightly more complex
     * 
     * Uses static inner class loaded only when getInstance() called first time
     */
    public static class Logger {
        private static class SingletonHelper {
            private static final Logger INSTANCE = new Logger();
        }
        
        private Logger() {
            System.out.println("Logger singleton created");
        }
        
        public static Logger getInstance() {
            return SingletonHelper.INSTANCE;
        }
        
        public void log(String message) {
            System.out.println("[LOG] " + message);
        }
    }
    
    /**
     * FACTORY PATTERN: Create objects without specifying exact classes.
     * 
     * Problem: Client shouldn't depend on concrete classes
     * Solution: Use factory to create objects based on parameters
     * 
     * Benefits:
     * - Client doesn't know concrete types
     * - Easy to add new types
     * - Centralized creation logic
     */
    public static class ShapeFactory {
        
        public interface Shape {
            void draw();
        }
        
        public static class Circle implements Shape {
            @Override
            public void draw() {
                System.out.println("Drawing circle...");
            }
        }
        
        public static class Rectangle implements Shape {
            @Override
            public void draw() {
                System.out.println("Drawing rectangle...");
            }
        }
        
        /**
         * Factory method: creates appropriate shape based on type.
         */
        public static Shape createShape(String type) {
            switch (type.toLowerCase()) {
                case "circle":
                    return new Circle();
                case "rectangle":
                    return new Rectangle();
                default:
                    throw new IllegalArgumentException("Unknown shape: " + type);
            }
        }
    }
    
    /**
     * BUILDER PATTERN: Create complex objects step by step.
     * 
     * Problem: Object has many optional parameters
     * Solution: Builder provides fluent interface for construction
     * 
     * Benefits:
     * - Readable code
     * - Immutable objects
     * - Optional parameters without constructor overloading
     */
    public static class HouseBuilder {
        
        public static class House {
            private String walls;
            private String roof;
            private String door;
            private String windows;
            
            private House(Builder builder) {
                this.walls = builder.walls;
                this.roof = builder.roof;
                this.door = builder.door;
                this.windows = builder.windows;
            }
            
            @Override
            public String toString() {
                return String.format("House[walls=%s, roof=%s, door=%s, windows=%s]",
                    walls, roof, door, windows);
            }
        }
        
        public static class Builder {
            private String walls = "brick";     // Default
            private String roof = "tile";       // Default
            private String door = "wood";       // Default
            private String windows = "glass";   // Default
            
            public Builder setWalls(String walls) {
                this.walls = walls;
                return this;
            }
            
            public Builder setRoof(String roof) {
                this.roof = roof;
                return this;
            }
            
            public Builder setDoor(String door) {
                this.door = door;
                return this;
            }
            
            public Builder setWindows(String windows) {
                this.windows = windows;
                return this;
            }
            
            public House build() {
                return new House(this);
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("===== CREATIONAL PATTERNS =====\n");
        
        // SINGLETON
        System.out.println("--- SINGLETON ---");
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        System.out.println("db1 == db2: " + (db1 == db2));  // true - same instance
        db1.executeQuery("SELECT * FROM users");
        
        System.out.println();
        
        // FACTORY
        System.out.println("--- FACTORY ---");
        ShapeFactory.Shape shape1 = ShapeFactory.createShape("circle");
        ShapeFactory.Shape shape2 = ShapeFactory.createShape("rectangle");
        shape1.draw();
        shape2.draw();
        
        System.out.println();
        
        // BUILDER
        System.out.println("--- BUILDER ---");
        HouseBuilder.House house = new HouseBuilder.Builder()
            .setWalls("stone")
            .setRoof("shingles")
            .setDoor("oak")
            .build();
        System.out.println(house);
    }
}
