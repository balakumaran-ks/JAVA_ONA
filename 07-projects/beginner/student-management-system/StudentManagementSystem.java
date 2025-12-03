package com.javalearning.projects.beginner;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * BEGINNER PROJECT: Student Management System
 * 
 * PURPOSE: Practice OOP principles and collections (ArrayList)
 * 
 * CONCEPTS DEMONSTRATED:
 * - Classes and objects (Student class)
 * - Encapsulation (private fields, public methods)
 * - ArrayList (dynamic array for storing students)
 * - CRUD operations (Create, Read, Update, Delete)
 * - Loops and control flow
 * - Method design and separation of concerns
 * 
 * REQUIREMENTS:
 * ✓ Add new student records
 * ✓ View all students
 * ✓ Search for student by ID
 * ✓ Update student information
 * ✓ Delete student records
 * ✓ Input validation
 * 
 * LEARNING OUTCOMES:
 * - How ArrayList works (dynamic array, O(1) access, O(n) insertion/deletion)
 * - OOP design: when to create separate classes
 * - Data structure choice: why ArrayList for this use case
 * - Menu-driven application design
 * 
 * EXTENSIONS:
 * - Add grade tracking (list of grades per student)
 * - Calculate GPA
 * - Sort students by various criteria
 * - Save/load to file
 * - Search by name with partial matching
 */
public class StudentManagementSystem {
    
    private static List<Student> students = new ArrayList<>();
    private static int nextStudentId = 1000;  // Generate unique IDs
    
    public static void main(String[] args) {
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("Demonstrates: Classes, ArrayList, CRUD, Encapsulation\n");
        
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            displayMenu();
            System.out.print("Enter choice (1-6): ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1:
                        addStudent(scanner);
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        searchStudent(scanner);
                        break;
                    case 4:
                        updateStudent(scanner);
                        break;
                    case 5:
                        deleteStudent(scanner);
                        break;
                    case 6:
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("ERROR: Please enter 1-6\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Please enter a valid number\n");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Add new student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("6. Exit");
    }
    
    /**
     * CREATE: Add new student to system.
     * 
     * TIME: O(1) - ArrayList.add() is O(1) amortized
     * SPACE: O(1) additional per student
     */
    private static void addStudent(Scanner scanner) {
        System.out.println("\n===== ADD STUDENT =====");
        
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("Enter age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        
        System.out.print("Enter GPA (0.0-4.0): ");
        double gpa = Double.parseDouble(scanner.nextLine().trim());
        
        // Validation
        if (name.isEmpty() || age < 0 || gpa < 0.0 || gpa > 4.0) {
            System.out.println("ERROR: Invalid input");
            return;
        }
        
        // Create student with auto-generated ID
        Student student = new Student(nextStudentId++, name, age, gpa);
        students.add(student);
        
        System.out.println("SUCCESS: Student added with ID: " + student.getId());
    }
    
    /**
     * READ: View all students.
     * 
     * TIME: O(n) - must iterate through all students
     * WHY: We need to print all data
     */
    private static void viewAllStudents() {
        System.out.println("\n===== ALL STUDENTS =====");
        
        if (students.isEmpty()) {
            System.out.println("No students in system");
            return;
        }
        
        // Iterate through ArrayList
        // WHY ENHANCED FOR: Cleaner syntax than traditional for loop
        for (Student student : students) {
            System.out.println(student);
        }
    }
    
    /**
     * SEARCH: Find student by ID.
     * 
     * TIME: O(n) - linear search through list
     * COULD BE: O(1) with HashMap instead, but ArrayList sufficient for small datasets
     */
    private static void searchStudent(Scanner scanner) {
        System.out.println("\n===== SEARCH STUDENT =====");
        
        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        
        // Linear search: iterate until found or end of list
        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("Found: " + student);
                return;
            }
        }
        
        System.out.println("ERROR: Student not found");
    }
    
    /**
     * UPDATE: Modify existing student.
     * 
     * TIME: O(n) - must find student first
     */
    private static void updateStudent(Scanner scanner) {
        System.out.println("\n===== UPDATE STUDENT =====");
        
        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        
        // Find student
        Student student = null;
        for (Student s : students) {
            if (s.getId() == id) {
                student = s;
                break;
            }
        }
        
        if (student == null) {
            System.out.println("ERROR: Student not found");
            return;
        }
        
        System.out.print("Enter new name (current: " + student.getName() + "): ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            student.setName(name);
        }
        
        System.out.print("Enter new age (current: " + student.getAge() + "): ");
        String ageStr = scanner.nextLine().trim();
        if (!ageStr.isEmpty()) {
            student.setAge(Integer.parseInt(ageStr));
        }
        
        System.out.print("Enter new GPA (current: " + student.getGpa() + "): ");
        String gpaStr = scanner.nextLine().trim();
        if (!gpaStr.isEmpty()) {
            student.setGpa(Double.parseDouble(gpaStr));
        }
        
        System.out.println("SUCCESS: Student updated");
    }
    
    /**
     * DELETE: Remove student from system.
     * 
     * TIME: O(n) - ArrayList.remove() is O(n) because of shifting
     * WHY: Elements after removed position must shift left
     */
    private static void deleteStudent(Scanner scanner) {
        System.out.println("\n===== DELETE STUDENT =====");
        
        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        
        // Find and remove student
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);  // O(n) operation
                System.out.println("SUCCESS: Student deleted");
                return;
            }
        }
        
        System.out.println("ERROR: Student not found");
    }
    
    /**
     * Student class: represents single student record.
     * 
     * ENCAPSULATION:
     * - Private fields: only accessible through methods
     * - Getter/setter methods: controlled access
     * - Validation can be added in setters
     */
    public static class Student {
        private int id;
        private String name;
        private int age;
        private double gpa;
        
        public Student(int id, String name, int age, double gpa) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.gpa = gpa;
        }
        
        // Getters
        public int getId() { return id; }
        public String getName() { return name; }
        public int getAge() { return age; }
        public double getGpa() { return gpa; }
        
        // Setters
        public void setName(String name) { this.name = name; }
        public void setAge(int age) { this.age = age; }
        public void setGpa(double gpa) { this.gpa = gpa; }
        
        @Override
        public String toString() {
            return String.format("ID: %d | Name: %-15s | Age: %d | GPA: %.2f", 
                                id, name, age, gpa);
        }
    }
}
