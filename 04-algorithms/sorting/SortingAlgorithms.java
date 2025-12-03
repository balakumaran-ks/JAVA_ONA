package com.javalearning.algorithms;

/**
 * Sorting algorithms with complexity analysis.
 * 
 * ALGORITHM COMPARISON:
 * 
 * BUBBLE SORT:
 * - TIME: O(n²) all cases
 * - SPACE: O(1)
 * - Stable: Yes (maintains relative order of equal elements)
 * - When to use: Never (worse than quicksort for everything)
 * 
 * QUICKSORT:
 * - TIME: O(n log n) average, O(n²) worst case
 * - SPACE: O(log n) for recursion (or O(n) with worst case)
 * - Stable: No (unless modified)
 * - When to use: Default choice for general sorting
 * 
 * MERGESORT:
 * - TIME: O(n log n) all cases
 * - SPACE: O(n) for temporary arrays
 * - Stable: Yes
 * - When to use: Need guaranteed O(n log n), need stability
 * 
 * REAL-WORLD: Java's Arrays.sort() uses TimSort
 * - Hybrid of merge and insertion sort
 * - O(n log n) guaranteed
 * - O(n) for nearly sorted data
 * 
 * KEY INSIGHT: Divide-and-conquer sorting beats naive O(n²) significantly
 * With n=100,000:
 * - Bubble: 10 billion operations
 * - QuickSort: ~1.6 million operations
 * That's 6,000x faster!
 */
public class SortingAlgorithms {
    
    /**
     * QuickSort: divide and conquer O(n log n) average.
     * 
     * ALGORITHM:
     * 1. Pick pivot element
     * 2. Partition: elements < pivot on left, > pivot on right
     * 3. Recursively sort left and right
     * 
     * WHY IT'S FAST:
     * - In-place sorting (O(1) extra space)
     * - Cache-friendly (accesses nearby memory)
     * - Good pivot selection makes average O(n log n)
     */
    public static void quickSort(int[] arr) {
        if (arr == null || arr.length == 0) return;
        quickSort(arr, 0, arr.length - 1);
    }
    
    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Partition: returns pivot index
            int pivotIndex = partition(arr, low, high);
            // Recursively sort left and right
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }
    
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                // Swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // Place pivot in correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
    
    /**
     * MergeSort: O(n log n) guaranteed, stable sort.
     * 
     * ALGORITHM:
     * 1. Divide array in half
     * 2. Recursively sort left and right
     * 3. Merge two sorted arrays
     * 
     * WHY USE IT:
     * - Guaranteed O(n log n)
     * - Stable (preserves order of equal elements)
     * - Good for linked lists (no random access needed)
     * 
     * DRAWBACK: Requires O(n) extra space for merging
     */
    public static void mergeSort(int[] arr) {
        if (arr == null || arr.length == 0) return;
        int[] temp = new int[arr.length];
        mergeSort(arr, temp, 0, arr.length - 1);
    }
    
    private static void mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, temp, left, mid);
            mergeSort(arr, temp, mid + 1, right);
            merge(arr, temp, left, mid, right);
        }
    }
    
    private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        
        // Merge sorted left and right subarrays
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        
        // Copy remaining elements
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        
        // Copy back to original array
        for (i = left; i <= right; i++) {
            arr[i] = temp[i];
        }
    }
    
    /**
     * BubbleSort: O(n²) - included for educational purposes.
     * 
     * NOT RECOMMENDED for production use.
     * Shown here to understand difference from better algorithms.
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length == 0) return;
        
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
