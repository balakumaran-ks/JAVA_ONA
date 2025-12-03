package com.javalearning.projects.advanced;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * ADVANCED PROJECT: E-Commerce Order Processing System
 * 
 * PURPOSE: Integrate design patterns, algorithms, concurrency, and system design
 * 
 * CONCEPTS DEMONSTRATED:
 * - Design Patterns (Strategy, Factory, Observer, Builder)
 * - Concurrency (multi-threaded order processing)
 * - Data structures (PriorityQueue, HashMap, LinkedList)
 * - Algorithms (sorting, searching)
 * - Exception handling
 * - Encapsulation and SOLID principles
 * - Performance optimization
 * 
 * DESIGN PATTERNS USED:
 * 1. STRATEGY PATTERN: Different payment methods (Credit, PayPal, Crypto)
 *    Problem: Need to switch between payment algorithms
 *    Solution: Encapsulate each as interchangeable strategy
 * 
 * 2. FACTORY PATTERN: Creating products
 *    Problem: Don't want client knowing concrete product classes
 *    Solution: Factory creates appropriate product type
 * 
 * 3. OBSERVER PATTERN: Order notifications
 *    Problem: Need to notify multiple systems when order status changes
 *    Solution: Observer pattern decouples Order from notification systems
 * 
 * 4. BUILDER PATTERN: Complex Order creation
 *    Problem: Order has many optional fields
 *    Solution: Builder provides fluent interface for construction
 * 
 * CONCURRENCY:
 * - ExecutorService: Thread pool for processing orders
 * - Thread-safe collections: ConcurrentHashMap
 * - Future: async task handling
 * 
 * TIME COMPLEXITY:
 * - Add order: O(log n) if using PriorityQueue
 * - Process order: O(1) avg with HashMap
 * - Search order: O(n) linear, could optimize with indexing
 * - Calculate total: O(n) for all orders
 * 
 * REAL-WORLD APPLICATION: Amazon, eBay, Shopify order processing
 */
public class ECommerceOrderSystem {
    
    private OrderProcessor orderProcessor;
    private ProductCatalog productCatalog;
    private OrderRepository orderRepository;
    
    public ECommerceOrderSystem() {
        this.orderProcessor = new OrderProcessor();
        this.productCatalog = new ProductCatalog();
        this.orderRepository = new OrderRepository();
        initializeSystem();
    }
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("===== E-COMMERCE ORDER PROCESSING SYSTEM =====");
        System.out.println("Demonstrates: Design Patterns, Concurrency, Algorithms\n");
        
        ECommerceOrderSystem system = new ECommerceOrderSystem();
        system.runDemo();
    }
    
    private void initializeSystem() {
        // Add sample products
        productCatalog.addProduct("LAPTOP", new Product("LAPTOP", "Dell XPS", 1200.00));
        productCatalog.addProduct("MOUSE", new Product("MOUSE", "Logitech MX", 50.00));
        productCatalog.addProduct("KEYBOARD", new Product("KEYBOARD", "Mechanical RGB", 150.00));
    }
    
    private void runDemo() throws InterruptedException {
        System.out.println("--- Creating Orders ---");
        
        // Create orders using Builder pattern
        Order order1 = new Order.Builder("ORD001")
            .withCustomer("Alice")
            .addItem("LAPTOP", 1)
            .addItem("MOUSE", 2)
            .setPaymentStrategy(new CreditCardPayment())
            .setPriority(1)
            .build();
        
        Order order2 = new Order.Builder("ORD002")
            .withCustomer("Bob")
            .addItem("KEYBOARD", 1)
            .setPaymentStrategy(new PayPalPayment())
            .setPriority(2)
            .build();
        
        Order order3 = new Order.Builder("ORD003")
            .withCustomer("Charlie")
            .addItem("LAPTOP", 1)
            .setPaymentStrategy(new CryptoCurrencyPayment())
            .setPriority(1)
            .build();
        
        // Add observer to order1 (notifications when status changes)
        EmailNotifier emailNotifier = new EmailNotifier();
        SMSNotifier smsNotifier = new SMSNotifier();
        order1.addObserver(emailNotifier);
        order1.addObserver(smsNotifier);
        
        orderRepository.addOrder(order1);
        orderRepository.addOrder(order2);
        orderRepository.addOrder(order3);
        
        System.out.println("\n--- Processing Orders (Concurrent) ---");
        // Process orders using thread pool (concurrency)
        ExecutorService executor = Executors.newFixedThreadPool(2);
        
        List<Future<Order>> futures = new ArrayList<>();
        for (Order order : orderRepository.getAllOrders()) {
            futures.add(executor.submit(() -> orderProcessor.processOrder(order)));
        }
        
        // Wait for all orders to complete
        for (Future<Order> future : futures) {
            try {
                Order completedOrder = future.get(5, TimeUnit.SECONDS);
                System.out.println("✓ Completed: " + completedOrder.getId() + " - Total: $" + 
                    String.format("%.2f", completedOrder.calculateTotal()));
            } catch (TimeoutException e) {
                System.out.println("✗ Order processing timed out");
            }
        }
        
        executor.shutdown();
        
        System.out.println("\n--- System Statistics ---");
        displayStatistics();
    }
    
    private void displayStatistics() {
        System.out.println("Total orders: " + orderRepository.getTotalOrders());
        System.out.println("Revenue: $" + String.format("%.2f", orderRepository.calculateTotalRevenue()));
        
        // Sort orders by total (uses comparable)
        List<Order> sortedByRevenue = orderRepository.getAllOrders().stream()
            .sorted((o1, o2) -> Double.compare(o2.calculateTotal(), o1.calculateTotal()))
            .collect(Collectors.toList());
        
        System.out.println("\nTop orders:");
        sortedByRevenue.stream().limit(3).forEach(o ->
            System.out.println("  " + o.getId() + ": $" + String.format("%.2f", o.calculateTotal()))
        );
    }
    
    // ========== STRATEGY PATTERN: Payment Methods ==========
    
    /**
     * Strategy interface: defines payment algorithm interface.
     * 
     * WHY: Encapsulates different payment methods
     * Problem solved: Can easily add new payment methods without changing Order
     */
    interface PaymentStrategy {
        boolean process(double amount);
        String getPaymentMethod();
    }
    
    static class CreditCardPayment implements PaymentStrategy {
        @Override
        public boolean process(double amount) {
            System.out.println("  Processing credit card payment: $" + String.format("%.2f", amount));
            return Math.random() > 0.1;  // 90% success rate
        }
        
        @Override
        public String getPaymentMethod() {
            return "Credit Card";
        }
    }
    
    static class PayPalPayment implements PaymentStrategy {
        @Override
        public boolean process(double amount) {
            System.out.println("  Processing PayPal payment: $" + String.format("%.2f", amount));
            return Math.random() > 0.05;  // 95% success rate
        }
        
        @Override
        public String getPaymentMethod() {
            return "PayPal";
        }
    }
    
    static class CryptoCurrencyPayment implements PaymentStrategy {
        @Override
        public boolean process(double amount) {
            System.out.println("  Processing crypto payment: $" + String.format("%.2f", amount));
            return Math.random() > 0.2;  // 80% success rate
        }
        
        @Override
        public String getPaymentMethod() {
            return "Cryptocurrency";
        }
    }
    
    // ========== OBSERVER PATTERN: Notifications ==========
    
    /**
     * Observer interface: for objects wanting to be notified of order changes.
     */
    interface OrderObserver {
        void update(Order order, OrderStatus status);
    }
    
    static class EmailNotifier implements OrderObserver {
        @Override
        public void update(Order order, OrderStatus status) {
            System.out.println("  📧 Email sent to customer: Order " + order.getId() + 
                             " is now " + status);
        }
    }
    
    static class SMSNotifier implements OrderObserver {
        @Override
        public void update(Order order, OrderStatus status) {
            System.out.println("  📱 SMS sent: Order " + order.getId() + 
                             " status: " + status);
        }
    }
    
    // ========== ORDER PROCESSING ==========
    
    enum OrderStatus {
        PENDING, PROCESSING, PAID, SHIPPED, DELIVERED, CANCELLED
    }
    
    /**
     * Order: represents customer order using Builder pattern.
     */
    static class Order implements Comparable<Order> {
        private String id;
        private String customer;
        private List<OrderItem> items;
        private PaymentStrategy paymentStrategy;
        private OrderStatus status;
        private int priority;  // For priority queue
        private List<OrderObserver> observers;
        
        private Order(Builder builder) {
            this.id = builder.id;
            this.customer = builder.customer;
            this.items = builder.items;
            this.paymentStrategy = builder.paymentStrategy;
            this.priority = builder.priority;
            this.status = OrderStatus.PENDING;
            this.observers = new ArrayList<>();
        }
        
        /**
         * BUILDER PATTERN: Fluent interface for complex object creation.
         * 
         * Problem solved: Order has many optional fields
         * Solution: Builder provides readable construction
         */
        public static class Builder {
            private String id;
            private String customer;
            private List<OrderItem> items = new ArrayList<>();
            private PaymentStrategy paymentStrategy;
            private int priority = 5;  // Default: low priority
            
            public Builder(String id) {
                this.id = id;
            }
            
            public Builder withCustomer(String customer) {
                this.customer = customer;
                return this;
            }
            
            public Builder addItem(String productId, int quantity) {
                this.items.add(new OrderItem(productId, quantity));
                return this;
            }
            
            public Builder setPaymentStrategy(PaymentStrategy strategy) {
                this.paymentStrategy = strategy;
                return this;
            }
            
            public Builder setPriority(int priority) {
                this.priority = priority;
                return this;
            }
            
            public Order build() {
                if (id == null || customer == null || paymentStrategy == null) {
                    throw new IllegalArgumentException("Missing required fields");
                }
                return new Order(this);
            }
        }
        
        public void addObserver(OrderObserver observer) {
            observers.add(observer);
        }
        
        private void notifyObservers() {
            for (OrderObserver observer : observers) {
                observer.update(this, status);
            }
        }
        
        public void setStatus(OrderStatus newStatus) {
            this.status = newStatus;
            notifyObservers();
        }
        
        public double calculateTotal() {
            return items.stream()
                .mapToDouble(OrderItem::getTotal)
                .sum();
        }
        
        @Override
        public int compareTo(Order other) {
            return Integer.compare(this.priority, other.priority);
        }
        
        // Getters
        public String getId() { return id; }
        public String getCustomer() { return customer; }
        public OrderStatus getStatus() { return status; }
        public PaymentStrategy getPaymentStrategy() { return paymentStrategy; }
        public List<OrderItem> getItems() { return items; }
    }
    
    /**
     * OrderItem: represents single line item in order.
     */
    static class OrderItem {
        private String productId;
        private int quantity;
        private double price;  // Price at time of order
        
        public OrderItem(String productId, int quantity) {
            this.productId = productId;
            this.quantity = quantity;
            this.price = 0;
        }
        
        public void setPrice(double price) {
            this.price = price;
        }
        
        public double getTotal() {
            return price * quantity;
        }
        
        public String getProductId() { return productId; }
        public int getQuantity() { return quantity; }
    }
    
    // ========== FACTORY PATTERN: Product Creation ==========
    
    /**
     * ProductCatalog: manages product inventory.
     * 
     * Note: Could extend to ProductFactory pattern for different product types
     */
    static class ProductCatalog {
        private Map<String, Product> products = new HashMap<>();
        
        public void addProduct(String id, Product product) {
            products.put(id, product);
        }
        
        public Product getProduct(String id) {
            return products.get(id);
        }
    }
    
    static class Product {
        private String id;
        private String name;
        private double price;
        
        public Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }
        
        public String getId() { return id; }
        public String getName() { return name; }
        public double getPrice() { return price; }
    }
    
    // ========== ORDER PROCESSOR ==========
    
    /**
     * OrderProcessor: processes orders (can be called concurrently).
     * 
     * Uses: Strategy pattern for payments, Observer pattern for notifications
     */
    static class OrderProcessor {
        private ProductCatalog catalog = new ProductCatalog();
        
        public Order processOrder(Order order) throws InterruptedException {
            System.out.println("\n[Processing] Order " + order.getId() + " for " + order.getCustomer());
            
            order.setStatus(OrderStatus.PROCESSING);
            Thread.sleep(500);  // Simulate processing
            
            // Populate item prices (lookup in catalog)
            for (OrderItem item : order.getItems()) {
                Product product = catalog.getProduct(item.getProductId());
                if (product != null) {
                    item.setPrice(product.getPrice());
                }
            }
            
            // Process payment (Strategy pattern in action)
            double total = order.calculateTotal();
            if (order.getPaymentStrategy().process(total)) {
                order.setStatus(OrderStatus.PAID);
                order.setStatus(OrderStatus.SHIPPED);
                order.setStatus(OrderStatus.DELIVERED);
                return order;
            } else {
                order.setStatus(OrderStatus.CANCELLED);
                return order;
            }
        }
    }
    
    // ========== ORDER REPOSITORY ==========
    
    /**
     * OrderRepository: stores and retrieves orders.
     * 
     * Thread-safe using ConcurrentHashMap for concurrent access
     */
    static class OrderRepository {
        private Map<String, Order> orders = new ConcurrentHashMap<>();
        
        public void addOrder(Order order) {
            orders.put(order.getId(), order);
        }
        
        public Order getOrder(String id) {
            return orders.get(id);
        }
        
        public Collection<Order> getAllOrders() {
            return orders.values();
        }
        
        public int getTotalOrders() {
            return orders.size();
        }
        
        public double calculateTotalRevenue() {
            return orders.values().stream()
                .mapToDouble(Order::calculateTotal)
                .sum();
        }
    }
}
