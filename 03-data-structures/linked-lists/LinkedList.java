package com.javalearning.datastructures;

/**
 * Singly Linked List implementation.
 * 
 * CHARACTERISTICS:
 * - Linear sequence of nodes, each pointing to next
 * - Dynamic sizing: grows/shrinks as needed
 * - No random access (must traverse from head)
 * 
 * TIME COMPLEXITY:
 * - Access: O(n) - must traverse from head
 * - Search: O(n) - linear search
 * - Insert at head: O(1) - very fast
 * - Insert at position: O(n) - must find position
 * - Delete at head: O(1) - very fast
 * - Delete at position: O(n) - must find position
 * 
 * SPACE COMPLEXITY: O(n) for storage + O(n) for node pointers (overhead)
 * 
 * REAL WORLD: Used in:
 * - Symbol tables in compilers (fast insertion)
 * - Undo/Redo stacks with links
 * - Music playlist (next/previous pointers)
 * 
 * WHY NOT ALWAYS USED: Although insert is O(1), finding position is O(n)
 * So inserting at arbitrary position is still O(n)
 */
public class LinkedList<T> {
    private Node<T> head;
    private int size;
    
    public LinkedList() {
        head = null;
        size = 0;
    }
    
    /**
     * Add element at beginning: O(1)
     * This is much faster than ArrayList which requires shifting all elements
     */
    public void addFirst(T data) {
        head = new Node<>(data, head);
        size++;
    }
    
    /**
     * Add element at end: O(n)
     * Must traverse to find last node
     */
    public void addLast(T data) {
        if (head == null) {
            head = new Node<>(data, null);
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node<>(data, null);
        }
        size++;
    }
    
    /**
     * Remove first element: O(1)
     */
    public T removeFirst() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }
        T data = head.data;
        head = head.next;
        size--;
        return data;
    }
    
    /**
     * Get element at index: O(n)
     */
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }
    
    public int size() {
        return size;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Node class: represents single element in linked list.
     */
    private static class Node<T> {
        T data;
        Node<T> next;
        
        Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
    }
}
