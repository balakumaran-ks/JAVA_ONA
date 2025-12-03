package com.javalearning.projects.intermediate;

import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Scanner;

/**
 * INTERMEDIATE PROJECT: Task Scheduler with Priority Queue
 * 
 * PURPOSE: Apply data structures and algorithms to solve real problems
 * Integrates: PriorityQueue, Comparators, sorting, time complexity analysis
 * 
 * CONCEPTS DEMONSTRATED:
 * - PriorityQueue (heap-based data structure)
 * - Custom Comparators (define sorting logic)
 * - Sorting algorithms (heap sort under the hood)
 * - Data structure choice based on operations needed
 * - Real-world application pattern
 * 
 * TIME COMPLEXITY ANALYSIS:
 * - Add task: O(log n) - heap insertion
 * - Execute (poll): O(log n) - heap removal
 * - View all: O(n log n) - must sort copy
 * - Compare ArrayList: O(n log n) for initial sort, but O(n) for each execution
 * 
 * WHY PRIORITY QUEUE:
 * - Efficient for repeated access to highest priority item
 * - Automatic sorting based on priority
 * - Better than sorting ArrayList each time (O(n) vs O(n log n))
 * 
 * REAL-WORLD USE:
 * - Operating system task scheduling
 * - Dijkstra's algorithm (shortest path)
 * - Huffman coding (compression)
 * - Load balancing (highest priority jobs first)
 */
public class TaskScheduler {
    
    // PriorityQueue: automatically keeps highest priority task at front
    // WHY HEAP: O(log n) insertion/removal, O(1) access to min/max
    private PriorityQueue<Task> taskQueue;
    
    public TaskScheduler() {
        // Custom comparator: lower priority number = higher priority (execute first)
        // COMPARATOR: Defines how tasks are ordered in queue
        taskQueue = new PriorityQueue<>(Comparator.comparingInt(Task::getPriority));
    }
    
    public static void main(String[] args) {
        System.out.println("===== TASK SCHEDULER =====");
        System.out.println("Demonstrates: PriorityQueue, Comparators, Heap, Time Complexity\n");
        
        TaskScheduler scheduler = new TaskScheduler();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            displayMenu();
            System.out.print("Enter choice (1-5): ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1:
                        addTask(scanner, scheduler);
                        break;
                    case 2:
                        executeNextTask(scheduler);
                        break;
                    case 3:
                        viewAllTasks(scheduler);
                        break;
                    case 4:
                        scheduler.displayStats();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("ERROR: Please enter 1-5\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Invalid input\n");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Add task");
        System.out.println("2. Execute next task (highest priority)");
        System.out.println("3. View all pending tasks");
        System.out.println("4. Display statistics");
        System.out.println("5. Exit");
    }
    
    /**
     * Add task to scheduler.
     * 
     * TIME: O(log n) - heap insertion
     * WHY: PriorityQueue maintains heap property after insertion
     * 
     * COMPARATOR: Defines priority order
     * Priority 1 = highest priority (execute first)
     * Priority 5 = lowest priority (execute last)
     */
    private static void addTask(Scanner scanner, TaskScheduler scheduler) {
        System.out.println("\n===== ADD TASK =====");
        
        System.out.print("Enter task name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Enter priority (1-5, where 1 is highest): ");
        int priority = Integer.parseInt(scanner.nextLine().trim());
        
        System.out.print("Enter estimated duration (minutes): ");
        int duration = Integer.parseInt(scanner.nextLine().trim());
        
        // Validation
        if (name.isEmpty() || priority < 1 || priority > 5 || duration <= 0) {
            System.out.println("ERROR: Invalid input");
            return;
        }
        
        scheduler.addTask(new Task(name, priority, duration));
        System.out.println("SUCCESS: Task added to scheduler");
    }
    
    /**
     * Execute next task (highest priority).
     * 
     * TIME: O(log n) - heap removal
     */
    private static void executeNextTask(TaskScheduler scheduler) {
        Task nextTask = scheduler.getNextTask();
        if (nextTask != null) {
            System.out.println("\n===== EXECUTING TASK =====");
            nextTask.execute();
        } else {
            System.out.println("No tasks to execute");
        }
    }
    
    /**
     * View all tasks in queue.
     * 
     * TIME: O(n log n) - must copy and sort
     * WHY: Can't iterate PriorityQueue directly (would disrupt heap)
     */
    private static void viewAllTasks(TaskScheduler scheduler) {
        System.out.println("\n===== PENDING TASKS =====");
        scheduler.displayAllTasks();
    }
    
    /**
     * Add task to priority queue.
     */
    public void addTask(Task task) {
        taskQueue.add(task);
    }
    
    /**
     * Get and execute next highest priority task.
     */
    public Task getNextTask() {
        if (taskQueue.isEmpty()) {
            System.out.println("No tasks pending");
            return null;
        }
        return taskQueue.poll();  // O(log n)
    }
    
    /**
     * View all tasks (copy and sort to preserve queue).
     */
    public void displayAllTasks() {
        if (taskQueue.isEmpty()) {
            System.out.println("No tasks pending");
            return;
        }
        
        // Create copy to avoid disrupting heap
        PriorityQueue<Task> temp = new PriorityQueue<>(taskQueue);
        int count = 1;
        while (!temp.isEmpty()) {
            Task task = temp.poll();
            System.out.println(count++ + ". " + task);
        }
    }
    
    /**
     * Display queue statistics.
     */
    public void displayStats() {
        System.out.println("\n===== STATISTICS =====");
        System.out.println("Total pending tasks: " + taskQueue.size());
        
        if (!taskQueue.isEmpty()) {
            System.out.println("Next task: " + taskQueue.peek().getName());
            int totalDuration = 0;
            for (Task task : taskQueue) {
                totalDuration += task.getDuration();
            }
            System.out.println("Estimated total time: " + totalDuration + " minutes");
        }
    }
    
    /**
     * Task class: represents scheduled work.
     * 
     * WHY COMPARABLE: PriorityQueue needs way to compare tasks
     * Priority field determines ordering
     */
    public static class Task implements Comparable<Task> {
        private String name;
        private int priority;  // 1 = highest, 5 = lowest
        private int duration;
        private long addedTime;
        private boolean completed;
        
        public Task(String name, int priority, int duration) {
            this.name = name;
            this.priority = priority;
            this.duration = duration;
            this.addedTime = System.currentTimeMillis();
            this.completed = false;
        }
        
        /**
         * Compare tasks by priority.
         * 
         * WHY: Comparator in PriorityQueue calls this to order tasks
         * Returns: negative if this < other (higher priority)
         *          positive if this > other (lower priority)
         */
        @Override
        public int compareTo(Task other) {
            // Compare by priority first (lower number = higher priority)
            if (this.priority != other.priority) {
                return Integer.compare(this.priority, other.priority);
            }
            // If same priority, use FIFO (earlier added goes first)
            return Long.compare(this.addedTime, other.addedTime);
        }
        
        public void execute() {
            this.completed = true;
            System.out.println("Executing: " + name);
            System.out.println("Priority: " + priority + "/5");
            System.out.println("Duration: " + duration + " minutes");
            System.out.println("Status: COMPLETED");
        }
        
        public String getName() { return name; }
        public int getPriority() { return priority; }
        public int getDuration() { return duration; }
        
        @Override
        public String toString() {
            return String.format("[P%d] %s (%d min)", priority, name, duration);
        }
    }
}
