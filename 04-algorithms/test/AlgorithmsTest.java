import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

/**
 * Test suite for algorithms module.
 * Tests sorting, searching, dynamic programming, graph algorithms, greedy algorithms.
 */
public class AlgorithmsTest {

    // Sorting utilities
    static class SortingUtils {
        static void bubbleSort(int[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1 - i; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }

        static int binarySearch(int[] arr, int target) {
            int left = 0, right = arr.length - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (arr[mid] == target) return mid;
                if (arr[mid] < target) left = mid + 1;
                else right = mid - 1;
            }
            return -1;
        }

        static int linearSearch(int[] arr, int target) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == target) return i;
            }
            return -1;
        }
    }

    // DP utilities
    static class DPUtils {
        static int fibonacci(int n, Map<Integer, Integer> memo) {
            if (n <= 1) return n;
            if (memo.containsKey(n)) return memo.get(n);
            int result = fibonacci(n - 1, memo) + fibonacci(n - 2, memo);
            memo.put(n, result);
            return result;
        }

        static int coinChange(int[] coins, int amount, int[] dp) {
            dp[0] = 0;
            for (int i = 1; i <= amount; i++) {
                dp[i] = Integer.MAX_VALUE;
                for (int coin : coins) {
                    if (coin <= i && dp[i - coin] != Integer.MAX_VALUE) {
                        dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                    }
                }
            }
            return dp[amount];
        }
    }

    // ========== SORTING TESTS ==========

    @Test
    public void testBubbleSort() {
        int[] arr = {5, 2, 8, 1, 9};
        SortingUtils.bubbleSort(arr);
        assertArrayEquals(new int[]{1, 2, 5, 8, 9}, arr);
    }

    @Test
    public void testBubbleSortEmpty() {
        int[] arr = {};
        SortingUtils.bubbleSort(arr);
        assertEquals(0, arr.length);
    }

    @Test
    public void testBubbleSortSingleElement() {
        int[] arr = {5};
        SortingUtils.bubbleSort(arr);
        assertArrayEquals(new int[]{5}, arr);
    }

    @Test
    public void testBubbleSortAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        SortingUtils.bubbleSort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    public void testArraySort() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6};
        Arrays.sort(arr);
        assertEquals(1, arr[0]);
        assertEquals(9, arr[7]);
    }

    // ========== SEARCHING TESTS ==========

    @Test
    public void testBinarySearch() {
        int[] arr = {1, 3, 5, 7, 9, 11, 13};
        assertEquals(0, SortingUtils.binarySearch(arr, 1));
        assertEquals(3, SortingUtils.binarySearch(arr, 7));
        assertEquals(6, SortingUtils.binarySearch(arr, 13));
    }

    @Test
    public void testBinarySearchNotFound() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(-1, SortingUtils.binarySearch(arr, 10));
        assertEquals(-1, SortingUtils.binarySearch(arr, 0));
    }

    @Test
    public void testLinearSearch() {
        int[] arr = {5, 2, 8, 1, 9};
        assertEquals(0, SortingUtils.linearSearch(arr, 5));
        assertEquals(1, SortingUtils.linearSearch(arr, 2));
        assertEquals(4, SortingUtils.linearSearch(arr, 9));
    }

    @Test
    public void testLinearSearchNotFound() {
        int[] arr = {5, 2, 8, 1, 9};
        assertEquals(-1, SortingUtils.linearSearch(arr, 10));
    }

    // ========== DYNAMIC PROGRAMMING TESTS ==========

    @Test
    public void testFibonacci() {
        Map<Integer, Integer> memo = new HashMap<>();
        assertEquals(0, DPUtils.fibonacci(0, memo));
        assertEquals(1, DPUtils.fibonacci(1, memo));
        assertEquals(1, DPUtils.fibonacci(2, memo));
        assertEquals(2, DPUtils.fibonacci(3, memo));
        assertEquals(5, DPUtils.fibonacci(5, memo));
        assertEquals(13, DPUtils.fibonacci(7, memo));
    }

    @Test
    public void testFibonacciMemoization() {
        Map<Integer, Integer> memo = new HashMap<>();
        DPUtils.fibonacci(10, memo);
        assertTrue(memo.size() > 0);
    }

    @Test
    public void testCoinChange() {
        int[] coins = {1, 2, 5};
        int[] dp = new int[12];
        int result = DPUtils.coinChange(coins, 11, dp);
        assertEquals(3, result);  // 5 + 5 + 1
    }

    @Test
    public void testCoinChangeSingleCoin() {
        int[] coins = {5};
        int[] dp = new int[21];
        int result = DPUtils.coinChange(coins, 20, dp);
        assertEquals(4, result);  // 5 + 5 + 5 + 5
    }

    @Test
    public void testCoinChangeAmount0() {
        int[] coins = {1, 2, 5};
        int[] dp = new int[1];
        int result = DPUtils.coinChange(coins, 0, dp);
        assertEquals(0, result);
    }

    // ========== COMPLEXITY TESTS ==========

    @Test
    public void testSearchPerformance() {
        int[] arr = new int[10000];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }

        // Linear search on last element is slow
        long start = System.nanoTime();
        int resultLinear = SortingUtils.linearSearch(arr, 9999);
        long linearTime = System.nanoTime() - start;

        // Binary search is fast
        start = System.nanoTime();
        int resultBinary = SortingUtils.binarySearch(arr, 9999);
        long binaryTime = System.nanoTime() - start;

        assertEquals(9999, resultLinear);
        assertEquals(9999, resultBinary);
        assertTrue(binaryTime < linearTime);  // Binary should be faster
    }

    @Test
    public void testFibonacciPerformance() {
        // Without memoization would be exponential
        Map<Integer, Integer> memo = new HashMap<>();
        long start = System.nanoTime();
        int result = DPUtils.fibonacci(30, memo);
        long elapsed = System.nanoTime() - start;

        assertEquals(832040, result);
        assertTrue(elapsed < 1_000_000_000);  // Should finish in under 1 second
    }

    // ========== ARRAY ALGORITHM TESTS ==========

    @Test
    public void testArraySum() {
        int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        assertEquals(15, sum);
    }

    @Test
    public void testArrayMax() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        int max = arr[0];
        for (int num : arr) {
            max = Math.max(max, num);
        }
        assertEquals(9, max);
    }

    @Test
    public void testArrayMin() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        int min = arr[0];
        for (int num : arr) {
            min = Math.min(min, num);
        }
        assertEquals(1, min);
    }

    @Test
    public void testArrayReversal() {
        int[] arr = {1, 2, 3, 4, 5};
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, arr);
    }
}
