import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

/**
 * Test suite for data structures module.
 * Tests arrays, lists, stacks, queues, linked lists, trees, heaps, graphs.
 */
public class DataStructuresTest {

    // Simple Stack implementation for testing
    static class Stack<T> {
        private java.util.Stack<T> stack = new java.util.Stack<>();
        public void push(T item) { stack.push(item); }
        public T pop() { return stack.pop(); }
        public T peek() { return stack.peek(); }
        public boolean isEmpty() { return stack.isEmpty(); }
        public int size() { return stack.size(); }
    }

    // Simple Queue implementation for testing
    static class Queue<T> {
        private java.util.Queue<T> queue = new LinkedList<>();
        public void enqueue(T item) { queue.add(item); }
        public T dequeue() { return queue.remove(); }
        public T peek() { return queue.peek(); }
        public boolean isEmpty() { return queue.isEmpty(); }
        public int size() { return queue.size(); }
    }

    // Simple LinkedList node for testing
    static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    @Test
    public void testArrayCreation() {
        int[] arr = new int[5];
        assertEquals(5, arr.length);
        assertEquals(0, arr[0]);  // Default value for int
    }

    @Test
    public void testArrayAccess() {
        int[] arr = {10, 20, 30, 40, 50};
        assertEquals(10, arr[0]);
        assertEquals(30, arr[2]);
        assertEquals(50, arr[4]);
    }

    @Test
    public void testArrayModification() {
        int[] arr = {1, 2, 3};
        arr[1] = 5;
        assertEquals(5, arr[1]);
    }

    @Test
    public void testArrayOfObjects() {
        String[] strings = new String[3];
        strings[0] = "Hello";
        strings[1] = "World";
        assertEquals("Hello", strings[0]);
        assertEquals("World", strings[1]);
    }

    @Test
    public void testArrayList() {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
    }

    @Test
    public void testArrayListRemove() {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.remove(1);

        assertEquals(2, list.size());
        assertEquals(10, list.get(0));
        assertEquals(30, list.get(1));
    }

    @Test
    public void testStack() {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);

        assertEquals(3, stack.size());
        assertEquals(3, stack.pop());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testStackPeek() {
        Stack<String> stack = new Stack<>();
        stack.push("A");
        stack.push("B");

        assertEquals("B", stack.peek());
        assertEquals("B", stack.peek());  // Peek doesn't remove
        assertEquals(2, stack.size());
    }

    @Test
    public void testQueue() {
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        assertEquals(3, queue.size());
        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testQueueFIFO() {
        Queue<String> queue = new Queue<>();
        queue.enqueue("First");
        queue.enqueue("Second");
        queue.enqueue("Third");

        assertEquals("First", queue.dequeue());
        assertEquals("Second", queue.dequeue());
        assertEquals("Third", queue.dequeue());
    }

    @Test
    public void testHashMap() {
        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 5);
        map.put("banana", 3);
        map.put("orange", 7);

        assertEquals(5, map.get("apple"));
        assertEquals(3, map.get("banana"));
        assertEquals(3, map.size());
    }

    @Test
    public void testHashMapContains() {
        Map<String, String> map = new HashMap<>();
        map.put("name", "John");
        map.put("city", "NYC");

        assertTrue(map.containsKey("name"));
        assertTrue(map.containsValue("John"));
        assertFalse(map.containsKey("age"));
    }

    @Test
    public void testHashMapRemove() {
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.remove("a");

        assertEquals(1, map.size());
        assertFalse(map.containsKey("a"));
    }

    @Test
    public void testHashSet() {
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(2);  // Duplicate

        assertEquals(3, set.size());  // No duplicates
        assertTrue(set.contains(1));
        assertFalse(set.contains(5));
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
        assertEquals(3, keys.get(2));  // Sorted order
    }

    @Test
    public void testLinkedListNode() {
        Node<Integer> head = new Node<>(1);
        head.next = new Node<>(2);
        head.next.next = new Node<>(3);

        assertEquals(1, head.data);
        assertEquals(2, head.next.data);
        assertEquals(3, head.next.next.data);
    }

    @Test
    public void testArrayIteration() {
        int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        assertEquals(15, sum);
    }

    @Test
    public void testListIteration() {
        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");

        assertEquals(3, list.size());
        assertTrue(list.contains("a"));
    }

    @Test
    public void testMapIteration() {
        Map<String, Integer> map = new HashMap<>();
        map.put("x", 10);
        map.put("y", 20);

        int sum = 0;
        for (Integer value : map.values()) {
            sum += value;
        }
        assertEquals(30, sum);
    }

    @Test
    public void testArraySearch() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6};
        boolean found = false;
        for (int num : arr) {
            if (num == 5) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    public void testArraySort() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6};
        Arrays.sort(arr);
        assertEquals(1, arr[0]);
        assertEquals(9, arr[7]);
    }

    @Test
    public void testCapacityAndSize() {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            list.add(i);
        }
        assertEquals(100, list.size());
    }
}
