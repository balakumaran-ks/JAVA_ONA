import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for object-oriented programming module.
 * Tests classes, inheritance, polymorphism, encapsulation, and abstraction.
 */
public class OOPTest {

    // Test classes for OOP concepts

    static class Animal {
        protected String name;
        public Animal(String name) { this.name = name; }
        public String speak() { return "Some sound"; }
        public String getName() { return name; }
    }

    static class Dog extends Animal {
        public Dog(String name) { super(name); }
        @Override
        public String speak() { return "Woof"; }
    }

    static class Cat extends Animal {
        public Cat(String name) { super(name); }
        @Override
        public String speak() { return "Meow"; }
    }

    static class Person {
        private String name;
        private int age;
        private double salary;

        public Person(String name, int age, double salary) {
            this.name = name;
            this.age = age;
            this.salary = salary;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public double getSalary() { return salary; }

        public void setSalary(double newSalary) {
            if (newSalary > 0) {
                this.salary = newSalary;
            }
        }
    }

    @Test
    public void testClassInstantiation() {
        Person person = new Person("John", 30, 50000);
        assertNotNull(person);
        assertEquals("John", person.getName());
        assertEquals(30, person.getAge());
        assertEquals(50000, person.getSalary(), 0.01);
    }

    @Test
    public void testEncapsulation() {
        Person person = new Person("Alice", 25, 60000);
        person.setSalary(70000);
        assertEquals(70000, person.getSalary(), 0.01);

        person.setSalary(-1000);  // Invalid, should not change
        assertEquals(70000, person.getSalary(), 0.01);
    }

    @Test
    public void testInheritance() {
        Animal dog = new Dog("Buddy");
        assertEquals("Buddy", dog.getName());
        assertNotNull(dog);
        assertTrue(dog instanceof Animal);
        assertTrue(dog instanceof Dog);
    }

    @Test
    public void testPolymorphism() {
        Animal dog = new Dog("Buddy");
        Animal cat = new Cat("Whiskers");

        assertEquals("Woof", dog.speak());
        assertEquals("Meow", cat.speak());
    }

    @Test
    public void testMethodOverriding() {
        Dog dog = new Dog("Rex");
        Cat cat = new Cat("Felix");

        assertEquals("Woof", dog.speak());
        assertEquals("Meow", cat.speak());
    }

    @Test
    public void testPolymorphicArray() {
        Animal[] animals = {
            new Dog("Buddy"),
            new Cat("Whiskers"),
            new Dog("Max")
        };

        assertEquals("Woof", animals[0].speak());
        assertEquals("Meow", animals[1].speak());
        assertEquals("Woof", animals[2].speak());
    }

    @Test
    public void testInstanceOf() {
        Animal dog = new Dog("Buddy");
        Animal cat = new Cat("Whiskers");

        assertTrue(dog instanceof Dog);
        assertFalse(dog instanceof Cat);
        assertTrue(cat instanceof Cat);
        assertFalse(cat instanceof Dog);
        assertTrue(dog instanceof Animal);
        assertTrue(cat instanceof Animal);
    }

    @Test
    public void testCasting() {
        Animal animal = new Dog("Buddy");
        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;
            assertEquals("Buddy", dog.getName());
            assertEquals("Woof", dog.speak());
        }
    }

    @Test
    public void testExceptionHandling() {
        assertThrows(NumberFormatException.class, () -> {
            Integer.parseInt("not a number");
        });
    }

    @Test
    public void testTryCatchFinally() {
        int result = 0;
        try {
            result = 10 / 2;
        } catch (ArithmeticException e) {
            result = -1;
        } finally {
            // Finally block always executes
        }
        assertEquals(5, result);
    }

    @Test
    public void testCustomException() {
        Exception ex = assertThrows(Exception.class, () -> {
            throw new Exception("Custom error message");
        });
        assertEquals("Custom error message", ex.getMessage());
    }

    @Test
    public void testThis() {
        Person person = new Person("Bob", 35, 55000);
        assertEquals("Bob", person.getName());
    }

    @Test
    public void testSuper() {
        Dog dog = new Dog("Buddy");
        assertTrue(dog instanceof Animal);
        assertEquals("Buddy", dog.getName());  // From parent class
    }
}
