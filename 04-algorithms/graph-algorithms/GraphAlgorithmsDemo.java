/**
 * GRAPH ALGORITHMS DEMONSTRATION
 * 
 * This module explores:
 * - Dijkstra's shortest path algorithm
 * - Floyd-Warshall all-pairs shortest path
 * - Topological sorting
 * - Minimum Spanning Tree (Kruskal's algorithm)
 * - Prim's algorithm for MST
 * 
 * KEY INSIGHT: Graph algorithms enable finding optimal paths, detecting
 * cycles, and building minimum trees. These are foundations for navigation,
 * networking, and optimization problems.
 */

import java.util.*;

public class GraphAlgorithmsDemo {
    
    // ========== PART 1: DIJKSTRA'S ALGORITHM ==========
    
    /**
     * Problem: Find shortest path from source to all other vertices
     * 
     * Constraints: Non-negative edge weights (breaks with negative weights)
     * 
     * Algorithm:
     * 1. Initialize distances: source = 0, others = infinity
     * 2. While unvisited vertices exist:
     *    a. Pick unvisited vertex with minimum distance
     *    b. For each neighbor:
     *       If distance[neighbor] > distance[current] + edge_weight:
     *         Update distance[neighbor]
     * 
     * Why it works:
     * - Once a vertex is visited, its distance is final (no negative weights)
     * - Each step picks the closest unvisited vertex
     * - All shorter paths must go through already-visited vertices
     * 
     * Time: O(V²) with simple implementation, O((V+E) log V) with heap
     * Space: O(V)
     * 
     * Example:
     * Graph: 1 --5-- 2
     *        |       |
     *        2       3
     *        |       |
     *        3 --1-- 4
     * 
     * From vertex 1:
     * Initial: distances = {1:0, 2:∞, 3:∞, 4:∞}
     * Pick 1: Update 2=5, 3=2
     *   distances = {1:0, 2:5, 3:2, 4:∞}
     * Pick 3: Update 4=3 (2+1)
     *   distances = {1:0, 2:5, 3:2, 4:3}
     * Pick 4: No updates
     * Pick 2: No updates (5 > 3+3=6? No, use existing)
     */
    static class DijkstraResult {
        public int[] distances;
        public int[] parents;
        
        public DijkstraResult(int[] distances, int[] parents) {
            this.distances = distances;
            this.parents = parents;
        }
    }
    
    static DijkstraResult dijkstra(int[][] graph, int source) {
        int n = graph.length;
        int[] distances = new int[n];
        int[] parents = new int[n];
        boolean[] visited = new boolean[n];
        
        // Initialize
        for (int i = 0; i < n; i++) {
            distances[i] = Integer.MAX_VALUE;
            parents[i] = -1;
        }
        distances[source] = 0;
        
        // Process n-1 vertices (source is already processed)
        for (int count = 0; count < n - 1; count++) {
            // Find unvisited vertex with minimum distance
            int u = -1;
            int minDist = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && distances[i] < minDist) {
                    u = i;
                    minDist = distances[i];
                }
            }
            
            if (u == -1 || distances[u] == Integer.MAX_VALUE) {
                break;  // No more reachable vertices
            }
            
            visited[u] = true;
            
            // Update distances to neighbors
            for (int v = 0; v < n; v++) {
                if (graph[u][v] > 0 && !visited[v]) {
                    if (distances[u] + graph[u][v] < distances[v]) {
                        distances[v] = distances[u] + graph[u][v];
                        parents[v] = u;
                    }
                }
            }
        }
        
        return new DijkstraResult(distances, parents);
    }
    
    static void dijkstraDemo() {
        System.out.println("=== DIJKSTRA'S SHORTEST PATH ===");
        
        // Graph represented as adjacency matrix (0 = no edge)
        int[][] graph = {
            {0, 5, 0, 2, 0},  // 0: to 1(5), 3(2)
            {5, 0, 3, 0, 0},  // 1: to 0(5), 2(3)
            {0, 3, 0, 1, 6},  // 2: to 1(3), 3(1), 4(6)
            {2, 0, 1, 0, 4},  // 3: to 0(2), 2(1), 4(4)
            {0, 0, 6, 4, 0}   // 4: to 2(6), 3(4)
        };
        
        int source = 0;
        DijkstraResult result = dijkstra(graph, source);
        
        System.out.println("Shortest paths from vertex " + source + ":");
        for (int i = 0; i < result.distances.length; i++) {
            if (result.distances[i] == Integer.MAX_VALUE) {
                System.out.println("  To " + i + ": unreachable");
            } else {
                System.out.println("  To " + i + ": " + result.distances[i]);
            }
        }
    }
    
    // ========== PART 2: FLOYD-WARSHALL ALGORITHM ==========
    
    /**
     * Problem: Find shortest paths between ALL pairs of vertices
     * 
     * Works with: Negative edges (but not negative cycles)
     * 
     * Algorithm:
     * For each intermediate vertex k:
     *   For each vertex i:
     *     For each vertex j:
     *       dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])
     * 
     * Idea: Consider paths using only vertices 0..k as intermediate
     * 
     * Step 0: Paths not using any intermediate vertex (direct edges)
     * Step 1: Paths using vertex 0 as intermediate
     * Step 2: Paths using vertices 0,1 as intermediate
     * ...
     * Step n: Paths using all vertices as intermediate (shortest)
     * 
     * Time: O(V³) - three nested loops
     * Space: O(V²) - distance matrix
     * 
     * Comparison:
     * - Dijkstra from each vertex: O(V² log V) with heap, O(V³) with simple
     * - Floyd-Warshall: O(V³) always
     * - Best choice depends on graph density and negative edges
     */
    static int[][] floydWarshall(int[][] graph) {
        int n = graph.length;
        int[][] dist = new int[n][n];
        
        // Copy graph to distance matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = graph[i][j];
                if (i != j && dist[i][j] == 0) {
                    dist[i][j] = Integer.MAX_VALUE / 2;  // "Infinity"
                }
            }
        }
        
        // Try each vertex as intermediate
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // Path through k might be shorter
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
        
        return dist;
    }
    
    static void floydWarshallDemo() {
        System.out.println("\n=== FLOYD-WARSHALL ALL-PAIRS SHORTEST PATH ===");
        
        int INF = Integer.MAX_VALUE / 2;
        int[][] graph = {
            {0, 5, INF, 2},
            {5, 0, 3, INF},
            {INF, 3, 0, 1},
            {2, INF, 1, 0}
        };
        
        int[][] distances = floydWarshall(graph);
        
        System.out.println("Shortest paths between all pairs:");
        for (int i = 0; i < distances.length; i++) {
            for (int j = 0; j < distances.length; j++) {
                if (distances[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(distances[i][j] + "   ");
                }
            }
            System.out.println();
        }
    }
    
    // ========== PART 3: TOPOLOGICAL SORT ==========
    
    /**
     * Problem: Order vertices of DAG (Directed Acyclic Graph) so that
     * for every edge u→v, u comes before v
     * 
     * Use case: Task scheduling, dependency resolution
     * 
     * Algorithm (DFS-based):
     * 1. Do DFS from all unvisited vertices
     * 2. When leaving vertex (after visiting all neighbors), add to stack
     * 3. Pop from stack for topological order
     * 
     * Why it works:
     * - Edge u→v: u added to stack after v (recursion returns from v first)
     * - So v popped before u (v comes before u in topological order)
     * 
     * Time: O(V + E)
     * Space: O(V)
     * 
     * Example DAG: 5→2, 5→0, 4→0, 4→1, 2→3, 3→1
     * 
     * One topological order: [5, 4, 2, 3, 1, 0]
     * (can have multiple valid orders)
     */
    static class TopologicalSort {
        private List<Integer>[] graph;
        private boolean[] visited;
        private Stack<Integer> stack;
        
        @SuppressWarnings("unchecked")
        public TopologicalSort(int vertices) {
            graph = new ArrayList[vertices];
            visited = new boolean[vertices];
            stack = new Stack<>();
            for (int i = 0; i < vertices; i++) {
                graph[i] = new ArrayList<>();
            }
        }
        
        public void addEdge(int from, int to) {
            graph[from].add(to);
        }
        
        private void dfs(int vertex) {
            visited[vertex] = true;
            
            // Visit all neighbors first
            for (int neighbor : graph[vertex]) {
                if (!visited[neighbor]) {
                    dfs(neighbor);
                }
            }
            
            // After visiting all neighbors, add to stack
            stack.push(vertex);
        }
        
        public List<Integer> getTopologicalOrder() {
            // DFS from all unvisited vertices
            for (int i = 0; i < visited.length; i++) {
                if (!visited[i]) {
                    dfs(i);
                }
            }
            
            // Pop from stack for topological order
            List<Integer> result = new ArrayList<>();
            while (!stack.isEmpty()) {
                result.add(stack.pop());
            }
            return result;
        }
    }
    
    static void topologicalSortDemo() {
        System.out.println("\n=== TOPOLOGICAL SORT ===");
        
        TopologicalSort topo = new TopologicalSort(6);
        topo.addEdge(5, 2);
        topo.addEdge(5, 0);
        topo.addEdge(4, 0);
        topo.addEdge(4, 1);
        topo.addEdge(2, 3);
        topo.addEdge(3, 1);
        
        System.out.println("DAG edges: 5→2, 5→0, 4→0, 4→1, 2→3, 3→1");
        System.out.println("Topological order: " + topo.getTopologicalOrder());
        System.out.println("(For each edge u→v, u appears before v)");
    }
    
    // ========== PART 4: MINIMUM SPANNING TREE - KRUSKAL'S ALGORITHM ==========
    
    /**
     * Problem: Find tree connecting all vertices with minimum total weight
     * 
     * Key properties:
     * - Tree: V vertices, V-1 edges, connected, no cycles
     * - Spanning: Connects all V vertices
     * - Minimum: Sum of edge weights is minimum
     * 
     * Kruskal's Algorithm (Greedy):
     * 1. Sort edges by weight (ascending)
     * 2. For each edge in sorted order:
     *    If edge connects two different components:
     *      Add edge to MST
     *      Merge components
     * 3. Stop when tree has V-1 edges
     * 
     * Uses Union-Find (Disjoint Set Union) for component tracking
     * 
     * Time: O(E log E) for sorting
     * Space: O(V)
     * 
     * Why greedy works:
     * - Adding lightest edge that doesn't create cycle is optimal
     * - (Proof by exchange argument)
     */
    static class Edge implements Comparable<Edge> {
        int u, v, weight;
        
        public Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }
        
        @Override
        public int compareTo(Edge other) {
            return Integer.compare(this.weight, other.weight);
        }
    }
    
    static class UnionFind {
        private int[] parent, rank;
        
        public UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        
        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);  // Path compression
            }
            return parent[x];
        }
        
        public boolean union(int x, int y) {
            int px = find(x), py = find(y);
            if (px == py) return false;  // Already in same set
            
            // Union by rank
            if (rank[px] < rank[py]) {
                parent[px] = py;
            } else if (rank[px] > rank[py]) {
                parent[py] = px;
            } else {
                parent[py] = px;
                rank[px]++;
            }
            return true;
        }
    }
    
    static List<Edge> kruskalMST(int vertices, List<Edge> edges) {
        Collections.sort(edges);  // Sort by weight
        UnionFind uf = new UnionFind(vertices);
        List<Edge> mst = new ArrayList<>();
        
        for (Edge edge : edges) {
            if (uf.union(edge.u, edge.v)) {
                mst.add(edge);
                if (mst.size() == vertices - 1) {
                    break;  // MST complete (V-1 edges)
                }
            }
        }
        
        return mst;
    }
    
    static void kruskalDemo() {
        System.out.println("\n=== KRUSKAL'S MINIMUM SPANNING TREE ===");
        
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1, 4));
        edges.add(new Edge(0, 2, 2));
        edges.add(new Edge(1, 2, 1));
        edges.add(new Edge(1, 3, 5));
        edges.add(new Edge(2, 3, 8));
        edges.add(new Edge(2, 4, 10));
        edges.add(new Edge(3, 4, 2));
        
        List<Edge> mst = kruskalMST(5, edges);
        
        System.out.println("MST edges (total weight = " + 
            mst.stream().mapToInt(e -> e.weight).sum() + "):");
        for (Edge e : mst) {
            System.out.println("  " + e.u + " - " + e.v + ": " + e.weight);
        }
    }
    
    // ========== PART 5: MINIMUM SPANNING TREE - PRIM'S ALGORITHM ==========
    
    /**
     * Algorithm (alternative to Kruskal):
     * 1. Start with arbitrary vertex in MST
     * 2. While MST doesn't include all vertices:
     *    Find minimum weight edge connecting MST to outside vertex
     *    Add it to MST
     * 
     * Time: O(V²) simple, O((V+E) log V) with heap
     * Space: O(V)
     * 
     * Prim's vs Kruskal:
     * - Prim: Builds one connected tree
     * - Kruskal: Builds forest, merges components
     * - Prim better for dense graphs
     * - Kruskal better for sparse graphs
     */
    static List<Edge> primMST(int[][] graph) {
        int n = graph.length;
        boolean[] inMST = new boolean[n];
        List<Edge> mst = new ArrayList<>();
        
        inMST[0] = true;  // Start with vertex 0
        
        while (mst.size() < n - 1) {
            int minWeight = Integer.MAX_VALUE;
            int u = -1, v = -1;
            
            // Find minimum edge from MST to outside
            for (int i = 0; i < n; i++) {
                if (inMST[i]) {
                    for (int j = 0; j < n; j++) {
                        if (!inMST[j] && graph[i][j] > 0) {
                            if (graph[i][j] < minWeight) {
                                minWeight = graph[i][j];
                                u = i;
                                v = j;
                            }
                        }
                    }
                }
            }
            
            if (u == -1) break;  // No more edges
            
            inMST[v] = true;
            mst.add(new Edge(u, v, minWeight));
        }
        
        return mst;
    }
    
    static void primDemo() {
        System.out.println("\n=== PRIM'S MINIMUM SPANNING TREE ===");
        
        int[][] graph = {
            {0, 4, 2, 0, 0},
            {4, 0, 1, 5, 0},
            {2, 1, 0, 8, 10},
            {0, 5, 8, 0, 2},
            {0, 0, 10, 2, 0}
        };
        
        List<Edge> mst = primMST(graph);
        
        System.out.println("MST edges (total weight = " + 
            mst.stream().mapToInt(e -> e.weight).sum() + "):");
        for (Edge e : mst) {
            System.out.println("  " + e.u + " - " + e.v + ": " + e.weight);
        }
    }
    
    // ========== PART 6: COMPLEXITY COMPARISON ==========
    
    static void complexityAnalysis() {
        System.out.println("\n=== GRAPH ALGORITHM COMPLEXITY ===");
        
        System.out.println("Shortest Path (single source):");
        System.out.println("  Dijkstra:        O((V+E) log V) with heap - non-negative edges");
        System.out.println("  Bellman-Ford:    O(VE) - handles negative edges");
        System.out.println();
        
        System.out.println("All-Pairs Shortest Path:");
        System.out.println("  Floyd-Warshall: O(V³) - simple, handles negative edges");
        System.out.println("  Dijkstra × V:   O(V(V+E) log V) - for sparse graphs");
        System.out.println();
        
        System.out.println("Topological Sort:");
        System.out.println("  DFS-based:      O(V+E)");
        System.out.println("  Kahn's algo:    O(V+E)");
        System.out.println();
        
        System.out.println("Minimum Spanning Tree:");
        System.out.println("  Kruskal:        O(E log E) - good for sparse");
        System.out.println("  Prim:           O(V²) simple, O((V+E) log V) with heap");
    }
    
    // ========== MAIN ==========
    
    public static void main(String[] args) {
        dijkstraDemo();
        floydWarshallDemo();
        topologicalSortDemo();
        kruskalDemo();
        primDemo();
        complexityAnalysis();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("KEY TAKEAWAYS:");
        System.out.println("=".repeat(60));
        System.out.println("✓ Dijkstra: Single-source shortest path, non-negative edges");
        System.out.println("✓ Floyd-Warshall: All-pairs shortest path, O(V³)");
        System.out.println("✓ Topological sort: DAG ordering for dependency resolution");
        System.out.println("✓ MST: Minimum spanning tree by Kruskal or Prim");
        System.out.println("✓ Greedy works for MST (Kruskal) but not shortest path");
        System.out.println("✓ Choice of algorithm depends on graph properties");
        System.out.println("=".repeat(60));
    }
}
