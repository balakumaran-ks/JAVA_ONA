package com.javalearning.projects.intermediate;

import java.util.*;

/**
 * INTERMEDIATE PROJECT: Social Network Graph Analyzer
 * 
 * PURPOSE: Implement graph data structure and traversal algorithms
 * Integrates: Graph representation, BFS, DFS, algorithms, analysis
 * 
 * CONCEPTS DEMONSTRATED:
 * - Graph data structure (adjacency list representation)
 * - Breadth-First Search (BFS): shortest path
 * - Depth-First Search (DFS): comprehensive traversal
 * - Collections (HashMap, HashSet, Queue, Stack)
 * - Time complexity analysis of algorithms
 * 
 * TIME COMPLEXITY:
 * - Build graph: O(V + E) where V = vertices, E = edges
 * - BFS: O(V + E) - visit each vertex and edge once
 * - DFS: O(V + E) - visit each vertex and edge once
 * - Shortest path: O(V + E) - using BFS
 * 
 * GRAPH TERMINOLOGY:
 * - Vertex: person/node in network
 * - Edge: connection between two people
 * - Path: sequence of connected vertices
 * - Connected component: group of vertices reachable from each other
 * 
 * REAL-WORLD USE:
 * - Social networks (finding friends of friends, recommendations)
 * - Google Maps (shortest path for routing)
 * - Internet routing (determine best path for packets)
 * - Recommendation systems
 * 
 * REPRESENTATION: Adjacency List
 * Map<String, List<String>>
 * "Alice" -> ["Bob", "Charlie"]
 * "Bob" -> ["Alice", "Diana"]
 * etc.
 * 
 * WHY ADJACENCY LIST:
 * - Space: O(V + E) - efficient for sparse graphs
 * - Access: O(1 + degree) - find all connections
 * - Iteration: Natural for traversal algorithms
 * 
 * ALTERNATIVE: Adjacency Matrix (better for dense graphs)
 */
public class SocialNetworkAnalyzer {
    
    private Map<String, Set<String>> graph;  // User connections
    
    public SocialNetworkAnalyzer() {
        graph = new HashMap<>();
    }
    
    public static void main(String[] args) {
        System.out.println("===== SOCIAL NETWORK ANALYZER =====");
        System.out.println("Demonstrates: Graph, BFS, DFS, Traversal Algorithms\n");
        
        SocialNetworkAnalyzer analyzer = new SocialNetworkAnalyzer();
        
        // Build sample network
        buildSampleNetwork(analyzer);
        
        // Demonstrate algorithms
        demonstrateAlgorithms(analyzer);
    }
    
    private static void buildSampleNetwork(SocialNetworkAnalyzer analyzer) {
        System.out.println("Building sample social network...\n");
        
        // Add connections (undirected: if A connected to B, B connected to A)
        analyzer.addConnection("Alice", "Bob");
        analyzer.addConnection("Alice", "Charlie");
        analyzer.addConnection("Bob", "Diana");
        analyzer.addConnection("Charlie", "Eve");
        analyzer.addConnection("Diana", "Eve");
        analyzer.addConnection("Diana", "Frank");
        analyzer.addConnection("Eve", "Frank");
        
        // Second component
        analyzer.addConnection("George", "Heidi");
        analyzer.addConnection("Heidi", "Ivan");
        
        analyzer.printNetwork();
    }
    
    private static void demonstrateAlgorithms(SocialNetworkAnalyzer analyzer) {
        // BFS: Shortest path
        System.out.println("\n===== BREADTH-FIRST SEARCH (BFS) =====");
        System.out.println("Finding friends within distance from Alice:");
        List<String> bfsResult = analyzer.bfs("Alice");
        System.out.println("Visited order: " + bfsResult);
        
        // DFS: All reachable users
        System.out.println("\n===== DEPTH-FIRST SEARCH (DFS) =====");
        System.out.println("Finding all reachable users from Alice:");
        List<String> dfsResult = analyzer.dfs("Alice");
        System.out.println("Visited order: " + dfsResult);
        
        // Shortest path
        System.out.println("\n===== SHORTEST PATH =====");
        List<String> shortestPath = analyzer.findShortestPath("Alice", "Frank");
        if (shortestPath != null) {
            System.out.println("Path from Alice to Frank: " + shortestPath);
            System.out.println("Distance: " + (shortestPath.size() - 1) + " steps");
        } else {
            System.out.println("No path exists from Alice to Frank");
        }
        
        // Connected components
        System.out.println("\n===== CONNECTED COMPONENTS =====");
        List<Set<String>> components = analyzer.findConnectedComponents();
        System.out.println("Network has " + components.size() + " separate communities:");
        for (int i = 0; i < components.size(); i++) {
            System.out.println("  Community " + (i + 1) + ": " + components.get(i));
        }
    }
    
    /**
     * Add bidirectional connection (both users follow each other).
     * 
     * TIME: O(1) amortized - HashMap.put() and HashSet.add()
     */
    public void addConnection(String user1, String user2) {
        // Ensure both users exist in graph
        graph.putIfAbsent(user1, new HashSet<>());
        graph.putIfAbsent(user2, new HashSet<>());
        
        // Add bidirectional edge
        graph.get(user1).add(user2);
        graph.get(user2).add(user1);
    }
    
    /**
     * BFS: Breadth-First Search.
     * 
     * ALGORITHM:
     * 1. Start at source vertex
     * 2. Visit all neighbors (distance 1)
     * 3. Visit all unvisited neighbors of those (distance 2)
     * 4. Continue level by level
     * 
     * TIME: O(V + E) - visit each vertex and edge once
     * SPACE: O(V) - queue and visited set
     * 
     * USE: Finding shortest path, level-order traversal
     */
    public List<String> bfs(String start) {
        List<String> visited = new ArrayList<>();
        Set<String> visitedSet = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        
        if (!graph.containsKey(start)) {
            System.out.println("User not found");
            return visited;
        }
        
        queue.add(start);
        visitedSet.add(start);
        
        while (!queue.isEmpty()) {
            String user = queue.poll();
            visited.add(user);
            
            // Visit all unvisited neighbors
            for (String neighbor : graph.get(user)) {
                if (!visitedSet.contains(neighbor)) {
                    visitedSet.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        
        return visited;
    }
    
    /**
     * DFS: Depth-First Search.
     * 
     * ALGORITHM:
     * 1. Start at source vertex
     * 2. Go deep into graph following one path
     * 3. Backtrack when no more unvisited neighbors
     * 4. Explore other paths
     * 
     * TIME: O(V + E) - visit each vertex and edge once
     * SPACE: O(V) - recursion stack and visited set
     * 
     * USE: Finding connected components, topological sort, cycle detection
     */
    public List<String> dfs(String start) {
        List<String> visited = new ArrayList<>();
        Set<String> visitedSet = new HashSet<>();
        
        if (!graph.containsKey(start)) {
            System.out.println("User not found");
            return visited;
        }
        
        dfsHelper(start, visitedSet, visited);
        return visited;
    }
    
    private void dfsHelper(String user, Set<String> visited, List<String> result) {
        visited.add(user);
        result.add(user);
        
        // Recursively visit all unvisited neighbors
        for (String neighbor : graph.get(user)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited, result);
            }
        }
    }
    
    /**
     * Find shortest path between two users using BFS.
     * 
     * TIME: O(V + E)
     * SPACE: O(V)
     * 
     * RETURNS: List representing shortest path, or null if no path
     */
    public List<String> findShortestPath(String start, String end) {
        if (!graph.containsKey(start) || !graph.containsKey(end)) {
            return null;
        }
        
        Map<String, String> parent = new HashMap<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        
        queue.add(start);
        visited.add(start);
        parent.put(start, null);
        
        while (!queue.isEmpty()) {
            String user = queue.poll();
            
            if (user.equals(end)) {
                // Reconstruct path
                List<String> path = new ArrayList<>();
                String current = end;
                while (current != null) {
                    path.add(0, current);
                    current = parent.get(current);
                }
                return path;
            }
            
            for (String neighbor : graph.get(user)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parent.put(neighbor, user);
                    queue.add(neighbor);
                }
            }
        }
        
        return null;  // No path exists
    }
    
    /**
     * Find all connected components using DFS.
     * 
     * CONNECTED COMPONENT: Set of vertices reachable from each other
     * 
     * TIME: O(V + E)
     * SPACE: O(V)
     */
    public List<Set<String>> findConnectedComponents() {
        List<Set<String>> components = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        
        for (String user : graph.keySet()) {
            if (!visited.contains(user)) {
                Set<String> component = new HashSet<>();
                dfsComponent(user, visited, component);
                components.add(component);
            }
        }
        
        return components;
    }
    
    private void dfsComponent(String user, Set<String> visited, Set<String> component) {
        visited.add(user);
        component.add(user);
        
        for (String neighbor : graph.get(user)) {
            if (!visited.contains(neighbor)) {
                dfsComponent(neighbor, visited, component);
            }
        }
    }
    
    /**
     * Print network structure.
     */
    public void printNetwork() {
        System.out.println("Network structure:");
        for (String user : graph.keySet()) {
            System.out.println(user + " -> " + graph.get(user));
        }
    }
}
