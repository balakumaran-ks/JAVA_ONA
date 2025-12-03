package com.javalearning.datastructures;

/**
 * Generic Queue implementation: First-In-First-Out (FIFO) data structure.
 * 
 * CHARACTERISTICS:
 * - First element added is first removed
 * - Real-world examples: customer service queues, task scheduling, BFS traversal
 * 
 * TIME COMPLEXITY:
 * - enqueue(): O(1) amortized - add to rear
 * - dequeue(): O(1) amortized - remove from front
 * - peek(): O(1) - view front element
 * - isEmpty(): O(1) - check if empty
 * 
 * SPACE COMPLEXITY: O(n) - store n elements
 * 
 * UNDER THE HOOD: Can implement with circular array
 * - Avoids shift operations when dequeuing
 * - Uses modulo arithmetic for wrap-around
 * - Much more efficient than linked list for this use case
 * 
 * USE CASES:
 * - Task scheduling (FIFO order)
 * - Breadth-First Search (BFS) traversal
 * - Load balancing (process requests in order)
 * - Print queue (process jobs in order)
 */
public class QueueImpl<T> {
    private static final int DEFAULT_CAPACITY = 10;
    private Object[] elements;
    private int front;
    private int rear;
    private int size;
    
    public QueueImpl() {
        elements = new Object[DEFAULT_CAPACITY];
        front = 0;
        rear = -1;
        size = 0;
    }
    
    /**
     * Add element to rear of queue.
     * TIME: O(1) amortized
     */
    public void enqueue(T element) {
        if (size == elements.length) {
            resize();
        }
        rear = (rear + 1) % elements.length;
        elements[rear] = element;
        size++;
    }
    
    /**
     * Remove and return front element.
     * TIME: O(1) amortized
     * THROWS: IllegalStateException if empty
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        @SuppressWarnings("unchecked")
        T element = (T) elements[front];
        elements[front] = null;  // Help garbage collector
        front = (front + 1) % elements.length;
        size--;
        return element;
    }
    
    /**
     * View front element without removing.
     * TIME: O(1)
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        @SuppressWarnings("unchecked")
        T element = (T) elements[front];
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
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(front + i) % elements.length];
        }
        elements = newElements;
        front = 0;
        rear = size - 1;
    }
}
