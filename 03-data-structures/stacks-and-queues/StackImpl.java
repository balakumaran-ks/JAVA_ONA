package com.javalearning.datastructures;

/**
 * Generic Stack implementation: Last-In-First-Out (LIFO) data structure.
 * 
 * CHARACTERISTICS:
 * - Last element added is first removed
 * - Real-world examples: browser back button, undo functionality, call stack
 * 
 * TIME COMPLEXITY:
 * - push(): O(1) amortized - add element to top
 * - pop(): O(1) - remove element from top
 * - peek(): O(1) - view top element
 * - isEmpty(): O(1) - check if empty
 * - search(): O(n) - find element by value
 * 
 * SPACE COMPLEXITY: O(n) - store n elements
 * 
 * UNDER THE HOOD: Often implemented with array + pointer to top
 * - Array gives O(1) random access
 * - Pointer tracks top position
 * - Expanding array as needed (doubling size) amortizes cost
 * 
 * USE CASES:
 * - Function call stack (JVM uses this internally)
 * - Browser history (back button)
 * - Expression evaluation (converting infix to postfix)
 * - Backtracking algorithms (DFS)
 */
public class StackImpl<T> {
    private static final int DEFAULT_CAPACITY = 10;
    private Object[] elements;
    private int size;
    
    public StackImpl() {
        elements = new Object[DEFAULT_CAPACITY];
        size = 0;
    }
    
    /**
     * Push element onto stack.
     * TIME: O(1) amortized
     */
    public void push(T element) {
        if (size == elements.length) {
            resize();  // Double capacity when full
        }
        elements[size++] = element;
    }
    
    /**
     * Pop element from stack.
     * TIME: O(1)
     * THROWS: IllegalStateException if empty
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        @SuppressWarnings("unchecked")
        T element = (T) elements[--size];
        elements[size] = null;  // Help garbage collector
        return element;
    }
    
    /**
     * View top element without removing.
     * TIME: O(1)
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        @SuppressWarnings("unchecked")
        T element = (T) elements[size - 1];
        return element;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public int size() {
        return size;
    }
    
    private void resize() {
        Object[] newElements = new Object[elements.length * 2];
        System.arraycopy(elements, 0, newElements, 0, size);
        elements = newElements;
    }
}
