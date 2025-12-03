/**
 * STRUCTURAL DESIGN PATTERNS DEMONSTRATION
 * 
 * This module explores:
 * - Adapter pattern (make incompatible interfaces compatible)
 * - Decorator pattern (add behavior without modification)
 * - Facade pattern (simplify complex subsystems)
 * - Proxy pattern (control access to another object)
 * - Bridge pattern (decouple abstraction from implementation)
 * - Composite pattern (treat individual and composite uniformly)
 * 
 * KEY INSIGHT: Structural patterns organize relationships between objects
 * to create larger structures or add new functionality without modifying
 * existing code (Open-Closed Principle).
 */

import java.util.*;
import java.io.*;

public class StructuralPatternsDemo {
    
    // ========== PART 1: ADAPTER PATTERN ==========
    
    /**
     * Problem: You have legacy code that returns int[] but new system expects List<Integer>
     * 
     * Adapter solution: Create adapter that wraps incompatible interface
     * 
     * Real-world: USB-A to USB-C adapter makes incompatible cables work
     * 
     * When to use:
     * - Integrating with third-party libraries
     * - Refactoring old code to new interfaces
     * - Making incompatible interfaces work together
     */
    
    // Existing legacy interface (can't change)
    interface LegacyDataSource {
        int[] getData();
    }
    
    // New interface we want to use
    interface ModernDataSource {
        List<Integer> getValues();
    }
    
    // Legacy implementation
    static class OldDatabaseAPI implements LegacyDataSource {
        @Override
        public int[] getData() {
            return new int[]{1, 2, 3, 4, 5};
        }
    }
    
    // Adapter: Wraps legacy interface to look like modern interface
    static class DataSourceAdapter implements ModernDataSource {
        private LegacyDataSource legacy;
        
        public DataSourceAdapter(LegacyDataSource legacy) {
            this.legacy = legacy;
        }
        
        @Override
        public List<Integer> getValues() {
            int[] data = legacy.getData();
            List<Integer> list = new ArrayList<>();
            for (int value : data) {
                list.add(value);
            }
            return list;
        }
    }
    
    static void adapterDemo() {
        System.out.println("=== ADAPTER PATTERN ===");
        
        // Old API
        LegacyDataSource oldAPI = new OldDatabaseAPI();
        System.out.println("Legacy API returns: " + Arrays.toString(oldAPI.getData()));
        
        // New code expects modern interface
        ModernDataSource modern = new DataSourceAdapter(oldAPI);
        System.out.println("Adapted to List: " + modern.getValues());
        System.out.println("✓ Incompatible interfaces now work together");
    }
    
    // ========== PART 2: DECORATOR PATTERN ==========
    
    /**
     * Problem: Add behavior to objects dynamically without modifying original class
     * 
     * Decorator solution: Wrap object with decorator that adds behavior
     * 
     * Key insight: Decorator implements same interface as wrapped object
     * Can decorate a decorator → chain of responsibility
     * 
     * Advantages over inheritance:
     * - More flexible (can combine decorators at runtime)
     * - No class explosion (with inheritance: BaseClass, Bold, Italic, BoldItalic, BoldItalicUnderline...)
     * - Single Responsibility (each decorator has one job)
     * 
     * Real-world: Java IO - FileInputStream → BufferedInputStream → GZIPInputStream
     */
    
    interface Component {
        String render();
    }
    
    // Basic component
    static class TextField implements Component {
        private String text;
        
        public TextField(String text) {
            this.text = text;
        }
        
        @Override
        public String render() {
            return text;
        }
    }
    
    // Abstract decorator implements same interface
    abstract static class TextDecorator implements Component {
        protected Component component;
        
        public TextDecorator(Component component) {
            this.component = component;
        }
        
        @Override
        public String render() {
            return component.render();  // Delegate to wrapped component
        }
    }
    
    // Concrete decorators add specific behavior
    static class BoldDecorator extends TextDecorator {
        public BoldDecorator(Component component) {
            super(component);
        }
        
        @Override
        public String render() {
            return "<b>" + component.render() + "</b>";
        }
    }
    
    static class ItalicDecorator extends TextDecorator {
        public ItalicDecorator(Component component) {
            super(component);
        }
        
        @Override
        public String render() {
            return "<i>" + component.render() + "</i>";
        }
    }
    
    static class UnderlineDecorator extends TextDecorator {
        public UnderlineDecorator(Component component) {
            super(component);
        }
        
        @Override
        public String render() {
            return "<u>" + component.render() + "</u>";
        }
    }
    
    static void decoratorDemo() {
        System.out.println("\n=== DECORATOR PATTERN ===");
        
        Component text = new TextField("Hello");
        System.out.println("Plain:              " + text.render());
        
        // Chain decorators
        Component bold = new BoldDecorator(text);
        System.out.println("Bold:               " + bold.render());
        
        Component boldItalic = new ItalicDecorator(bold);
        System.out.println("Bold + Italic:      " + boldItalic.render());
        
        Component boldItalicUnderline = new UnderlineDecorator(boldItalic);
        System.out.println("Bold + Italic + Underline: " + boldItalicUnderline.render());
        
        System.out.println("\n✓ Decorators stacked at runtime");
        System.out.println("✓ Original TextField unmodified");
    }
    
    // ========== PART 3: FACADE PATTERN ==========
    
    /**
     * Problem: Complex subsystem with many classes and interactions
     * Client needs simple interface to use subsystem
     * 
     * Facade solution: Create simple interface that hides complexity
     * 
     * Benefits:
     * - Single entry point for complex subsystem
     * - Decouples clients from subsystem details
     * - Easier to use and understand
     * 
     * Real-world: Database connection - hides connection pooling, transactions, caching
     */
    
    // Complex subsystem - multiple classes doing different things
    static class DatabaseConnection {
        public void connect() {
            System.out.println("    [DB] Opening connection");
        }
        
        public void disconnect() {
            System.out.println("    [DB] Closing connection");
        }
    }
    
    static class QueryExecutor {
        public void executeQuery(String sql) {
            System.out.println("    [Query] Executing: " + sql);
        }
    }
    
    static class TransactionManager {
        public void beginTransaction() {
            System.out.println("    [TX] Begin transaction");
        }
        
        public void commit() {
            System.out.println("    [TX] Commit transaction");
        }
        
        public void rollback() {
            System.out.println("    [TX] Rollback transaction");
        }
    }
    
    static class CacheManager {
        public void cacheResult(String key, Object value) {
            System.out.println("    [Cache] Storing: " + key);
        }
        
        public void invalidateCache() {
            System.out.println("    [Cache] Invalidating cache");
        }
    }
    
    // Facade: Simple interface hiding complexity
    static class RepositoryFacade {
        private DatabaseConnection db;
        private QueryExecutor executor;
        private TransactionManager tx;
        private CacheManager cache;
        
        public RepositoryFacade() {
            this.db = new DatabaseConnection();
            this.executor = new QueryExecutor();
            this.tx = new TransactionManager();
            this.cache = new CacheManager();
        }
        
        // Simple method hides all complexity
        public void executeTransaction(String sql) {
            try {
                db.connect();
                tx.beginTransaction();
                executor.executeQuery(sql);
                cache.invalidateCache();
                tx.commit();
                db.disconnect();
            } catch (Exception e) {
                tx.rollback();
            }
        }
    }
    
    static void facadeDemo() {
        System.out.println("\n=== FACADE PATTERN ===");
        
        // Without facade: Client must coordinate multiple classes
        System.out.println("Without facade (manual coordination):");
        DatabaseConnection db = new DatabaseConnection();
        TransactionManager tx = new TransactionManager();
        QueryExecutor executor = new QueryExecutor();
        CacheManager cache = new CacheManager();
        
        db.connect();
        tx.beginTransaction();
        executor.executeQuery("SELECT * FROM users");
        cache.invalidateCache();
        tx.commit();
        db.disconnect();
        
        // With facade: Simple single call
        System.out.println("\nWith facade (simple interface):");
        RepositoryFacade repo = new RepositoryFacade();
        repo.executeTransaction("SELECT * FROM orders");
        
        System.out.println("\n✓ Facade hides complexity");
        System.out.println("✓ Client sees simple interface");
    }
    
    // ========== PART 4: PROXY PATTERN ==========
    
    /**
     * Problem: Control access to expensive or sensitive object
     * 
     * Proxy solution: Create placeholder that controls access
     * 
     * Use cases:
     * - Lazy initialization (create object only when needed)
     * - Access control (check permissions before accessing)
     * - Logging (log all access attempts)
     * - Caching (cache expensive operations)
     * 
     * Key: Proxy implements same interface as real object
     * Client doesn't know if working with proxy or real object
     */
    
    interface DataService {
        String fetchData(String id);
    }
    
    // Real service (expensive to create/use)
    static class RealDataService implements DataService {
        public RealDataService() {
            System.out.println("    [RealService] Expensive initialization");
            try { Thread.sleep(100); } catch (InterruptedException e) {}
        }
        
        @Override
        public String fetchData(String id) {
            System.out.println("    [RealService] Fetching data for: " + id);
            return "Data for " + id;
        }
    }
    
    // Proxy controls access to real service
    static class DataServiceProxy implements DataService {
        private RealDataService realService;  // Created lazily
        
        @Override
        public String fetchData(String id) {
            // Lazy initialization: create only when needed
            if (realService == null) {
                System.out.println("[Proxy] Creating real service on first use");
                realService = new RealDataService();
            }
            
            // Log access
            System.out.println("[Proxy] Logging access to ID: " + id);
            
            // Delegate to real service
            return realService.fetchData(id);
        }
    }
    
    static void proxyDemo() {
        System.out.println("\n=== PROXY PATTERN ===");
        
        DataService service = new DataServiceProxy();
        
        System.out.println("Creating proxy (doesn't create real service yet):");
        System.out.println("First call triggers initialization:");
        String data1 = service.fetchData("123");
        System.out.println("Result: " + data1);
        
        System.out.println("\nSecond call (real service already created):");
        String data2 = service.fetchData("456");
        System.out.println("Result: " + data2);
        
        System.out.println("\n✓ Proxy delays expensive initialization");
        System.out.println("✓ Proxy logs all access");
    }
    
    // ========== PART 5: COMPOSITE PATTERN ==========
    
    /**
     * Problem: Work with tree structure where both leaves and containers
     * need same interface
     * 
     * Composite solution: Single interface for both individual items
     * and containers of items
     * 
     * Real-world: File system - files and directories both support size()
     */
    
    interface FileSystemComponent {
        int getSize();
        void display(String indent);
    }
    
    // Leaf: Individual file
    static class File implements FileSystemComponent {
        String name;
        int size;
        
        public File(String name, int size) {
            this.name = name;
            this.size = size;
        }
        
        @Override
        public int getSize() {
            return size;
        }
        
        @Override
        public void display(String indent) {
            System.out.println(indent + "📄 " + name + " (" + size + " KB)");
        }
    }
    
    // Composite: Directory containing files and subdirectories
    static class Directory implements FileSystemComponent {
        String name;
        List<FileSystemComponent> children = new ArrayList<>();
        
        public Directory(String name) {
            this.name = name;
        }
        
        public void add(FileSystemComponent component) {
            children.add(component);
        }
        
        @Override
        public int getSize() {
            return children.stream().mapToInt(FileSystemComponent::getSize).sum();
        }
        
        @Override
        public void display(String indent) {
            System.out.println(indent + "📁 " + name + " (" + getSize() + " KB)");
            for (FileSystemComponent child : children) {
                child.display(indent + "  ");
            }
        }
    }
    
    static void compositeDemo() {
        System.out.println("\n=== COMPOSITE PATTERN ===");
        
        Directory root = new Directory("root");
        
        Directory documents = new Directory("Documents");
        documents.add(new File("resume.pdf", 50));
        documents.add(new File("letter.doc", 30));
        
        Directory photos = new Directory("Photos");
        photos.add(new File("vacation.jpg", 200));
        photos.add(new File("family.jpg", 150));
        
        root.add(documents);
        root.add(photos);
        root.add(new File("readme.txt", 10));
        
        System.out.println("File system structure:");
        root.display("");
        
        System.out.println("\nTotal size: " + root.getSize() + " KB");
        System.out.println("\n✓ Same interface for files and directories");
        System.out.println("✓ Client treats both uniformly");
    }
    
    // ========== PART 6: BRIDGE PATTERN ==========
    
    /**
     * Problem: Class hierarchy should vary in two independent dimensions
     * 
     * Example: Shape (Circle, Square) × Color (Red, Blue, Green)
     * Without bridge: 6 classes (CircleRed, CircleBlue, SquareRed, ...)
     * With bridge: 2 Shape + 3 Color classes = 5 total
     * 
     * Bridge solution: Separate shape from color (two hierarchies)
     */
    
    interface Color {
        String fill();
    }
    
    static class RedColor implements Color {
        @Override
        public String fill() {
            return "red";
        }
    }
    
    static class BlueColor implements Color {
        @Override
        public String fill() {
            return "blue";
        }
    }
    
    // Shape uses bridge to color
    abstract static class Shape {
        protected Color color;
        
        public Shape(Color color) {
            this.color = color;
        }
        
        abstract String draw();
    }
    
    static class Circle extends Shape {
        public Circle(Color color) {
            super(color);
        }
        
        @Override
        String draw() {
            return "Circle filled with " + color.fill();
        }
    }
    
    static class Square extends Shape {
        public Square(Color color) {
            super(color);
        }
        
        @Override
        String draw() {
            return "Square filled with " + color.fill();
        }
    }
    
    static void bridgeDemo() {
        System.out.println("\n=== BRIDGE PATTERN ===");
        
        Shape redCircle = new Circle(new RedColor());
        Shape blueSquare = new Square(new BlueColor());
        
        System.out.println(redCircle.draw());
        System.out.println(blueSquare.draw());
        
        System.out.println("\n✓ Shape and color vary independently");
        System.out.println("✓ Only 5 classes instead of 6+");
    }
    
    // ========== PART 7: PATTERN COMPARISON ==========
    
    static void patternComparison() {
        System.out.println("\n=== STRUCTURAL PATTERNS COMPARISON ===");
        
        System.out.println("\nAdapter:    Make incompatible interfaces compatible");
        System.out.println("Decorator:  Add behavior to objects dynamically");
        System.out.println("Facade:     Simplify complex subsystems");
        System.out.println("Proxy:      Control access to another object");
        System.out.println("Bridge:     Decouple abstraction from implementation");
        System.out.println("Composite:  Treat individuals and composites uniformly");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        adapterDemo();
        decoratorDemo();
        facadeDemo();
        proxyDemo();
        compositeDemo();
        bridgeDemo();
        patternComparison();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ Adapter: Integrate incompatible code");
        System.out.println("✓ Decorator: Chain behaviors at runtime");
        System.out.println("✓ Facade: Hide subsystem complexity");
        System.out.println("✓ Proxy: Control object access");
        System.out.println("✓ Bridge: Vary two dimensions independently");
        System.out.println("✓ Composite: Treat trees uniformly");
        System.out.println("=".repeat(60));
    }
}
