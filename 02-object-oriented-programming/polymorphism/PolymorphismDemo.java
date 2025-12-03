package com.javalearning.oop;

/**
 * Demonstrates polymorphism: ability for objects to take multiple forms.
 * 
 * POLYMORPHISM TYPES:
 * 1. Compile-time (Static) Polymorphism: Method overloading
 *    - Multiple methods with same name, different parameters
 *    - Resolved at compile time (which method to call decided by compiler)
 * 
 * 2. Runtime (Dynamic) Polymorphism: Method overriding + upcasting
 *    - Subclass overrides parent method
 *    - Parent reference holds subclass object: Animal animal = new Dog()
 *    - Method call uses actual object type, not reference type
 *    - Resolved at runtime (JVM determines actual method based on object type)
 * 
 * UNDER THE HOOD - Virtual Method Invocation:
 * When you call animal.speak() where animal is Animal reference but holds Dog:
 * 1. Compiler sees: Animal reference can have speak() method
 * 2. Runtime: JVM looks at actual object (Dog instance)
 * 3. JVM calls Dog.speak(), not Animal.speak()
 * 
 * This requires:
 * - Virtual Method Table (vtable): mapping of methods in each class
 * - Type information stored in every object (class pointer)
 * - Slight performance overhead vs direct method call
 * 
 * WHY POLYMORPHISM MATTERS:
 * - Write code for parent type, works with all subtypes (flexibility)
 * - Collections of mixed types: List<Animal> can hold Dogs, Cats, etc.
 * - Extension without modification: add new animal type without changing existing code
 * - Real-world modeling: treat specific objects through general interface
 */
public class PolymorphismDemo {
    
    public static void main(String[] args) {
        demonstrateRuntimePolymorphism();
        demonstrateCompileTimePolymorphism();
        demonstratePolymorphicCollections();
    }
    
    /**
     * Runtime polymorphism in action: same reference type, different actual types.
     */
    private static void demonstrateRuntimePolymorphism() {
        System.out.println("=== RUNTIME POLYMORPHISM ===");
        System.out.println("Using parent class references to hold different subclass objects:");
        
        // Reference type is Animal, but actual object is Dog
        Animal animal1 = new Dog("Buddy");
        // Reference type is Animal, but actual object is Cat
        Animal animal2 = new Cat("Whiskers");
        // Reference type is Animal, actual object is Cow
        Animal animal3 = new Cow("Bessie");
        
        // Same method call, different behavior based on actual object type
        System.out.println(animal1.speak());  // Calls Dog.speak() -> "Woof!"
        System.out.println(animal2.speak());  // Calls Cat.speak() -> "Meow!"
        System.out.println(animal3.speak());  // Calls Cow.speak() -> "Moo!"
        
        System.out.println("\nWHY THIS IS POWERFUL:");
        System.out.println("We don't need to know actual type at compile time");
        System.out.println("Write code once: animal.speak()");
        System.out.println("Works with any Animal subclass, even ones added later");
        System.out.println();
    }
    
    /**
     * Compile-time polymorphism: method overloading.
     */
    private static void demonstrateCompileTimePolymorphism() {
        System.out.println("=== COMPILE-TIME POLYMORPHISM (Overloading) ===");
        System.out.println("Different method signatures, same method name");
        
        // Compiler determines which makeSound to call based on parameter type
        makeSound("Dog");      // Calls makeSound(String)
        makeSound(new Dog("Max")); // Calls makeSound(Animal)
        
        System.out.println();
    }
    
    /**
     * Practical use of polymorphism: collections with mixed types.
     */
    private static void demonstratePolymorphicCollections() {
        System.out.println("=== POLYMORPHIC COLLECTIONS ===");
        System.out.println("Store different Animal subclasses in single collection:");
        
        // Single list holds different animal types through parent reference
        java.util.List<Animal> animals = new java.util.ArrayList<>();
        animals.add(new Dog("Rex"));
        animals.add(new Cat("Mittens"));
        animals.add(new Cow("Moo-rah"));
        animals.add(new Dog("Barkley"));
        
        System.out.println("\nIterating through mixed collection:");
        for (Animal animal : animals) {
            // Each object calls its own speak() method
            // This is polymorphism: same method call, different behavior
            System.out.println(animal.getInfo() + " says: " + animal.speak());
        }
        
        System.out.println();
    }
    
    // ========== OVERLOADED METHODS ==========
    
    /**
     * makeSound overload 1: takes String
     */
    private static void makeSound(String animalType) {
        System.out.println("makeSound(String): " + animalType + " makes a sound");
    }
    
    /**
     * makeSound overload 2: takes Animal
     * 
     * COMPILE-TIME POLYMORPHISM: Compiler chooses which overload based on parameter type
     * makeSound("Dog") -> calls first version (String parameter)
     * makeSound(dog) -> calls second version (Animal parameter)
     */
    private static void makeSound(Animal animal) {
        System.out.println("makeSound(Animal): " + animal.speak());
    }
    
    // ========== CLASS HIERARCHY ==========
    
    public static class Animal {
        protected String name;
        
        public Animal(String name) {
            this.name = name;
        }
        
        public String speak() {
            return "Some sound";
        }
        
        public String getInfo() {
            return this.getClass().getSimpleName() + ": " + name;
        }
    }
    
    public static class Dog extends Animal {
        public Dog(String name) {
            super(name);
        }
        
        @Override
        public String speak() {
            return "Woof!";
        }
    }
    
    public static class Cat extends Animal {
        public Cat(String name) {
            super(name);
        }
        
        @Override
        public String speak() {
            return "Meow!";
        }
    }
    
    public static class Cow extends Animal {
        public Cow(String name) {
            super(name);
        }
        
        @Override
        public String speak() {
            return "Moo!";
        }
    }
}
