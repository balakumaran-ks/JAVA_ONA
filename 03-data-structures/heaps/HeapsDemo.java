/**
 * HEAPS DEMONSTRATION
 * 
 * This module explores:
 * - Min-heap and max-heap properties
 * - Heap structure (complete binary tree)
 * - Heapify operations (bubble up/down)
 * - Heap sort algorithm
 * - Priority queue applications
 * 
 * KEY INSIGHT: Heaps enable O(log n) insertion/deletion while
 * maintaining order, and heap sort provides O(n log n) in-place sorting
 */

import java.util.*;

public class HeapsDemo {
    
    // ========== PART 1: MIN-HEAP IMPLEMENTATION ==========
    
    /**
     * Min-Heap: Parent <= Children
     * 
     * Structure (for array-based heap with n elements):
     *   - Parent of element at index i: (i-1) / 2
     *   - Left child of i: 2*i + 1
     *   - Right child of i: 2*i + 2
     * 
     * Example of min-heap [1, 3, 2, 7, 4, 5, 6]:
     *        1          <- Smallest at root
     *       / \
     *      3   2
     *     / \ / \
     *    7  4 5  6
     * 
     * Operations:
     * - Insert: O(log n) - add at end, bubble up
     * - Delete min: O(log n) - remove root, move last to root, bubble down
     * - Get min: O(1) - always at root
     */
    static class MinHeap<T extends Comparable<T>> {
        private List<T> heap;
        
        public MinHeap() {
            this.heap = new ArrayList<>();
        }
        
        /**
         * Add element to heap
         * Time: O(log n)
         * 
         * Algorithm:
         * 1. Add to end of array (maintains complete binary tree property)
         * 2. Bubble up: compare with parent, swap if smaller
         */
        public void insert(T value) {
            heap.add(value);
            bubbleUp(heap.size() - 1);
        }
        
        /**
         * Move element up to restore heap property
         * 
         * Example: Insert 1 into [3, 7, 5, 2, 4]
         * [3, 7, 5, 2, 4, 1]  <- Added at index 5
         *    parent is at (5-1)/2 = 2, value at 2 is 5
         * 5 > 1, so swap:
         * [3, 7, 1, 2, 4, 5]  <- Swapped
         *    now at index 2, parent is (2-1)/2 = 0, value is 3
         * 3 > 1, so swap:
         * [1, 7, 3, 2, 4, 5]  <- Now min-heap property restored
         */
        private void bubbleUp(int index) {
            while (index > 0) {
                int parentIndex = (index - 1) / 2;
                if (heap.get(index).compareTo(heap.get(parentIndex)) < 0) {
                    swap(index, parentIndex);
                    index = parentIndex;
                } else {
                    break;
                }
            }
        }
        
        /**
         * Remove and return minimum element (root)
         * Time: O(log n)
         * 
         * Algorithm:
         * 1. Save root value (min element)
         * 2. Move last element to root
         * 3. Bubble down: compare with children, swap with smaller child
         */
        public T extractMin() {
            if (heap.isEmpty()) {
                throw new NoSuchElementException("Heap is empty");
            }
            
            T min = heap.get(0);
            
            if (heap.size() == 1) {
                heap.remove(0);
                return min;
            }
            
            // Move last element to root
            T lastElement = heap.remove(heap.size() - 1);
            heap.set(0, lastElement);
            
            // Restore heap property
            bubbleDown(0);
            
            return min;
        }
        
        /**
         * Move element down to restore heap property
         * 
         * Example: After removing 1 from [1, 2, 3, 7, 4, 5, 6]
         * [6, 2, 3, 7, 4, 5]  <- Last element (6) moved to root
         *    children are at 1 and 2: values 2 and 3
         *    2 is smaller, so swap:
         * [2, 6, 3, 7, 4, 5]  <- Swapped with 2
         *    now at index 1, children at 3 and 4: values 7 and 4
         *    4 is smaller, so swap:
         * [2, 4, 3, 7, 6, 5]  <- Swapped with 4
         */
        private void bubbleDown(int index) {
            while (true) {
                int smallest = index;
                int leftChild = 2 * index + 1;
                int rightChild = 2 * index + 2;
                
                // Compare with left child
                if (leftChild < heap.size() && 
                    heap.get(leftChild).compareTo(heap.get(smallest)) < 0) {
                    smallest = leftChild;
                }
                
                // Compare with right child
                if (rightChild < heap.size() && 
                    heap.get(rightChild).compareTo(heap.get(smallest)) < 0) {
                    smallest = rightChild;
                }
                
                if (smallest != index) {
                    swap(index, smallest);
                    index = smallest;
                } else {
                    break;
                }
            }
        }
        
        public T peek() {
            if (heap.isEmpty()) {
                throw new NoSuchElementException("Heap is empty");
            }
            return heap.get(0);
        }
        
        public int size() {
            return heap.size();
        }
        
        public boolean isEmpty() {
            return heap.isEmpty();
        }
        
        private void swap(int i, int j) {
            T temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }
        
        @Override
        public String toString() {
            return heap.toString();
        }
    }
    
    static void minHeapDemo() {
        System.out.println("=== MIN-HEAP (Priority Queue) ===");
        
        MinHeap<Integer> heap = new MinHeap<>();
        
        System.out.println("Inserting: 5, 3, 7, 1, 9, 2");
        int[] values = {5, 3, 7, 1, 9, 2};
        for (int v : values) {
            heap.insert(v);
            System.out.println("  Added " + v + ": " + heap);
        }
        
        System.out.println("\nExtracting minimum elements:");
        while (!heap.isEmpty()) {
            int min = heap.extractMin();
            System.out.println("  Extracted: " + min + ", remaining: " + heap);
        }
        System.out.println("Elements extracted in sorted order: 1, 2, 3, 5, 7, 9 ✓");
    }
    
    // ========== PART 2: MAX-HEAP FOR SORTING ==========
    
    /**
     * Max-Heap: Parent >= Children
     * Used for heap sort (descending order) and max-priority problems
     */
    static class MaxHeap<T extends Comparable<T>> {
        private List<T> heap;
        
        public MaxHeap() {
            this.heap = new ArrayList<>();
        }
        
        public void insert(T value) {
            heap.add(value);
            bubbleUp(heap.size() - 1);
        }
        
        private void bubbleUp(int index) {
            while (index > 0) {
                int parentIndex = (index - 1) / 2;
                if (heap.get(index).compareTo(heap.get(parentIndex)) > 0) {  // Reverse comparison for max
                    swap(index, parentIndex);
                    index = parentIndex;
                } else {
                    break;
                }
            }
        }
        
        public T extractMax() {
            if (heap.isEmpty()) {
                throw new NoSuchElementException("Heap is empty");
            }
            
            T max = heap.get(0);
            
            if (heap.size() == 1) {
                heap.remove(0);
                return max;
            }
            
            T lastElement = heap.remove(heap.size() - 1);
            heap.set(0, lastElement);
            bubbleDown(0);
            
            return max;
        }
        
        private void bubbleDown(int index) {
            while (true) {
                int largest = index;
                int leftChild = 2 * index + 1;
                int rightChild = 2 * index + 2;
                
                if (leftChild < heap.size() && 
                    heap.get(leftChild).compareTo(heap.get(largest)) > 0) {  // Reverse comparison
                    largest = leftChild;
                }
                
                if (rightChild < heap.size() && 
                    heap.get(rightChild).compareTo(heap.get(largest)) > 0) {  // Reverse comparison
                    largest = rightChild;
                }
                
                if (largest != index) {
                    swap(index, largest);
                    index = largest;
                } else {
                    break;
                }
            }
        }
        
        public T peek() {
            if (heap.isEmpty()) throw new NoSuchElementException("Heap is empty");
            return heap.get(0);
        }
        
        public int size() {
            return heap.size();
        }
        
        public boolean isEmpty() {
            return heap.isEmpty();
        }
        
        private void swap(int i, int j) {
            T temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }
        
        @Override
        public String toString() {
            return heap.toString();
        }
    }
    
    static void maxHeapDemo() {
        System.out.println("\n=== MAX-HEAP ===");
        
        MaxHeap<Integer> heap = new MaxHeap<>();
        
        System.out.println("Inserting: 5, 3, 7, 1, 9, 2");
        int[] values = {5, 3, 7, 1, 9, 2};
        for (int v : values) {
            heap.insert(v);
        }
        
        System.out.println("Max-heap structure: " + heap);
        System.out.println("Root (max) = " + heap.peek());
        
        System.out.println("\nExtracting maximum elements (descending order):");
        while (!heap.isEmpty()) {
            int max = heap.extractMax();
            System.out.println("  Extracted: " + max);
        }
    }
    
    // ========== PART 3: HEAP SORT ==========
    
    /**
     * Heap Sort Algorithm
     * 
     * Time: O(n log n) - best, average, and worst case
     * Space: O(1) - can be done in-place if we use array-based heap
     * 
     * Steps:
     * 1. Build max-heap from array: O(n)
     * 2. Extract max n times: n × O(log n) = O(n log n)
     * 3. Each extraction places max at end, building sorted array
     * 
     * Advantage over QuickSort: Guaranteed O(n log n), no worst case O(n²)
     * Disadvantage: Not stable, cache unfriendly (random memory access)
     */
    static int[] heapSort(int[] arr) {
        int n = arr.length;
        
        // Build max-heap: rearrange array so largest element at index 0
        // Start from n/2-1 because leaves are already valid heaps
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        
        // Extract elements from heap one by one
        for (int i = n - 1; i > 0; i--) {
            // Move current root (max) to end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            
            // Reduce heap size and heapify root
            heapify(arr, i, 0);
        }
        
        return arr;
    }
    
    /**
     * Heapify subtree rooted at index i
     * Used for both building heap and maintaining heap after extraction
     */
    static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }
        
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }
        
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapify(arr, n, largest);
        }
    }
    
    static void heapSortDemo() {
        System.out.println("\n=== HEAP SORT ===");
        
        int[] arr = {64, 34, 25, 12, 22, 11, 90, 5};
        System.out.println("Original: " + Arrays.toString(arr));
        
        int[] sorted = arr.clone();
        heapSort(sorted);
        System.out.println("Sorted:   " + Arrays.toString(sorted));
        
        // Performance comparison
        System.out.println("\nTime Complexity Comparison:");
        System.out.println("  Heap Sort: O(n log n) guaranteed");
        System.out.println("  Quick Sort: O(n log n) average, O(n²) worst case");
        System.out.println("  Merge Sort: O(n log n) guaranteed but O(n) space");
    }
    
    // ========== PART 4: PRIORITY QUEUE (Real-World Example) ==========
    
    /**
     * Priority Queue using heap
     * In Java, PriorityQueue is backed by a min-heap by default
     */
    static class Task implements Comparable<Task> {
        String name;
        int priority;  // Higher number = higher priority
        
        public Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }
        
        @Override
        public int compareTo(Task other) {
            return Integer.compare(other.priority, this.priority);  // Reverse for max-priority
        }
        
        @Override
        public String toString() {
            return name + "(" + priority + ")";
        }
    }
    
    static void priorityQueueDemo() {
        System.out.println("\n=== PRIORITY QUEUE (Heap-Based) ===");
        
        // PriorityQueue in Java is a min-heap by default
        PriorityQueue<Task> queue = new PriorityQueue<>();
        
        queue.add(new Task("Check email", 3));
        queue.add(new Task("Fix critical bug", 10));
        queue.add(new Task("Code review", 5));
        queue.add(new Task("Update documentation", 2));
        queue.add(new Task("Deploy to production", 9));
        
        System.out.println("Tasks added to priority queue");
        System.out.println("\nProcessing tasks by priority:");
        while (!queue.isEmpty()) {
            Task task = queue.poll();
            System.out.println("  Execute: " + task);
        }
        
        System.out.println("\n💡 Use case: OS task scheduler, Dijkstra's algorithm, event systems");
    }
    
    // ========== PART 5: HEAP PROPERTIES & COMPLEXITY ==========
    
    static void complexityAnalysis() {
        System.out.println("\n=== HEAP PROPERTIES & COMPLEXITY ===");
        
        System.out.println("Min-Heap:");
        System.out.println("  Structure: Parent <= Children (at indices 2i+1, 2i+2)");
        System.out.println("  Root: Minimum element");
        System.out.println("  Operations:");
        System.out.println("    - insert: O(log n) - bubble up");
        System.out.println("    - extractMin: O(log n) - bubble down");
        System.out.println("    - getMin: O(1) - peek at root");
        System.out.println();
        
        System.out.println("Max-Heap:");
        System.out.println("  Structure: Parent >= Children (at indices 2i+1, 2i+2)");
        System.out.println("  Root: Maximum element");
        System.out.println();
        
        System.out.println("Heapify:");
        System.out.println("  Building heap from array: O(n)");
        System.out.println("    Note: O(n), not O(n log n)!");
        System.out.println("    Reason: Most elements are leaves (already valid heaps)");
        System.out.println();
        
        System.out.println("Space Complexity:");
        System.out.println("  Both: O(n) - single array");
        System.out.println("  Heap sort: O(1) - can do in-place");
    }
    
    // ========== PART 6: BUILDING HEAP FROM ARRAY ==========
    
    /**
     * Compare two approaches:
     * 1. Insert n elements one by one: n × O(log n) = O(n log n)
     * 2. Build heap from array using heapify: O(n)
     */
    static void buildHeapDemo() {
        System.out.println("\n=== BUILDING HEAP FROM ARRAY ===");
        
        int[] arr = {3, 5, 2, 8, 1, 6, 4};
        System.out.println("Building max-heap from: " + Arrays.toString(arr));
        
        int[] heap = arr.clone();
        int n = heap.length;
        
        System.out.println("\nHeapifying from bottom-up:");
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(heap, n, i);
            System.out.println("  After heapifying index " + i + ": " + Arrays.toString(heap));
        }
        
        System.out.println("\nResult: " + Arrays.toString(heap));
        System.out.println("Time: O(n) - more efficient than inserting one by one!");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        minHeapDemo();
        maxHeapDemo();
        heapSortDemo();
        priorityQueueDemo();
        complexityAnalysis();
        buildHeapDemo();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ Heaps enable O(log n) insert/extract while maintaining order");
        System.out.println("✓ Min-heap: root is minimum; Max-heap: root is maximum");
        System.out.println("✓ Heap sort: O(n log n) guaranteed, O(1) space, not stable");
        System.out.println("✓ Building heap from array: O(n), not O(n log n)");
        System.out.println("✓ Priority queues use heaps for efficient min/max extraction");
        System.out.println("✓ Array indices: parent=(i-1)/2, left=2i+1, right=2i+2");
        System.out.println("=".repeat(60));
    }
}
