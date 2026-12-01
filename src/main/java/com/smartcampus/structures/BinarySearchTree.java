package com.smartcampus.structures;

/**
 * An (unbalanced) binary search tree mapping a comparable key to a value.
 *
 * <p><b>Why a BST for categories:</b> category names are hierarchical text such as
 * "Lab/Computer" and "Lab/Chemistry". A BST keeps them sorted, so an in-order traversal lists
 * categories alphabetically with no extra sorting step. A hash table cannot do that.</p>
 *
 * <p><b>Known limitation (to be documented honestly in the report):</b> the tree is not
 * self-balancing. Inserting keys already in sorted order degrades it into a linked list
 * (height n). The mitigation is to load sample categories in a non-sorted order, and the
 * height() method lets us measure and report the real height in the complexity analysis.</p>
 *
 * <p><b>Target complexity:</b> insert/find/delete average O(log n), worst case O(n);
 * in-order traversal O(n); space O(n).</p>
 *
 * <p><b>Owner:</b> Member 2.</p>
 */
public class BinarySearchTree<K extends Comparable<K>, V> {

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> left;
        Node<K, V> right;
    }

    private Node<K, V> root;
    private int size;

    public BinarySearchTree() {
        // TODO: initialise empty tree
    }

    /** Inserts a key/value pair, replacing the value if the key already exists. */
    public void insert(K key, V value) { throw new UnsupportedOperationException("TODO"); }

    /** @return the value for the key, or null if absent. */
    public V find(K key) { throw new UnsupportedOperationException("TODO"); }

    public boolean contains(K key) { throw new UnsupportedOperationException("TODO"); }

    /** Removes the key (handles leaf, one-child and two-child cases). @return true if removed. */
    public boolean delete(K key) { throw new UnsupportedOperationException("TODO"); }

    /** @return all keys in ascending order. */
    public DynamicArray<K> inOrderKeys() { throw new UnsupportedOperationException("TODO"); }

    /** @return all values in ascending key order. */
    public DynamicArray<V> inOrderValues() { throw new UnsupportedOperationException("TODO"); }

    /** @return height of the tree (0 for an empty tree); used to report balance honestly. */
    public int height() { throw new UnsupportedOperationException("TODO"); }

    public int size() { throw new UnsupportedOperationException("TODO"); }

    public boolean isEmpty() { throw new UnsupportedOperationException("TODO"); }
}
