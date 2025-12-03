package com.javalearning.datastructures;

/**
 * Binary Search Tree (BST) implementation.
 * 
 * PROPERTIES:
 * - For each node: left subtree < node < right subtree
 * - Enables binary search on sorted data
 * 
 * TIME COMPLEXITY (balanced tree):
 * - Search: O(log n) - cut search space in half each level
 * - Insert: O(log n) - search for position, then insert
 * - Delete: O(log n) - similar to search
 * 
 * WORST CASE (unbalanced tree - like linked list):
 * - All operations: O(n) - tree becomes linear chain
 * - Example: Insert sorted sequence 1,2,3,4,5 produces right-only tree
 * 
 * SPACE COMPLEXITY: O(n) for nodes + O(h) for recursion stack
 * where h is height (log n for balanced, n for unbalanced)
 * 
 * REAL WORLD: Used for:
 * - Database indices (with B-trees)
 * - Expression parsing
 * - Autocomplete (trie variant)
 * - File systems (directory structure)
 * 
 * NOTE: Production systems use AVL trees or Red-Black trees for guaranteed O(log n)
 */
public class BinarySearchTree<T extends Comparable<T>> {
    private TreeNode<T> root;
    
    public BinarySearchTree() {
        root = null;
    }
    
    /**
     * Insert element into BST.
     * TIME: O(log n) average, O(n) worst case
     */
    public void insert(T value) {
        root = insertHelper(root, value);
    }
    
    private TreeNode<T> insertHelper(TreeNode<T> node, T value) {
        if (node == null) {
            return new TreeNode<>(value);
        }
        
        int comparison = value.compareTo(node.value);
        if (comparison < 0) {
            node.left = insertHelper(node.left, value);
        } else if (comparison > 0) {
            node.right = insertHelper(node.right, value);
        }
        // If equal, don't insert (no duplicates)
        
        return node;
    }
    
    /**
     * Search for element in BST.
     * TIME: O(log n) average, O(n) worst case
     */
    public boolean search(T value) {
        return searchHelper(root, value);
    }
    
    private boolean searchHelper(TreeNode<T> node, T value) {
        if (node == null) {
            return false;
        }
        
        int comparison = value.compareTo(node.value);
        if (comparison < 0) {
            return searchHelper(node.left, value);
        } else if (comparison > 0) {
            return searchHelper(node.right, value);
        } else {
            return true;  // Found
        }
    }
    
    /**
     * In-order traversal (left, root, right) produces sorted sequence.
     */
    public void inOrder() {
        inOrderHelper(root);
        System.out.println();
    }
    
    private void inOrderHelper(TreeNode<T> node) {
        if (node != null) {
            inOrderHelper(node.left);
            System.out.print(node.value + " ");
            inOrderHelper(node.right);
        }
    }
    
    private static class TreeNode<T> {
        T value;
        TreeNode<T> left;
        TreeNode<T> right;
        
        TreeNode(T value) {
            this.value = value;
            left = null;
            right = null;
        }
    }
}
