/**
 * GRAPHS DEMONSTRATION
 * 
 * This module explores:
 * - Graph representations (adjacency matrix vs list)
 * - Depth-First Search (DFS)
 * - Breadth-First Search (BFS)
 * - Shortest path algorithms
 * - Connected components
 * - Applications and trade-offs
 * 
 * KEY INSIGHT: Graphs model relationships between entities.
 * Choosing the right representation (matrix vs list) and traversal
 * algorithm impacts both memory and time complexity dramatically.
 */

import java.util.*;

public class GraphsDemo {
    
    // ========== PART 1: GRAPH REPRESENTATIONS ==========
    
    /**
     * Adjacency Matrix: 2D array where matrix[i][j] = weight of edge i→j
     * 
     * For undirected graphs: matrix[i][j] == matrix[j][i] (symmetric)
     * 
     * Pros:
     * - O(1) edge lookup: hasEdge(u, v) in constant time
     * - O(1) add/remove edge
     * - Simple code
     * 
     * Cons:
     * - O(V²) space (V = vertices), wasteful for sparse graphs
     * - O(V) to find neighbors (must scan row)
     * 
     * Best for: Dense graphs, frequent edge lookups
     */
    static class GraphMatrix {
        private int[][] matrix;
        private int vertexCount;
        
        public GraphMatrix(int vertices) {
            this.vertexCount = vertices;
            this.matrix = new int[vertices][vertices];
        }
        
        /**
         * Add edge (weight-based, 0 means no edge)
         * Time: O(1)
         */
        public void addEdge(int from, int to, int weight) {
            matrix[from][to] = weight;
        }
        
        /**
         * Remove edge
         * Time: O(1)
         */
        public void removeEdge(int from, int to) {
            matrix[from][to] = 0;
        }
        
        /**
         * Get edge weight
         * Time: O(1)
         */
        public int getEdgeWeight(int from, int to) {
            return matrix[from][to];
        }
        
        /**
         * Find all neighbors of a vertex
         * Time: O(V)
         */
        public List<Integer> getNeighbors(int vertex) {
            List<Integer> neighbors = new ArrayList<>();
            for (int i = 0; i < vertexCount; i++) {
                if (matrix[vertex][i] > 0) {
                    neighbors.add(i);
                }
            }
            return neighbors;
        }
        
        public int getVertexCount() {
            return vertexCount;
        }
    }
    
    /**
     * Adjacency List: Array of lists, each list contains neighbors
     * 
     * Typical implementation: each vertex i has a LinkedList/ArrayList
     * of adjacent vertices
     * 
     * Pros:
     * - O(V + E) space (only store actual edges)
     * - O(degree(v)) to find neighbors (fast for sparse graphs)
     * - Efficient DFS/BFS traversal
     * 
     * Cons:
     * - O(degree(v)) edge lookup (not O(1))
     * - Slightly more code
     * 
     * Best for: Sparse graphs, traversals, most real-world applications
     */
    static class GraphList {
        private List<Integer>[] adjacencyList;
        private int vertexCount;
        
        @SuppressWarnings("unchecked")
        public GraphList(int vertices) {
            this.vertexCount = vertices;
            this.adjacencyList = new ArrayList[vertices];
            for (int i = 0; i < vertices; i++) {
                adjacencyList[i] = new ArrayList<>();
            }
        }
        
        /**
         * Add edge (unweighted)
         * Time: O(1) amortized
         */
        public void addEdge(int from, int to) {
            adjacencyList[from].add(to);
        }
        
        /**
         * Add undirected edge
         * Time: O(1) amortized
         */
        public void addUndirectedEdge(int from, int to) {
            adjacencyList[from].add(to);
            adjacencyList[to].add(from);
        }
        
        /**
         * Get neighbors
         * Time: O(1) - just return the list reference
         */
        public List<Integer> getNeighbors(int vertex) {
            return adjacencyList[vertex];
        }
        
        public int getVertexCount() {
            return vertexCount;
        }
    }
    
    static void representationDemo() {
        System.out.println("=== GRAPH REPRESENTATIONS ===");
        
        System.out.println("\nADJACENCY MATRIX (V²) space):");
        GraphMatrix matrix = new GraphMatrix(4);
        matrix.addEdge(0, 1, 1);
        matrix.addEdge(0, 2, 1);
        matrix.addEdge(1, 3, 1);
        System.out.println("  Vertices: 0-3");
        System.out.println("  Edge 0→1: " + matrix.getEdgeWeight(0, 1));
        System.out.println("  Edge 0→3: " + matrix.getEdgeWeight(0, 3));
        System.out.println("  Neighbors of 0: " + matrix.getNeighbors(0));
        System.out.println("  Space: 4×4 = 16 cells (even if only 3 edges!)");
        System.out.println();
        
        System.out.println("ADJACENCY LIST (V + E) space:");
        GraphList list = new GraphList(4);
        list.addEdge(0, 1);
        list.addEdge(0, 2);
        list.addEdge(1, 3);
        System.out.println("  Vertices: 0-3");
        System.out.println("  Neighbors of 0: " + list.getNeighbors(0));
        System.out.println("  Neighbors of 1: " + list.getNeighbors(1));
        System.out.println("  Space: Only 3 edges stored efficiently");
    }
    
    // ========== PART 2: DEPTH-FIRST SEARCH (DFS) ==========
    
    /**
     * DFS: Explore graph by going as deep as possible before backtracking
     * 
     * Algorithm (recursive):
     * 1. Mark current vertex as visited
     * 2. Process current vertex
     * 3. For each unvisited neighbor, recursively DFS
     * 4. Backtrack when dead-end reached
     * 
     * Time: O(V + E) - visit each vertex once, traverse each edge once
     * Space: O(V) - visited set + recursion stack
     * 
     * Applications:
     * - Topological sort (for DAG)
     * - Cycle detection
     * - Connected components
     * - Path finding (not shortest path in unweighted graphs)
     */
    static class DFS {
        private Set<Integer> visited;
        private List<Integer> order;
        
        public DFS() {
            this.visited = new HashSet<>();
            this.order = new ArrayList<>();
        }
        
        /**
         * Recursive DFS from vertex
         * 
         * Visualization for graph: 0→1, 0→2, 1→3, 2→3
         * DFS(0):
         *   Visit 0, process 0
         *   Explore neighbor 1
         *     Visit 1, process 1
         *     Explore neighbor 3
         *       Visit 3, process 3
         *       (no unvisited neighbors, backtrack)
         *     (no more neighbors, backtrack)
         *   Explore neighbor 2
         *     Visit 2, process 2
         *     Explore neighbor 3 (already visited, skip)
         *     (no more neighbors, backtrack)
         *   (no more neighbors, done)
         * Order: [0, 1, 3, 2]
         */
        public void dfs(int vertex, GraphList graph) {
            visited.add(vertex);
            order.add(vertex);
            System.out.print("  " + vertex + " ");
            
            for (int neighbor : graph.getNeighbors(vertex)) {
                if (!visited.contains(neighbor)) {
                    dfs(neighbor, graph);
                }
            }
        }
        
        public void reset() {
            visited.clear();
            order.clear();
        }
        
        public List<Integer> getOrder() {
            return order;
        }
    }
    
    static void dfsDemo() {
        System.out.println("\n=== DEPTH-FIRST SEARCH (DFS) ===");
        
        GraphList graph = new GraphList(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        
        System.out.println("Graph edges: 0→1, 0→2, 1→3, 2→3, 3→4");
        System.out.println("DFS from 0:");
        DFS dfs = new DFS();
        dfs.dfs(0, graph);
        System.out.println("\nVisit order: " + dfs.getOrder());
        System.out.println("Characteristic: Goes deep into one branch first");
    }
    
    // ========== PART 3: BREADTH-FIRST SEARCH (BFS) ==========
    
    /**
     * BFS: Explore graph level-by-level (all distance-1, then distance-2, etc)
     * 
     * Algorithm (iterative with queue):
     * 1. Enqueue starting vertex
     * 2. While queue not empty:
     *    a. Dequeue vertex
     *    b. Mark as visited, process it
     *    c. Enqueue all unvisited neighbors
     * 
     * Time: O(V + E) - same as DFS
     * Space: O(V) - visited set + queue (max V elements)
     * 
     * Advantages over DFS:
     * - Finds shortest path in unweighted graphs
     * - Explores layer by layer (useful for level analysis)
     * - Typically uses less stack space (queue vs recursion stack)
     * 
     * Applications:
     * - Shortest path (unweighted)
     * - Level-order traversal
     * - Social network "degrees of separation"
     * - Network broadcasting
     */
    static class BFS {
        private Set<Integer> visited;
        private List<Integer> order;
        
        public BFS() {
            this.visited = new HashSet<>();
            this.order = new ArrayList<>();
        }
        
        /**
         * Iterative BFS using queue
         * 
         * Visualization for graph: 0→1, 0→2, 1→3, 2→3
         * BFS(0):
         * Queue: [0]
         *   Dequeue 0, process 0
         *   Add neighbors 1, 2 to queue
         * Queue: [1, 2]
         *   Dequeue 1, process 1
         *   Add neighbors 3 to queue (2 already visited)
         * Queue: [2, 3]
         *   Dequeue 2, process 2
         *   Add neighbors 3 to queue (already added)
         * Queue: [3]
         *   Dequeue 3, process 3
         *   Add neighbors (none or already visited)
         * Queue: []
         * Order: [0, 1, 2, 3]  <- Level-by-level
         */
        public void bfs(int startVertex, GraphList graph) {
            Queue<Integer> queue = new LinkedList<>();
            queue.add(startVertex);
            visited.add(startVertex);
            
            while (!queue.isEmpty()) {
                int vertex = queue.poll();
                order.add(vertex);
                System.out.print("  " + vertex + " ");
                
                for (int neighbor : graph.getNeighbors(vertex)) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.add(neighbor);
                    }
                }
            }
        }
        
        public void reset() {
            visited.clear();
            order.clear();
        }
        
        public List<Integer> getOrder() {
            return order;
        }
    }
    
    static void bfsDemo() {
        System.out.println("\n=== BREADTH-FIRST SEARCH (BFS) ===");
        
        GraphList graph = new GraphList(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        
        System.out.println("Graph edges: 0→1, 0→2, 1→3, 2→3, 3→4");
        System.out.println("BFS from 0:");
        BFS bfs = new BFS();
        bfs.bfs(0, graph);
        System.out.println("\nVisit order: " + bfs.getOrder());
        System.out.println("Characteristic: Explores level-by-level");
    }
    
    // ========== PART 4: SHORTEST PATH (BFS) ==========
    
    /**
     * Finding shortest path from source to target in unweighted graph
     * 
     * Algorithm:
     * - Run BFS, but also track "parent" pointer for each vertex
     * - When reaching target, backtrack through parents to reconstruct path
     * 
     * Time: O(V + E)
     * Space: O(V)
     * 
     * Why BFS and not DFS?
     * - DFS finds "a path", not necessarily shortest
     * - BFS finds shortest path by exploring layer-by-layer
     * - All vertices at distance d explored before distance d+1
     */
    static List<Integer> shortestPath(int source, int target, GraphList graph) {
        if (source == target) {
            return Arrays.asList(source);
        }
        
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        Map<Integer, Integer> parent = new HashMap<>();  // Track where we came from
        
        queue.add(source);
        visited.add(source);
        parent.put(source, -1);  // Source has no parent
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            
            for (int neighbor : graph.getNeighbors(vertex)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    parent.put(neighbor, vertex);  // Remember where we came from
                    
                    if (neighbor == target) {
                        // Found target! Reconstruct path by backtracking
                        List<Integer> path = new ArrayList<>();
                        int current = target;
                        while (current != -1) {
                            path.add(0, current);
                            current = parent.get(current);
                        }
                        return path;
                    }
                }
            }
        }
        
        return new ArrayList<>();  // No path found
    }
    
    static void shortestPathDemo() {
        System.out.println("\n=== SHORTEST PATH (BFS) ===");
        
        GraphList graph = new GraphList(6);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(3, 5);
        
        System.out.println("Graph edges: 0→1, 0→2, 1→3, 2→3, 3→4, 3→5");
        
        List<Integer> path1 = shortestPath(0, 4, graph);
        System.out.println("Shortest path 0→4: " + path1);
        
        List<Integer> path2 = shortestPath(0, 5, graph);
        System.out.println("Shortest path 0→5: " + path2);
    }
    
    // ========== PART 5: CONNECTED COMPONENTS ==========
    
    /**
     * Find all connected components (groups of vertices reachable from each other)
     * 
     * Algorithm:
     * - For each unvisited vertex, run DFS/BFS
     * - All vertices reached in that traversal form one component
     * 
     * Time: O(V + E)
     * Space: O(V)
     * 
     * Use case: Social network - find groups of connected users
     */
    static int connectedComponents(GraphList graph) {
        Set<Integer> visited = new HashSet<>();
        int componentCount = 0;
        
        for (int i = 0; i < graph.getVertexCount(); i++) {
            if (!visited.contains(i)) {
                // Start DFS from unvisited vertex
                dfsForComponent(i, graph, visited);
                componentCount++;
            }
        }
        
        return componentCount;
    }
    
    private static void dfsForComponent(int vertex, GraphList graph, Set<Integer> visited) {
        visited.add(vertex);
        for (int neighbor : graph.getNeighbors(vertex)) {
            if (!visited.contains(neighbor)) {
                dfsForComponent(neighbor, graph, visited);
            }
        }
    }
    
    static void connectedComponentsDemo() {
        System.out.println("\n=== CONNECTED COMPONENTS ===");
        
        // Create undirected graph with 2 components
        GraphList graph = new GraphList(6);
        // Component 1: 0-1-2
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(1, 2);
        // Component 2: 3-4-5
        graph.addUndirectedEdge(3, 4);
        graph.addUndirectedEdge(4, 5);
        // Vertex 2 is isolated (no edges)
        
        int components = connectedComponents(graph);
        System.out.println("Connected components: " + components);
        System.out.println("(Graph has 2 separate groups)");
    }
    
    // ========== PART 6: COMPLEXITY COMPARISON ==========
    
    static void complexityAnalysis() {
        System.out.println("\n=== GRAPH ALGORITHM COMPLEXITY ===");
        
        System.out.println("\nTraversal algorithms (from starting vertex):");
        System.out.println("  DFS:  O(V + E) time, O(V) space (recursion stack)");
        System.out.println("  BFS:  O(V + E) time, O(V) space (queue)");
        System.out.println();
        
        System.out.println("Shortest path (unweighted):");
        System.out.println("  BFS:  O(V + E) time, O(V) space");
        System.out.println("  DFS:  Does NOT guarantee shortest path");
        System.out.println();
        
        System.out.println("Connected components:");
        System.out.println("  DFS/BFS: O(V + E) time, O(V) space");
        System.out.println();
        
        System.out.println("Representation choice impact:");
        System.out.println("  DFS/BFS with adjacency list:   O(V + E) ✓ Optimal");
        System.out.println("  DFS/BFS with adjacency matrix: O(V²) even if E << V²");
    }
    
    // ========== PART 7: GRAPH APPLICATIONS ==========
    
    static void applicationsDemo() {
        System.out.println("\n=== GRAPH APPLICATIONS ===");
        
        System.out.println("\nSocial Networks:");
        System.out.println("  - Users = vertices, friendships = edges");
        System.out.println("  - BFS: Find common friends (distance 2)");
        System.out.println("  - DFS: Find friend groups");
        System.out.println();
        
        System.out.println("GPS / Maps:");
        System.out.println("  - Intersections = vertices, roads = edges");
        System.out.println("  - BFS: Shortest path (unweighted)");
        System.out.println("  - Dijkstra: Shortest path (weighted, by distance/time)");
        System.out.println();
        
        System.out.println("Web Crawling:");
        System.out.println("  - Web pages = vertices, links = edges");
        System.out.println("  - BFS: Breadth-first crawl of website");
        System.out.println("  - DFS: Deep crawl of single path");
        System.out.println();
        
        System.out.println("Compiler / Dependency Resolution:");
        System.out.println("  - Modules = vertices, imports = edges");
        System.out.println("  - Topological sort: Order modules for compilation");
        System.out.println("  - Cycle detection: Check for circular dependencies");
        System.out.println();
        
        System.out.println("Game AI / Maze Solving:");
        System.out.println("  - Board positions = vertices, moves = edges");
        System.out.println("  - BFS: Find shortest solution");
        System.out.println("  - DFS: Explore all possible moves");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        representationDemo();
        dfsDemo();
        bfsDemo();
        shortestPathDemo();
        connectedComponentsDemo();
        complexityAnalysis();
        applicationsDemo();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ Adjacency matrix: O(V²) space, O(1) edge lookup");
        System.out.println("✓ Adjacency list: O(V+E) space, O(degree) edge lookup");
        System.out.println("✓ DFS: Goes deep first, uses recursion or stack");
        System.out.println("✓ BFS: Goes level-by-level, uses queue");
        System.out.println("✓ BFS finds shortest path in unweighted graphs");
        System.out.println("✓ Both DFS/BFS: O(V+E) time for traversal");
        System.out.println("✓ Use adjacency list for sparse graphs (most real-world)");
        System.out.println("=".repeat(60));
    }
}
