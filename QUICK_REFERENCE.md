# Java Learning Repository - Quick Reference Guide

## ⭐ Test Suite Quick Start

```bash
# Run all tests (161 total)
javac -d bin $(find . -name '*Test.java')
java -cp bin org.junit.platform.console.ConsoleLauncher --scan-classpath

# Run specific module tests
javac -d bin 01-syntax-fundamentals/test/SyntaxFundamentalsTest.java
javac -d bin 02-object-oriented-programming/test/OOPTest.java
javac -d bin 03-data-structures/test/DataStructuresTest.java
javac -d bin 04-algorithms/test/AlgorithmsTest.java
javac -d bin 05-design-patterns/test/DesignPatternsTest.java
javac -d bin 06-advanced-concepts/test/AdvancedConceptsTest.java
javac -d bin 07-projects/test/ProjectsTest.java
```

## 🔥 Essential Commands

### Compiling and Running

```bash
# Single file
javac HelloWorld.java
java HelloWorld

# Multiple files in directory
javac *.java
java ClassName

# With output directory
javac -d out *.java
java -cp out ClassName

# Run with classpath
java -cp .:lib/jar-file.jar ClassName
```

### Common Errors and Solutions

| Error | Cause | Solution |
|-------|-------|----------|
| `NoClassDefFoundError` | Class not found in classpath | Check classpath and class name |
| `ClassCastException` | Invalid cast | Check actual object type before casting |
| `NullPointerException` | Accessing null reference | Add null checks, use Optional |
| `ConcurrentModificationException` | Modifying collection during iteration | Use iterator.remove() or stream().filter() |
| `StackOverflowError` | Infinite recursion | Check base case and recursion depth |
| `ArrayIndexOutOfBoundsException` | Array index >= length | Validate indices before access |
| `OutOfMemoryError` | Heap memory exhausted | Increase heap with -Xmx, check for leaks |

### Test Execution Errors

| Error | Solution |
|-------|----------|
| Test fails | Run individual test method to debug |
| JUnit not found | Ensure JUnit JAR in classpath |
| No tests found | Check @Test annotations on methods |
| Assertion failures | Read assertion message, check expected vs actual |

## 📊 Complexity Cheat Sheet

### When to Use Each Structure

```
Need fast lookup by key?
└─ HashMap: O(1) average

Need to maintain sorted order?
├─ TreeMap: O(log n)
└─ LinkedHashMap: O(1) insertion order

Need to maintain priority (always get min/max)?
└─ PriorityQueue: O(log n)

Need fast insertion at head?
└─ LinkedList: O(1)

Need random access?
└─ ArrayList: O(1)

Need no duplicates?
├─ HashSet: O(1) lookup
└─ TreeSet: O(log n) lookup

Need to traverse edges?
└─ Graph (adjacency list): O(V+E)
```

## 🎯 Common Patterns

### CRUD Operations

```java
// Create
list.add(item);

// Read
item = list.get(index);

// Update
list.set(index, newItem);

// Delete
list.remove(index);
```

### Iterator Pattern (Safe Removal)

```java
// WRONG: throws ConcurrentModificationException
for (String item : list) {
    if (shouldRemove(item)) list.remove(item);
}

// RIGHT: Use iterator
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    if (shouldRemove(it.next())) {
        it.remove();
    }
}

// RIGHT: Stream API
list = list.stream()
    .filter(item -> !shouldRemove(item))
    .collect(Collectors.toList());
```

### Lambda Expressions

```java
// Old way
list.sort(new Comparator<String>() {
    @Override
    public int compare(String a, String b) {
        return a.compareTo(b);
    }
});

// Java 8+: Lambda
list.sort((a, b) -> a.compareTo(b));

// Method reference
list.sort(String::compareTo);
```

## 🔍 Performance Tips

### Micro-optimizations

1. **String Building**: Use `StringBuilder` in loops
   ```java
   // O(n²) - creates new String each iteration
   String result = "";
   for (String s : items) result += s;
   
   // O(n) - appends efficiently
   StringBuilder sb = new StringBuilder();
   for (String s : items) sb.append(s);
   ```

2. **ArrayList Sizing**: Pre-allocate if size known
   ```java
   // Wrong: resizes multiple times
   List<Item> items = new ArrayList<>();
   for (int i = 0; i < 1000; i++) items.add(getItem());
   
   // Right: allocate once
   List<Item> items = new ArrayList<>(1000);
   ```

3. **HashMap Initialization**: Set capacity based on expected size
   ```java
   // Wrong: defaults to 16, resizes multiple times
   Map<String, Value> map = new HashMap<>();
   
   // Right: estimate expected entries
   Map<String, Value> map = new HashMap<>(expectedSize * 4 / 3);
   ```

4. **Short-circuit Evaluation**: Check cheap conditions first
   ```java
   // Wrong: expensive operation might run unnecessarily
   if (expensiveCheck() && cheapCheck()) ...
   
   // Right: cheap first
   if (cheapCheck() && expensiveCheck()) ...
   ```

5. **Avoid Autoboxing in Loops**
   ```java
   // Wrong: boxes/unboxes each iteration
   List<Integer> numbers = ...
   for (Integer n : numbers) sum += n;
   
   // Better: use IntStream
   int sum = numbers.stream().mapToInt(i -> i).sum();
   ```

## 🧪 Testing Checklist

### Before Deploying

- [ ] Null checks on inputs
- [ ] Boundary conditions (empty, single item, large)
- [ ] Exception handling tested
- [ ] Thread safety verified if concurrent
- [ ] Memory leaks checked (listeners, static refs)
- [ ] Performance tested with expected data sizes
- [ ] Resource cleanup (close streams, connections)

## 📚 Collections Decision Tree

```
Choose your collection:

Is order important?
├─ Yes, by insertion order?
│  └─ LinkedHashMap, CopyOnWriteArrayList
├─ Yes, sorted order?
│  └─ TreeMap, TreeSet
└─ No?
   └─ HashMap, HashSet, ArrayList

Is fast lookup by key important?
├─ Yes
│  ├─ Unique keys → HashMap
│  ├─ Duplicate keys → MultiMap (Guava)
│  └─ Sorted keys → TreeMap
└─ No
   └─ List (ArrayList/LinkedList)

Do you need to maintain unique values?
├─ Yes → Set (HashSet, TreeSet)
└─ No → List (ArrayList) or Map

Is concurrency critical?
├─ Yes → ConcurrentHashMap, CopyOnWriteArrayList
└─ No → HashMap, ArrayList (faster)
```

## 🐛 Debugging Strategies

### Stack Trace Analysis

```
Exception in thread "main" java.lang.NullPointerException
    at com.example.Calculator.divide(Calculator.java:15)
    at com.example.Main.main(Main.java:42)
```

Read from bottom to top:
1. Start at: `Main.java:42` → line 42 in Main class
2. Calls: `Calculator.divide()` at line 15
3. Error: NullPointerException thrown in divide()

### Debugging Print Statements

```java
// Print value
System.out.println("DEBUG: variable = " + variable);

// Print collection
System.out.println("DEBUG: list = " + list);
System.out.println("DEBUG: list size = " + list.size());

// Print stack trace
e.printStackTrace();

// Conditional debugging
if (DEBUG_ENABLED) {
    System.out.println("Debug info: " + debugInfo);
}
```

Better: Use IDE debugger with breakpoints

## 🚀 Optimization Workflow

1. **Profile**: Identify actual bottleneck (use JProfiler, YourKit)
2. **Measure**: Establish baseline performance
3. **Change**: Modify one thing (algorithm, data structure, JVM flag)
4. **Measure**: Verify improvement
5. **Repeat**: Go to step 3

## 🔗 Useful Links

- [Java API Documentation](https://docs.oracle.com/en/java/javase/11/docs/api/)
- [Big O Cheat Sheet](https://www.bigocheatsheet.com/)
- [Effective Java by Joshua Bloch](https://www.oreilly.com/library/view/effective-java-3rd/9780134685991/)
- [LeetCode](https://leetcode.com/) - Practice problems
- [System Design Interview](https://www.youtube.com/watch?v=UzLDX20_dIs) - Architecture thinking

---

**Pro Tip**: Always think about complexity before writing code. An O(log n) algorithm is infinitely better than O(n²) for large datasets!
