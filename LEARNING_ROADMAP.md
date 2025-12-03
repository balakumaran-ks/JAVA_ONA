# Java Learning Roadmap: Self-Study Guide

## 🗺️ Phase-by-Phase Learning Plan

### **Phase 1: Syntax Fundamentals (5-7 days)**
Master the language basics and understand JVM execution model.

**Week 1, Days 1-2: Variables and Data Types**
- Read: `01-syntax-fundamentals/variables-and-datatypes/VariablesDemo.java`
- Key Concepts:
  - ✅ Stack vs heap memory
  - ✅ Primitive vs reference types
  - ✅ String interning
  - ✅ Memory visualization
- Exercise: Modify demo to print sizes of different types
- Checkpoint: Understand why `String s1 = "hello"` and `String s2 = "hello"` share memory

**Days 3-4: Operators and Expressions**
- Read: `01-syntax-fundamentals/operators-and-expressions/OperatorsDemo.java`
- Key Concepts:
  - ✅ Operator precedence (crucial for correct code)
  - ✅ Short-circuit evaluation (&&, ||)
  - ✅ Bitwise operations (optional but powerful)
  - ✅ Why ++i is theoretically faster than i++
- Exercise: Write expression that uses all operator types
- Checkpoint: Can you explain why `5 + 3 * 2` equals `11`, not `16`?

**Days 5-6: Control Flow**
- Read: `01-syntax-fundamentals/control-flow/ControlFlowDemo.java`
- Key Concepts:
  - ✅ If/else vs switch performance
  - ✅ For loops and iteration
  - ✅ Break/continue optimization
  - ✅ Nested loops and O(n²) complexity
- Exercise: Write program that prints multiplication table using nested loops
- Checkpoint: Explain why nested loops are a performance concern

**Day 7: Methods and Functions**
- Read: `01-syntax-fundamentals/methods-and-functions/MethodsDemo.java`
- KEY CONCEPT: **Pass-by-value** (most misunderstood topic)
- Practice: Modify method that attempts to change primitive in caller
- Checkpoint: Explain why `modifyInt(x)` can't change `x` but `modifyObject(obj)` can change `obj`'s fields

**Phase 1 Project:**
Build a simple calculator: `07-projects/beginner/calculator-app/CalculatorApp.java`
- Time: 1-2 hours
- Tests your: operators, methods, exception handling, user input

---

### **Phase 2: Object-Oriented Programming (7-10 days)**
Build mental models of OOP design and understand OOP principles deeply.

**Days 1-2: Classes and Objects**
- Read: `02-object-oriented-programming/classes-and-objects/ClassesAndObjectsDemo.java`
- Key Concepts:
  - ✅ Object creation with `new`
  - ✅ Constructors and initialization
  - ✅ Instance variables vs static variables
  - ✅ Object lifetime and garbage collection
- Exercise: Create a Person class, instantiate it multiple times
- Checkpoint: Can you trace object creation in heap memory?

**Days 3-4: Inheritance**
- Read: `02-object-oriented-programming/inheritance/InheritanceDemo.java`
- Key Concepts:
  - ✅ Extends keyword and super()
  - ✅ Method lookup chain
  - ✅ Single inheritance in Java
  - ✅ IS-A relationships
- Exercise: Create class hierarchy (Animal → Dog, Cat, etc.)
- Checkpoint: Trace method lookup when calling overridden method

**Days 5-6: Polymorphism**
- Read: `02-object-oriented-programming/polymorphism/PolymorphismDemo.java`
- Key Concepts:
  - ✅ Compile-time polymorphism (overloading)
  - ✅ Runtime polymorphism (overriding + upcasting)
  - ✅ Virtual method invocation
  - ✅ Why Java uses runtime polymorphism
- Exercise: Create scenario where upcasting enables flexible code
- Checkpoint: Explain difference between `Animal dog = new Dog()` and `Dog dog = new Dog()`

**Day 7: Abstraction and Interfaces**
- Read: `02-object-oriented-programming/abstraction/AbstractionDemo.java`
- Key Concepts:
  - ✅ Abstract classes (partial implementation)
  - ✅ Interfaces (contracts)
  - ✅ Multiple interface implementation
  - ✅ Default methods (Java 8+)
- Exercise: Create interface with multiple implementing classes
- Checkpoint: Explain when to use abstract class vs interface

**Days 8-9: Encapsulation**
- Read: `02-object-oriented-programming/encapsulation/EncapsulationDemo.java`
- Key Concepts:
  - ✅ Access modifiers (private, protected, public)
  - ✅ Getters and setters
  - ✅ Invariant preservation
  - ✅ Information hiding
- Exercise: Implement BankAccount with validation
- Checkpoint: Design class where setter validates before updating state

**Day 10: Exception Handling**
- Read: `02-object-oriented-programming/exception-handling/ExceptionHandlingDemo.java`
- Key Concepts:
  - ✅ Try-catch-finally
  - ✅ Checked vs unchecked exceptions
  - ✅ Try-with-resources
  - ✅ When to use exceptions
- Exercise: Refactor code to handle exceptions properly
- Checkpoint: Explain why silently ignoring exceptions is dangerous

**Phase 2 Project:**
Student Management System: `07-projects/beginner/student-management-system/StudentManagementSystem.java`
- Time: 3-4 hours
- Tests your: classes, ArrayList, CRUD operations, encapsulation

---

### **Phase 3: Data Structures (10-14 days)**
Know which structure solves which problem and understand trade-offs.

**Days 1-2: Arrays and Lists**
- Understand: Dynamic array concept (ArrayList)
- Read: ArrayList source code (optional but enlightening)
- Key Insight: O(1) access but O(n) insertion/deletion
- Exercise: Compare performance of add to end vs add to beginning
- Checkpoint: When to use ArrayList vs LinkedList

**Days 3-4: Stacks and Queues**
- Read: `03-data-structures/stacks-and-queues/StackImpl.java` and `QueueImpl.java`
- Key Insight: O(1) for push/pop or enqueue/dequeue
- Real-world: Browser history (stack), task scheduling (queue)
- Exercise: Implement your own Stack and Queue
- Checkpoint: Explain circular array optimization for Queue

**Days 5-6: Linked Lists**
- Read: `03-data-structures/linked-lists/LinkedList.java`
- Key Insight: O(1) insertion at head, O(n) at position
- Trade-off: Fast insertion but no random access
- Exercise: Compare linked list with ArrayList for different operations
- Checkpoint: When is LinkedList better than ArrayList?

**Days 7-8: Binary Search Trees**
- Read: `03-data-structures/trees/BinarySearchTree.java`
- Key Insight: O(log n) balanced operations, O(n) unbalanced
- Problem: Unbalanced tree becomes linked list
- Solution: AVL, Red-Black trees (mentioned but not implemented)
- Exercise: Insert sorted sequence, observe unbalanced tree
- Checkpoint: Explain why balance matters for BST performance

**Days 9-10: Heaps and Priority Queues**
- Understand: Min-heap, max-heap, heap sort
- Key Insight: O(log n) insertion and removal from priority queue
- Use: Operating system scheduling, Dijkstra's algorithm
- Exercise: Implement priority queue with heap
- Checkpoint: Trace heap rebalancing after insertion

**Days 11-12: Hash Tables and Maps**
- Understand: Hash functions, collision resolution
- Key Insight: O(1) average case, O(n) worst case
- Use: Fast lookups, duplicate detection
- Exercise: Implement simple HashMap with separate chaining
- Checkpoint: Explain load factor and resizing

**Days 13-14: Graphs**
- Read: Understand adjacency list representation
- Key Insight: O(V+E) space, enables efficient traversal
- Use: Social networks, routing, recommendations
- Exercise: Build graph manually, visualize on paper
- Checkpoint: Trace BFS and DFS on small graph

**Phase 3 Project:**
Task Scheduler with Priority Queue: `07-projects/intermediate/task-scheduler/TaskScheduler.java`
- Time: 4-5 hours
- Tests your: PriorityQueue, Comparators, collections

---

### **Phase 4: Algorithms (10-12 days)**
Recognize problem types and apply optimal solutions.

**Days 1-3: Sorting**
- Read: `04-algorithms/sorting/SortingAlgorithms.java`
- Study:
  - Bubble Sort: O(n²) - educational only
  - Quick Sort: O(n log n) avg - practical default
  - Merge Sort: O(n log n) guaranteed - when you need guarantee
- Exercise: Implement all three, compare on 10K items
- Checkpoint: For n=100,000, calculate operations needed for each

**Days 4-5: Searching**
- Read: `04-algorithms/searching/SearchingAlgorithms.java`
- Study:
  - Linear Search: O(n) - unsorted data
  - Binary Search: O(log n) - sorted data
- Exercise: Compare performance on 1 million items
- Checkpoint: Why binary search requires sorted data

**Days 6-7: Basic Dynamic Programming**
- Understand: Memoization (remember past results)
- Examples: Fibonacci, climbing stairs
- Exercise: Implement Fibonacci (naive vs memoized)
- Checkpoint: Explain exponential vs polynomial time

**Days 8-9: Graph Algorithms**
- Read: Social Network Analyzer to see BFS/DFS in context
- Study:
  - BFS: level-order, shortest path
  - DFS: comprehensive traversal, cycles
  - Time: O(V+E) for both
- Exercise: Trace BFS and DFS on paper, then code
- Checkpoint: When to use BFS vs DFS?

**Days 10-12: Problem Recognition**
- Practice: Recognize which algorithm solves problem
- Examples:
  - "Find shortest path": BFS or Dijkstra
  - "Check if sorted": Can use binary search after sorting
  - "Merge two sorted lists": Merge sort merge
- Exercise: Solve 5-10 medium LeetCode problems
- Checkpoint: See patterns in problem statements

**Phase 4 Project:**
Social Network Analyzer: `07-projects/intermediate/social-network-analyzer/SocialNetworkAnalyzer.java`
- Time: 5-6 hours
- Tests your: Graph representation, BFS, DFS, algorithms

---

### **Phase 5: Design Patterns (5-7 days)**
Recognize design problems and apply proven solutions.

**Days 1-2: Creational Patterns**
- Read: `05-design-patterns/creational/CreationalPatterns.java`
- Study:
  - Singleton: One instance (logger, database)
  - Factory: Create objects without knowing type
  - Builder: Complex object construction
- Exercise: Implement each pattern
- Checkpoint: When would you use each?

**Days 3-4: Behavioral Patterns**
- Read: `05-design-patterns/behavioral/BehavioralPatterns.java`
- Study:
  - Observer: Notify multiple listeners
  - Strategy: Interchangeable algorithms
  - Command: Encapsulate as objects
- Exercise: Build system with observers
- Checkpoint: Why loose coupling matters

**Days 5-7: Advanced Patterns**
- Understand: Structural patterns (Adapter, Decorator, Facade)
- Real-world: Java Collections uses many patterns
- Exercise: Identify patterns in existing code
- Checkpoint: Can you spot pattern in unknown code?

---

### **Phase 6: Real-World Projects (7-10 days)**

**Days 1-2: E-Commerce System - Understanding**
- Read: `07-projects/advanced/ecommerce-order-system/ECommerceOrderSystem.java`
- Study: 5+ design patterns in integrated system
- Understand: Concurrency, thread pools, payment strategies
- Exercise: Trace code flow for order processing

**Days 3-5: E-Commerce System - Modification**
- Add: Support for new payment method (Stripe)
- Add: Order cancellation with notification
- Add: Search orders by customer name
- Test: Verify patterns still apply

**Days 6-10: Build Your Own Project**
- Choose: Problem that interests you
- Options:
  - Chat application (networking, concurrency)
  - Game engine (design patterns, graphics)
  - REST API server (concurrent processing)
  - File indexing system (search, data structures)
- Requirements:
  - Use 3+ data structures
  - Implement 1+ algorithm
  - Apply 2+ design patterns
  - Handle errors gracefully
  - Write clear, commented code

---

## 📊 Time Investment Summary

| Phase | Time | Topics | Projects |
|-------|------|--------|----------|
| 1: Syntax | 1 week | Variables, operators, control, methods | Calculator |
| 2: OOP | 1.5 weeks | Classes, inheritance, polymorphism, abstraction, encapsulation, exceptions | Student Management |
| 3: Data Structures | 2 weeks | Arrays, stacks, queues, linked lists, trees, heaps, hashes, graphs | Task Scheduler |
| 4: Algorithms | 1.5 weeks | Sorting, searching, DP, graph algorithms | Social Network |
| 5: Design Patterns | 1 week | Creational, behavioral, structural patterns | - |
| 6: Real Projects | 1.5 weeks | Build or modify complex systems | E-Commerce System |
| **TOTAL** | **~9-10 weeks** | **Complete Java mastery** | **5 projects** |

## ✅ Validation Checklist

After completing each phase, verify understanding:

### Phase 1: Syntax
- [ ] Explain stack vs heap
- [ ] List all operators and precedence
- [ ] Trace execution of nested loops
- [ ] Explain pass-by-value for primitives and references
- [ ] Write method with return value and parameters

### Phase 2: OOP
- [ ] Implement class with constructor
- [ ] Extend class and override method
- [ ] Upcast object and call overridden method
- [ ] Create interface with multiple implementations
- [ ] Design class with encapsulation (private fields, public methods)
- [ ] Handle exception with try-catch

### Phase 3: Data Structures
- [ ] Explain trade-offs of ArrayList vs LinkedList
- [ ] Implement own Stack/Queue
- [ ] Trace BST insertion and lookup
- [ ] Analyze time complexity of operations
- [ ] Choose correct structure for problem
- [ ] Trace BFS and DFS on graph

### Phase 4: Algorithms
- [ ] Compare sorting algorithms on data
- [ ] Explain why binary search needs sorted data
- [ ] Solve simple dynamic programming problem
- [ ] Apply BFS/DFS to find shortest path
- [ ] Recognize algorithm from problem statement

### Phase 5: Patterns
- [ ] Implement Singleton pattern
- [ ] Use Factory pattern to create objects
- [ ] Build system with Observer pattern
- [ ] Apply Strategy pattern for interchangeable algorithms
- [ ] Identify patterns in existing code

### Phase 6: Real Projects
- [ ] Design system with multiple classes
- [ ] Choose appropriate data structures
- [ ] Apply design patterns
- [ ] Handle concurrent access
- [ ] Write clear, commented code
- [ ] Test edge cases

## 🎯 Daily Study Routine

**Optimal Learning Schedule:**
- **Morning (1 hour)**: Read and understand concepts
- **Afternoon (1-2 hours)**: Write code and experiment
- **Evening (30 min)**: Review and document learning

**Study Tips:**
1. **Code Along**: Don't just read, type code yourself
2. **Modify Examples**: Change values, add features
3. **Write Comments**: Explain what each line does
4. **Debug Actively**: Use print statements and debugger
5. **Test Assumptions**: Try edge cases and variations
6. **Connect Concepts**: See how phases build on each other

## 🚀 Acceleration Strategies

**If you're experienced in another language:**
- Days 1-3: Skim syntax fundamentals
- Days 4-6: Deep dive into OOP (concepts may differ)
- Days 7-14: Accelerate through data structures and algorithms
- Total: 3-4 weeks instead of 9-10 weeks

**If you want to specialize:**
- **Web Development**: After Phase 5, learn Spring Framework
- **Big Data**: Focus on algorithms and concurrency, learn Spark/Hadoop
- **Android**: Learn Phase 1-3, then Android-specific patterns
- **Enterprise**: Master Phase 5 (patterns) and concurrency

## 📞 Getting Help

**When stuck:**
1. Re-read the explanation and comments
2. Modify a working example to understand failure
3. Add debug print statements
4. Trace execution on paper
5. Search for similar pattern in codebase
6. Post question with specific code example

**Resources:**
- Java Docs: `https://docs.oracle.com/en/java/`
- Stack Overflow: Search before asking
- LeetCode: Similar problems with discussions
- GitHub: Find open-source projects using pattern

---

**Remember**: Learning programming is like learning a language. Immerse yourself, practice daily, and gradually complexity becomes natural. Every programmer was once where you are now!

🎓 **Happy coding!**
