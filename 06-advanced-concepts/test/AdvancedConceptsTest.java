import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * Test suite for advanced concepts module.
 * Tests generics, collections framework, concurrency, and performance optimization.
 */
public class AdvancedConceptsTest {

    // ========== GENERICS TESTS ==========

    static class Box<T> {
        private T item;

        public void put(T item) {
            this.item = item;
        }

        public T get() {
            return item;
        }
    }

    static class Pair<K, V> {
        private K key;
        private V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() { return key; }
        public V getValue() { return value; }
    }

    static class Container<T extends Number> {
        private T value;

        public Container(T value) {
            this.value = value;
        }

        public double getDoubleValue() {
            return value.doubleValue();
        }
    }

    @Test
    public void testGenericBox() {
        Box<String> stringBox = new Box<>();
        stringBox.put("Hello");
        assertEquals("Hello", stringBox.get());
    }

    @Test
    public void testGenericBoxInteger() {
        Box<Integer> intBox = new Box<>();
        intBox.put(42);
        assertEquals(42, intBox.get());
    }

    @Test
    public void testGenericPair() {
        Pair<String, Integer> pair = new Pair<>("age", 30);
        assertEquals("age", pair.getKey());
        assertEquals(30, pair.getValue());
    }

    @Test
    public void testBoundedTypeParameter() {
        Container<Integer> intContainer = new Container<>(10);
        assertEquals(10.0, intContainer.getDoubleValue(), 0.01);
    }

    @Test
    public void testBoundedTypeParameterDouble() {
        Container<Double> doubleContainer = new Container<>(3.14);
        assertEquals(3.14, doubleContainer.getDoubleValue(), 0.01);
    }

    @Test
    public void testGenericWildcard() {
        Box<String> stringBox = new Box<>();
        stringBox.put("test");

        Box<?> unknownBox = stringBox;
        assertNotNull(unknownBox.get());
    }

    @Test
    public void testGenericList() {
        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");

        assertEquals(3, list.size());
        assertEquals("b", list.get(1));
    }

    // ========== COLLECTIONS FRAMEWORK TESTS ==========

    @Test
    public void testArrayList() {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        assertEquals(3, list.size());
        assertEquals(2, list.get(1));
    }

    @Test
    public void testArrayListPerformance() {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            list.add(i);
        }

        long start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list.get(i);
        }
        long elapsed = System.nanoTime() - start;

        assertTrue(elapsed < 1_000_000);  // Should be fast (O(1) access)
    }

    @Test
    public void testHashMap() {
        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 5);
        map.put("banana", 3);

        assertEquals(5, map.get("apple"));
        assertEquals(2, map.size());
    }

    @Test
    public void testHashMapContainsKey() {
        Map<String, String> map = new HashMap<>();
        map.put("name", "John");

        assertTrue(map.containsKey("name"));
        assertFalse(map.containsKey("age"));
    }

    @Test
    public void testTreeMap() {
        Map<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(3, "three");
        treeMap.put(1, "one");
        treeMap.put(2, "two");

        List<Integer> keys = new ArrayList<>(treeMap.keySet());
        assertEquals(1, keys.get(0));
        assertEquals(2, keys.get(1));
        assertEquals(3, keys.get(2));  // Sorted
    }

    @Test
    public void testHashSet() {
        Set<String> set = new HashSet<>();
        set.add("apple");
        set.add("banana");
        set.add("apple");  // Duplicate

        assertEquals(2, set.size());  // No duplicates
        assertTrue(set.contains("apple"));
    }

    @Test
    public void testLinkedList() {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        assertEquals(1, list.getFirst());
        assertEquals(3, list.getLast());
    }

    @Test
    public void testPriorityQueue() {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.add(3);
        queue.add(1);
        queue.add(2);

        assertEquals(1, queue.poll());
        assertEquals(2, queue.poll());
        assertEquals(3, queue.poll());
    }

    // ========== THREAD-SAFE COLLECTIONS TESTS ==========

    @Test
    public void testConcurrentHashMap() {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.put("a", 1);
        map.put("b", 2);

        assertEquals(1, map.get("a"));
        assertEquals(2, map.size());
    }

    @Test
    public void testConcurrentHashMapThreadSafe() throws InterruptedException {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        int[] count = {0};

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                map.put("key" + i, i);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1000; i < 2000; i++) {
                map.put("key" + i, i);
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        assertEquals(2000, map.size());
    }

    @Test
    public void testCopyOnWriteArrayList() {
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");

        assertEquals(3, list.size());
        assertTrue(list.contains("b"));
    }

    // ========== CONCURRENCY TESTS ==========

    @Test
    public void testAtomicInteger() {
        AtomicInteger counter = new AtomicInteger(0);
        counter.incrementAndGet();
        counter.incrementAndGet();

        assertEquals(2, counter.get());
    }

    @Test
    public void testAtomicIntegerThreadSafe() throws InterruptedException {
        AtomicInteger counter = new AtomicInteger(0);
        int iterations = 1000;

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < iterations; i++) {
                counter.incrementAndGet();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < iterations; i++) {
                counter.incrementAndGet();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        assertEquals(2 * iterations, counter.get());
    }

    @Test
    public void testExecutorService() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        java.util.concurrent.Future<Integer> future = executor.submit(() -> 5 + 3);

        assertEquals(8, future.get());
        executor.shutdown();
    }

    @Test
    public void testCountDownLatch() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(3);
        List<String> results = Collections.synchronizedList(new ArrayList<>());

        for (int i = 0; i < 3; i++) {
            new Thread(() -> {
                results.add("done");
                latch.countDown();
            }).start();
        }

        latch.await();
        assertEquals(3, results.size());
    }

    // ========== PERFORMANCE OPTIMIZATION TESTS ==========

    @Test
    public void testStringConcatenationPerformance() {
        // String concat (slow)
        long start = System.nanoTime();
        String result = "";
        for (int i = 0; i < 100; i++) {
            result += "a";
        }
        long concatTime = System.nanoTime() - start;

        // StringBuilder (fast)
        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100; i++) {
            sb.append("a");
        }
        String sbResult = sb.toString();
        long sbTime = System.nanoTime() - start;

        assertEquals(100, result.length());
        assertEquals(100, sbResult.length());
        assertTrue(sbTime < concatTime);  // StringBuilder faster
    }

    @Test
    public void testBoxingPerformance() {
        // Boxing (slow)
        long start = System.nanoTime();
        Integer sum = 0;
        for (int i = 0; i < 10000; i++) {
            sum += i;  // Autoboxing
        }
        long boxingTime = System.nanoTime() - start;

        // Primitive (fast)
        start = System.nanoTime();
        int primitiveSum = 0;
        for (int i = 0; i < 10000; i++) {
            primitiveSum += i;
        }
        long primitiveTime = System.nanoTime() - start;

        assertTrue(primitiveTime < boxingTime);  // Primitive faster
    }

    @Test
    public void testMemoryEfficiency() {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            list.add(i);
        }

        assertEquals(1000, list.size());
    }

    @Test
    public void testCollectionInitialCapacity() {
        // Without pre-sizing (reallocations needed)
        List<Integer> list1 = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            list1.add(i);
        }

        // With pre-sizing (no reallocations)
        List<Integer> list2 = new ArrayList<>(1000);
        for (int i = 0; i < 1000; i++) {
            list2.add(i);
        }

        assertEquals(list1.size(), list2.size());
    }

    @Test
    public void testArrayVsList() {
        int[] array = new int[1000];
        for (int i = 0; i < 1000; i++) {
            array[i] = i;
        }

        List<Integer> list = new ArrayList<>(1000);
        for (int i = 0; i < 1000; i++) {
            list.add(i);
        }

        assertEquals(array.length, list.size());
    }

    // ========== COMPLEXITY ANALYSIS TESTS ==========

    @Test
    public void testArrayListVsLinkedListInsertion() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // Both adding to end is O(1) amortized or O(1)
        long arrayStart = System.nanoTime();
        for (int i = 0; i < 10000; i++) {
            arrayList.add(i);
        }
        long arrayTime = System.nanoTime() - arrayStart;

        long linkStart = System.nanoTime();
        for (int i = 0; i < 10000; i++) {
            linkedList.add(i);
        }
        long linkTime = System.nanoTime() - linkStart;

        assertEquals(10000, arrayList.size());
        assertEquals(10000, linkedList.size());
    }

    @Test
    public void testHashMapVsTreeMap() {
        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> treeMap = new TreeMap<>();

        for (int i = 0; i < 1000; i++) {
            hashMap.put(i, "value" + i);
            treeMap.put(i, "value" + i);
        }

        assertEquals(1000, hashMap.size());
        assertEquals(1000, treeMap.size());
    }
}
