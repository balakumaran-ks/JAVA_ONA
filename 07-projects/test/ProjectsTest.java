import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

/**
 * Test suite for projects module.
 * Integration and functional tests for all projects.
 */
public class ProjectsTest {

    // ========== CALCULATOR TESTS ==========

    static class SimpleCalculator {
        public double add(double a, double b) { return a + b; }
        public double subtract(double a, double b) { return a - b; }
        public double multiply(double a, double b) { return a * b; }
        public double divide(double a, double b) {
            if (b == 0) throw new IllegalArgumentException("Division by zero");
            return a / b;
        }
    }

    @Test
    public void testCalculatorAdd() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(5, calc.add(2, 3));
        assertEquals(0, calc.add(-5, 5));
    }

    @Test
    public void testCalculatorSubtract() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(1, calc.subtract(5, 4));
        assertEquals(-10, calc.subtract(0, 10));
    }

    @Test
    public void testCalculatorMultiply() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(12, calc.multiply(3, 4));
        assertEquals(-20, calc.multiply(-4, 5));
    }

    @Test
    public void testCalculatorDivide() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(2.5, calc.divide(5, 2), 0.01);
        assertEquals(1, calc.divide(10, 10));
    }

    @Test
    public void testCalculatorDivideByZero() {
        SimpleCalculator calc = new SimpleCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            calc.divide(5, 0);
        });
    }

    // ========== STUDENT MANAGEMENT SYSTEM TESTS ==========

    static class Student {
        private String id;
        private String name;
        private List<Double> grades;

        public Student(String id, String name) {
            this.id = id;
            this.name = name;
            this.grades = new ArrayList<>();
        }

        public void addGrade(double grade) {
            if (grade < 0 || grade > 100) {
                throw new IllegalArgumentException("Invalid grade");
            }
            grades.add(grade);
        }

        public double getAverageGrade() {
            if (grades.isEmpty()) return 0;
            return grades.stream().mapToDouble(Double::doubleValue).average().orElse(0);
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public List<Double> getGrades() { return grades; }
    }

    static class StudentManagementSystem {
        private Map<String, Student> students = new HashMap<>();

        public void addStudent(Student student) {
            students.put(student.getId(), student);
        }

        public Student getStudent(String id) {
            return students.get(id);
        }

        public boolean removeStudent(String id) {
            return students.remove(id) != null;
        }

        public int getTotalStudents() {
            return students.size();
        }

        public double getClassAverageGrade() {
            return students.values().stream()
                .mapToDouble(Student::getAverageGrade)
                .average()
                .orElse(0);
        }
    }

    @Test
    public void testStudentCreation() {
        Student student = new Student("S001", "John Doe");
        assertEquals("S001", student.getId());
        assertEquals("John Doe", student.getName());
    }

    @Test
    public void testStudentAddGrade() {
        Student student = new Student("S001", "Jane");
        student.addGrade(85);
        student.addGrade(90);
        assertEquals(2, student.getGrades().size());
    }

    @Test
    public void testStudentAverageGrade() {
        Student student = new Student("S001", "Bob");
        student.addGrade(80);
        student.addGrade(90);
        student.addGrade(100);
        assertEquals(90, student.getAverageGrade(), 0.01);
    }

    @Test
    public void testStudentInvalidGrade() {
        Student student = new Student("S001", "Alice");
        assertThrows(IllegalArgumentException.class, () -> {
            student.addGrade(105);  // Invalid
        });
    }

    @Test
    public void testSystemAddStudent() {
        StudentManagementSystem system = new StudentManagementSystem();
        Student student = new Student("S001", "John");
        system.addStudent(student);

        assertEquals(1, system.getTotalStudents());
        assertEquals("John", system.getStudent("S001").getName());
    }

    @Test
    public void testSystemRemoveStudent() {
        StudentManagementSystem system = new StudentManagementSystem();
        Student student = new Student("S001", "Jane");
        system.addStudent(student);
        system.removeStudent("S001");

        assertEquals(0, system.getTotalStudents());
    }

    @Test
    public void testSystemMultipleStudents() {
        StudentManagementSystem system = new StudentManagementSystem();
        Student s1 = new Student("S001", "Alice");
        Student s2 = new Student("S002", "Bob");
        Student s3 = new Student("S003", "Charlie");

        system.addStudent(s1);
        system.addStudent(s2);
        system.addStudent(s3);

        assertEquals(3, system.getTotalStudents());
    }

    @Test
    public void testSystemClassAverage() {
        StudentManagementSystem system = new StudentManagementSystem();
        Student s1 = new Student("S001", "Alice");
        s1.addGrade(80);
        s1.addGrade(90);

        Student s2 = new Student("S002", "Bob");
        s2.addGrade(100);

        system.addStudent(s1);
        system.addStudent(s2);

        assertEquals(90, system.getClassAverageGrade(), 0.01);
    }

    // ========== TASK SCHEDULER TESTS ==========

    static class Task {
        private String id;
        private String description;
        private String priority;  // LOW, MEDIUM, HIGH
        private boolean completed;

        public Task(String id, String description, String priority) {
            this.id = id;
            this.description = description;
            this.priority = priority;
            this.completed = false;
        }

        public String getId() { return id; }
        public String getDescription() { return description; }
        public String getPriority() { return priority; }
        public boolean isCompleted() { return completed; }
        public void complete() { completed = true; }
    }

    static class TaskScheduler {
        private List<Task> tasks = new ArrayList<>();

        public void addTask(Task task) {
            tasks.add(task);
        }

        public boolean completeTask(String id) {
            for (Task task : tasks) {
                if (task.getId().equals(id)) {
                    task.complete();
                    return true;
                }
            }
            return false;
        }

        public List<Task> getPendingTasks() {
            List<Task> pending = new ArrayList<>();
            for (Task task : tasks) {
                if (!task.isCompleted()) {
                    pending.add(task);
                }
            }
            return pending;
        }

        public List<Task> getTasksByPriority(String priority) {
            List<Task> result = new ArrayList<>();
            for (Task task : tasks) {
                if (task.getPriority().equals(priority)) {
                    result.add(task);
                }
            }
            return result;
        }

        public int getTotalTasks() { return tasks.size(); }
    }

    @Test
    public void testTaskCreation() {
        Task task = new Task("T001", "Buy groceries", "HIGH");
        assertEquals("T001", task.getId());
        assertEquals("Buy groceries", task.getDescription());
        assertEquals("HIGH", task.getPriority());
        assertFalse(task.isCompleted());
    }

    @Test
    public void testTaskComplete() {
        Task task = new Task("T001", "Write report", "MEDIUM");
        task.complete();
        assertTrue(task.isCompleted());
    }

    @Test
    public void testSchedulerAddTask() {
        TaskScheduler scheduler = new TaskScheduler();
        Task task = new Task("T001", "Meeting", "HIGH");
        scheduler.addTask(task);

        assertEquals(1, scheduler.getTotalTasks());
    }

    @Test
    public void testSchedulerCompleteTask() {
        TaskScheduler scheduler = new TaskScheduler();
        Task task = new Task("T001", "Meeting", "HIGH");
        scheduler.addTask(task);
        scheduler.completeTask("T001");

        assertEquals(0, scheduler.getPendingTasks().size());
    }

    @Test
    public void testSchedulerPendingTasks() {
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.addTask(new Task("T001", "Task1", "HIGH"));
        scheduler.addTask(new Task("T002", "Task2", "MEDIUM"));
        scheduler.addTask(new Task("T003", "Task3", "LOW"));

        scheduler.completeTask("T002");
        assertEquals(2, scheduler.getPendingTasks().size());
    }

    @Test
    public void testSchedulerGetByPriority() {
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.addTask(new Task("T001", "Urgent", "HIGH"));
        scheduler.addTask(new Task("T002", "Normal", "MEDIUM"));
        scheduler.addTask(new Task("T003", "Later", "LOW"));

        List<Task> highPriority = scheduler.getTasksByPriority("HIGH");
        assertEquals(1, highPriority.size());
        assertEquals("Urgent", highPriority.get(0).getDescription());
    }

    // ========== SOCIAL NETWORK TESTS ==========

    static class User {
        private String username;
        private Set<String> friends;
        private List<String> posts;

        public User(String username) {
            this.username = username;
            this.friends = new HashSet<>();
            this.posts = new ArrayList<>();
        }

        public void addFriend(String friendName) { friends.add(friendName); }
        public void removeFriend(String friendName) { friends.remove(friendName); }
        public void addPost(String post) { posts.add(post); }

        public String getUsername() { return username; }
        public int getFriendCount() { return friends.size(); }
        public int getPostCount() { return posts.size(); }
        public boolean isFriendOf(String name) { return friends.contains(name); }
    }

    @Test
    public void testUserCreation() {
        User user = new User("alice");
        assertEquals("alice", user.getUsername());
        assertEquals(0, user.getFriendCount());
    }

    @Test
    public void testUserAddFriend() {
        User user = new User("alice");
        user.addFriend("bob");
        assertEquals(1, user.getFriendCount());
        assertTrue(user.isFriendOf("bob"));
    }

    @Test
    public void testUserPostMessage() {
        User user = new User("alice");
        user.addPost("Hello world");
        user.addPost("Another post");
        assertEquals(2, user.getPostCount());
    }

    @Test
    public void testUserRemoveFriend() {
        User user = new User("alice");
        user.addFriend("bob");
        user.removeFriend("bob");
        assertEquals(0, user.getFriendCount());
    }

    // ========== ECOMMERCE ORDER SYSTEM TESTS ==========

    static class Product {
        private String id;
        private String name;
        private double price;
        private int stock;

        public Product(String id, String name, double price, int stock) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.stock = stock;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getStock() { return stock; }
        public void reduceStock(int quantity) { stock -= quantity; }
    }

    static class Order {
        private String id;
        private List<Product> items;
        private double total;

        public Order(String id) {
            this.id = id;
            this.items = new ArrayList<>();
            this.total = 0;
        }

        public void addProduct(Product product, int quantity) {
            items.add(product);
            total += product.getPrice() * quantity;
        }

        public String getId() { return id; }
        public int getItemCount() { return items.size(); }
        public double getTotal() { return total; }
    }

    @Test
    public void testProductCreation() {
        Product product = new Product("P001", "Laptop", 999.99, 10);
        assertEquals("P001", product.getId());
        assertEquals("Laptop", product.getName());
        assertEquals(999.99, product.getPrice(), 0.01);
        assertEquals(10, product.getStock());
    }

    @Test
    public void testProductReduceStock() {
        Product product = new Product("P001", "Mouse", 29.99, 100);
        product.reduceStock(5);
        assertEquals(95, product.getStock());
    }

    @Test
    public void testOrderCreation() {
        Order order = new Order("O001");
        assertEquals("O001", order.getId());
        assertEquals(0, order.getItemCount());
    }

    @Test
    public void testOrderAddProduct() {
        Order order = new Order("O001");
        Product product = new Product("P001", "Widget", 10.0, 100);
        order.addProduct(product, 2);

        assertEquals(1, order.getItemCount());
        assertEquals(20, order.getTotal(), 0.01);
    }

    @Test
    public void testOrderMultipleProducts() {
        Order order = new Order("O001");
        Product p1 = new Product("P001", "Item1", 10.0, 100);
        Product p2 = new Product("P002", "Item2", 20.0, 50);

        order.addProduct(p1, 2);
        order.addProduct(p2, 1);

        assertEquals(2, order.getItemCount());
        assertEquals(40, order.getTotal(), 0.01);
    }
}
