package com.javalearning.algorithms;

/**
 * Searching algorithms: finding elements in collections.
 * 
 * LINEAR SEARCH (Naive):
 * - TIME: O(n) - check every element
 * - SPACE: O(1)
 * - When to use: Small arrays or unsorted data
 * 
 * BINARY SEARCH:
 * - TIME: O(log n) - cut search space in half each iteration
 * - SPACE: O(1) iterative, O(log n) recursive
 * - REQUIREMENT: Array MUST be sorted
 * - When to use: Large sorted arrays (massive speedup vs linear)
 * 
 * COMPARISON:
 * With n=1,000,000:
 * - Linear: 500,000 comparisons average
 * - Binary: 20 comparisons
 * That's 25,000x faster!
 */
public class SearchingAlgorithms {
    
    /**
     * Linear Search: check every element until found.
     * 
     * TIME: O(n)
     * SPACE: O(1)
     * 
     * WHEN TO USE:
     * - Small arrays
     * - Unsorted data
     * - Simplicity more important than speed
     */
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;  // Not found
    }
    
    /**
     * Binary Search: divide search space in half each iteration.
     * 
     * PRECONDITION: Array must be sorted
     * TIME: O(log n)
     * SPACE: O(1)
     * 
     * ALGORITHM:
     * 1. Start with middle element
     * 2. If middle == target: found
     * 3. If target < middle: search left half
     * 4. If target > middle: search right half
     * 5. Repeat until found or search space empty
     * 
     * WHY POWERFUL:
     * Eliminates half the remaining elements each iteration
     * log2(1,000,000) = ~20 iterations max
     */
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;  // Avoid overflow
            
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;  // Search right half
            } else {
                right = mid - 1;  // Search left half
            }
        }
        
        return -1;  // Not found
    }
    
    /**
     * Binary Search Recursive: same logic, recursive implementation.
     * 
     * SAME COMPLEXITY: O(log n) time, but O(log n) space (call stack)
     * LESS EFFICIENT than iterative due to function calls
     * More elegant for some people
     */
    public static int binarySearchRecursive(int[] arr, int target) {
        return binarySearchRecursive(arr, target, 0, arr.length - 1);
    }
    
    private static int binarySearchRecursive(int[] arr, int target, int left, int right) {
        if (left > right) {
            return -1;  // Not found
        }
        
        int mid = left + (right - left) / 2;
        
        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] < target) {
            return binarySearchRecursive(arr, target, mid + 1, right);
        } else {
            return binarySearchRecursive(arr, target, left, mid - 1);
        }
    }
}
