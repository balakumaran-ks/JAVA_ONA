import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for design patterns module.
 * Tests creational, behavioral, and structural patterns.
 */
public class DesignPatternsTest {

    // ========== CREATIONAL PATTERNS ==========

    // Singleton Pattern
    static class DatabaseConnection {
        private static DatabaseConnection instance;
        private String connectionString;

        private DatabaseConnection() {
            this.connectionString = "localhost:5432";
        }

        public static DatabaseConnection getInstance() {
            if (instance == null) {
                instance = new DatabaseConnection();
            }
            return instance;
        }

        public String getConnectionString() {
            return connectionString;
        }
    }

    // Factory Pattern
    static abstract class Shape {
        abstract double getArea();
    }

    static class Circle extends Shape {
        double radius;
        public Circle(double r) { radius = r; }
        @Override
        public double getArea() { return Math.PI * radius * radius; }
    }

    static class Rectangle extends Shape {
        double width, height;
        public Rectangle(double w, double h) { width = w; height = h; }
        @Override
        public double getArea() { return width * height; }
    }

    static class ShapeFactory {
        public static Shape createShape(String type, double... params) {
            switch (type) {
                case "circle":
                    return new Circle(params[0]);
                case "rectangle":
                    return new Rectangle(params[0], params[1]);
                default:
                    return null;
            }
        }
    }

    // Builder Pattern
    static class User {
        private String name;
        private int age;
        private String email;
        private String phone;

        private User(Builder builder) {
            this.name = builder.name;
            this.age = builder.age;
            this.email = builder.email;
            this.phone = builder.phone;
        }

        public static class Builder {
            private String name;
            private int age;
            private String email;
            private String phone;

            public Builder withName(String name) { this.name = name; return this; }
            public Builder withAge(int age) { this.age = age; return this; }
            public Builder withEmail(String email) { this.email = email; return this; }
            public Builder withPhone(String phone) { this.phone = phone; return this; }
            public User build() { return new User(this); }
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public String getEmail() { return email; }
    }

    // ========== BEHAVIORAL PATTERNS ==========

    // Observer Pattern
    interface Observer {
        void update(String message);
    }

    static class Subject {
        private java.util.List<Observer> observers = new java.util.ArrayList<>();

        public void attach(Observer observer) {
            observers.add(observer);
        }

        public void detach(Observer observer) {
            observers.remove(observer);
        }

        public void notifyObservers(String message) {
            for (Observer observer : observers) {
                observer.update(message);
            }
        }
    }

    static class ConcreteObserver implements Observer {
        private String message;

        @Override
        public void update(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }

    // Strategy Pattern
    interface PaymentStrategy {
        boolean pay(double amount);
    }

    static class CreditCardPayment implements PaymentStrategy {
        @Override
        public boolean pay(double amount) {
            return amount > 0;
        }
    }

    static class CashPayment implements PaymentStrategy {
        @Override
        public boolean pay(double amount) {
            return amount > 0;
        }
    }

    static class PaymentProcessor {
        private PaymentStrategy strategy;

        public PaymentProcessor(PaymentStrategy strategy) {
            this.strategy = strategy;
        }

        public boolean processPayment(double amount) {
            return strategy.pay(amount);
        }
    }

    // ========== STRUCTURAL PATTERNS ==========

    // Adapter Pattern
    interface ModernInterface {
        void modernMethod();
    }

    static class LegacySystem {
        public void legacyMethod() {
            // Legacy implementation
        }
    }

    static class Adapter implements ModernInterface {
        private LegacySystem legacy;

        public Adapter(LegacySystem legacy) {
            this.legacy = legacy;
        }

        @Override
        public void modernMethod() {
            legacy.legacyMethod();
        }
    }

    // Decorator Pattern
    interface Component {
        String operation();
    }

    static class ConcreteComponent implements Component {
        @Override
        public String operation() {
            return "Base";
        }
    }

    static class Decorator implements Component {
        protected Component component;

        public Decorator(Component component) {
            this.component = component;
        }

        @Override
        public String operation() {
            return component.operation();
        }
    }

    static class ConcreteDecorator extends Decorator {
        public ConcreteDecorator(Component component) {
            super(component);
        }

        @Override
        public String operation() {
            return "Decorated(" + super.operation() + ")";
        }
    }

    // ========== SINGLETON TESTS ==========

    @Test
    public void testSingletonInstance() {
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        assertSame(db1, db2);  // Same instance
    }

    @Test
    public void testSingletonConnection() {
        DatabaseConnection db = DatabaseConnection.getInstance();
        assertEquals("localhost:5432", db.getConnectionString());
    }

    // ========== FACTORY TESTS ==========

    @Test
    public void testFactoryCircle() {
        Shape circle = ShapeFactory.createShape("circle", 5.0);
        assertNotNull(circle);
        assertEquals(78.54, circle.getArea(), 0.01);
    }

    @Test
    public void testFactoryRectangle() {
        Shape rectangle = ShapeFactory.createShape("rectangle", 4.0, 5.0);
        assertNotNull(rectangle);
        assertEquals(20.0, rectangle.getArea(), 0.01);
    }

    @Test
    public void testFactoryUnknown() {
        Shape shape = ShapeFactory.createShape("triangle");
        assertNull(shape);
    }

    // ========== BUILDER TESTS ==========

    @Test
    public void testBuilderComplete() {
        User user = new User.Builder()
            .withName("John")
            .withAge(30)
            .withEmail("john@example.com")
            .withPhone("555-1234")
            .build();

        assertEquals("John", user.getName());
        assertEquals(30, user.getAge());
        assertEquals("john@example.com", user.getEmail());
    }

    @Test
    public void testBuilderPartial() {
        User user = new User.Builder()
            .withName("Jane")
            .withAge(25)
            .build();

        assertEquals("Jane", user.getName());
        assertEquals(25, user.getAge());
        assertNull(user.getEmail());
    }

    // ========== OBSERVER TESTS ==========

    @Test
    public void testObserverNotification() {
        Subject subject = new Subject();
        ConcreteObserver observer1 = new ConcreteObserver();
        ConcreteObserver observer2 = new ConcreteObserver();

        subject.attach(observer1);
        subject.attach(observer2);

        subject.notifyObservers("Hello");

        assertEquals("Hello", observer1.getMessage());
        assertEquals("Hello", observer2.getMessage());
    }

    @Test
    public void testObserverDetach() {
        Subject subject = new Subject();
        ConcreteObserver observer = new ConcreteObserver();

        subject.attach(observer);
        subject.detach(observer);
        subject.notifyObservers("Message");

        assertNull(observer.getMessage());  // Not updated
    }

    // ========== STRATEGY TESTS ==========

    @Test
    public void testStrategyCreditCard() {
        PaymentStrategy strategy = new CreditCardPayment();
        PaymentProcessor processor = new PaymentProcessor(strategy);
        assertTrue(processor.processPayment(100.0));
    }

    @Test
    public void testStrategyCash() {
        PaymentStrategy strategy = new CashPayment();
        PaymentProcessor processor = new PaymentProcessor(strategy);
        assertTrue(processor.processPayment(50.0));
    }

    @Test
    public void testStrategyInvalidAmount() {
        PaymentStrategy strategy = new CreditCardPayment();
        PaymentProcessor processor = new PaymentProcessor(strategy);
        assertFalse(processor.processPayment(-50.0));
    }

    // ========== ADAPTER TESTS ==========

    @Test
    public void testAdapter() {
        LegacySystem legacy = new LegacySystem();
        ModernInterface modern = new Adapter(legacy);
        assertNotNull(modern);
        modern.modernMethod();  // Should not throw
    }

    // ========== DECORATOR TESTS ==========

    @Test
    public void testDecoratorBasic() {
        Component component = new ConcreteComponent();
        assertEquals("Base", component.operation());
    }

    @Test
    public void testDecoratorDecorated() {
        Component component = new ConcreteComponent();
        Component decorated = new ConcreteDecorator(component);
        assertEquals("Decorated(Base)", decorated.operation());
    }

    @Test
    public void testDecoratorMultiple() {
        Component component = new ConcreteComponent();
        Component decorated1 = new ConcreteDecorator(component);
        Component decorated2 = new ConcreteDecorator(decorated1);
        assertEquals("Decorated(Decorated(Base))", decorated2.operation());
    }

    // ========== PATTERN COMPARISON TESTS ==========

    @Test
    public void testCreationalPatternPurpose() {
        // Test that creational patterns handle object creation
        Shape shape1 = ShapeFactory.createShape("circle", 5.0);
        Shape shape2 = ShapeFactory.createShape("rectangle", 4.0, 5.0);

        assertNotNull(shape1);
        assertNotNull(shape2);
        assertNotEquals(shape1.getClass(), shape2.getClass());
    }

    @Test
    public void testStructuralPatternComposition() {
        // Test that structural patterns use composition
        Component base = new ConcreteComponent();
        Component decorated = new ConcreteDecorator(base);

        assertTrue(decorated instanceof Decorator);
        assertTrue(decorated instanceof Component);
    }
}
