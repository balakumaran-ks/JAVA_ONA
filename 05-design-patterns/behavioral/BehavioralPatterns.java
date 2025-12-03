package com.javalearning.designpatterns;

/**
 * BEHAVIORAL PATTERNS: Managing object behavior and communication.
 * 
 * OBSERVER PATTERN:
 * Problem: When one object changes state, multiple objects need to be notified
 * Solution: Observer pattern creates loose coupling between notifier and listeners
 * 
 * USES:
 * - Event handling systems
 * - MVC frameworks (model notifies views)
 * - Stock price updates (investors observing stock)
 * - Game events (player movement triggers multiple listeners)
 * 
 * STRATEGY PATTERN:
 * Problem: Multiple algorithms for same task, need to switch at runtime
 * Solution: Encapsulate each algorithm as separate strategy
 * 
 * USES:
 * - Payment methods (credit card, PayPal, crypto)
 * - Sorting algorithms (quicksort, mergesort, etc.)
 * - Routing algorithms
 * - Compression algorithms
 */
public class BehavioralPatterns {
    
    /**
     * OBSERVER PATTERN: Notify multiple listeners of state changes.
     * 
     * Components:
     * - Subject: maintains observers, notifies them
     * - Observer: interface for update method
     * - ConcreteObserver: implements observer interface
     */
    public static class StockPrice {
        private String symbol;
        private double price;
        private java.util.List<StockPriceObserver> observers = new java.util.ArrayList<>();
        
        public StockPrice(String symbol, double initialPrice) {
            this.symbol = symbol;
            this.price = initialPrice;
        }
        
        public void attach(StockPriceObserver observer) {
            observers.add(observer);
        }
        
        public void detach(StockPriceObserver observer) {
            observers.remove(observer);
        }
        
        /**
         * Notify all observers of price change.
         * 
         * Observers don't know about each other (loose coupling)
         */
        private void notifyObservers() {
            for (StockPriceObserver observer : observers) {
                observer.update(symbol, price);
            }
        }
        
        public void setPrice(double newPrice) {
            this.price = newPrice;
            notifyObservers();
        }
    }
    
    public interface StockPriceObserver {
        void update(String symbol, double price);
    }
    
    public static class Investor implements StockPriceObserver {
        private String name;
        
        public Investor(String name) {
            this.name = name;
        }
        
        @Override
        public void update(String symbol, double price) {
            System.out.println(name + " notified: " + symbol + " is now $" + price);
        }
    }
    
    public static class TradingBot implements StockPriceObserver {
        @Override
        public void update(String symbol, double price) {
            if (price > 100) {
                System.out.println("TradingBot: Sell signal for " + symbol + " at $" + price);
            } else {
                System.out.println("TradingBot: Buy signal for " + symbol + " at $" + price);
            }
        }
    }
    
    /**
     * STRATEGY PATTERN: Encapsulate interchangeable algorithms.
     * 
     * Components:
     * - Strategy: interface for different algorithms
     * - ConcreteStrategy: implements specific algorithm
     * - Context: uses strategy (doesn't know concrete type)
     */
    public interface PaymentStrategy {
        boolean pay(double amount);
    }
    
    public static class CreditCardPayment implements PaymentStrategy {
        private String cardNumber;
        
        public CreditCardPayment(String cardNumber) {
            this.cardNumber = cardNumber;
        }
        
        @Override
        public boolean pay(double amount) {
            System.out.println("Processing credit card payment: $" + amount + 
                             " on card " + cardNumber);
            return true;
        }
    }
    
    public static class PayPalPayment implements PaymentStrategy {
        private String email;
        
        public PayPalPayment(String email) {
            this.email = email;
        }
        
        @Override
        public boolean pay(double amount) {
            System.out.println("Processing PayPal payment: $" + amount + 
                             " to " + email);
            return true;
        }
    }
    
    /**
     * Context: uses strategy without knowing concrete type.
     */
    public static class ShoppingCart {
        private PaymentStrategy paymentStrategy;
        private double total;
        
        public void setPaymentStrategy(PaymentStrategy strategy) {
            this.paymentStrategy = strategy;
        }
        
        public void checkout(double amount) {
            if (paymentStrategy == null) {
                System.out.println("ERROR: Payment strategy not set");
                return;
            }
            
            if (paymentStrategy.pay(amount)) {
                System.out.println("Payment successful!");
                this.total += amount;
            } else {
                System.out.println("Payment failed!");
            }
        }
        
        public double getTotal() { return total; }
    }
    
    public static void main(String[] args) {
        System.out.println("===== BEHAVIORAL PATTERNS =====\n");
        
        // OBSERVER
        System.out.println("--- OBSERVER PATTERN ---");
        StockPrice apple = new StockPrice("AAPL", 150.00);
        
        Investor investor1 = new Investor("Alice");
        Investor investor2 = new Investor("Bob");
        TradingBot bot = new TradingBot();
        
        apple.attach(investor1);
        apple.attach(investor2);
        apple.attach(bot);
        
        System.out.println("Changing price to $155:");
        apple.setPrice(155.00);
        
        System.out.println("\nChanging price to $95:");
        apple.setPrice(95.00);
        
        System.out.println();
        
        // STRATEGY
        System.out.println("--- STRATEGY PATTERN ---");
        ShoppingCart cart = new ShoppingCart();
        
        System.out.println("Paying with credit card:");
        cart.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456"));
        cart.checkout(99.99);
        
        System.out.println("\nPaying with PayPal:");
        cart.setPaymentStrategy(new PayPalPayment("user@example.com"));
        cart.checkout(49.99);
    }
}
