package com.smartcampus.structures;

/**
 * An (unbalanced) binary search tree mapping a comparable key to a value.
 *
 * <p><b>Why a BST for categories:</b> category names are hierarchical text such as
 * "Lab/Computer" and "Lab/Chemistry". A BST keeps them sorted, so an in-order traversal lists
 * categories alphabetically with no extra sorting step. A hash table cannot do that.</p>
 *
 * <p><b>Why no recursion:</b> a tree fed sorted keys becomes as tall as it is large, and
 * recursion on such a tree can overflow the call stack. Every operation here uses loops.</p>
 *
 * <p><b>Known limitation:</b> the tree is not self-balancing. Inserting keys in sorted order
 * degrades it into a linked list (height n).</p>
 *
 * <p><b>Complexity:</b> insert/find/delete average O(log n) for random insertion order, worst
 * case O(n); in-order traversal and height O(n); space O(n).</p>
 *
 * <p><b>Owner:</b> Member 2.</p>
 */
public class BinarySearchTree<K extends Comparable<K>, V> {

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> left;
        Node<K, V> right;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node<K, V> root;
    private int size;

    public BinarySearchTree() {
        // An empty tree has no root.
    }

    /** Inserts a key/value pair, replacing the value if the key already exists. */
    public void insert(K key, V value) {
        requireKey(key);
        Node<K, V> parent = null;
        Node<K, V> current = root;
        int comparison = 0;
        while (current != null) {
            comparison = key.compareTo(current.key);
            if (comparison == 0) {
                current.value = value;
                return;
            }
            parent = current;
            current = comparison < 0 ? current.left : current.right;
        }
        Node<K, V> node = new Node<>(key, value);
        if (parent == null) {
            root = node;
        } else if (comparison < 0) {
            parent.left = node;
        } else {
            parent.right = node;
        }
        size++;
    }

    /** @return the value for the key, or null if absent. */
    public V find(K key) {
        Node<K, V> node = findNode(key);
        return node == null ? null : node.value;
    }

    public boolean contains(K key) {
        return findNode(key) != null;
    }

    /** Removes the key (handles leaf, one-child and two-child cases). @return true if removed. */
    public boolean delete(K key) {
        requireKey(key);
        Node<K, V> parent = null;
        Node<K, V> current = root;
        while (current != null) {
            int comparison = key.compareTo(current.key);
            if (comparison == 0) {
                break;
            }
            parent = current;
            current = comparison < 0 ? current.left : current.right;
        }
        if (current == null) {
            return false;
        }
        if (current.left != null && current.right != null) {
            // Two children: copy the next-larger entry here, then remove that node instead.
            Node<K, V> successorParent = current;
            Node<K, V> successor = current.right;
            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }
            current.key = successor.key;
            current.value = successor.value;
            parent = successorParent;
            current = successor;
        }
        // The node to unlink now has at most one child.
        Node<K, V> child = current.left != null ? current.left : current.right;
        if (parent == null) {
            root = child;
        } else if (parent.left == current) {
            parent.left = child;
        } else {
            parent.right = child;
        }
        size--;
        return true;
    }

    /** @return all keys in ascending order. */
    public DynamicArray<K> inOrderKeys() {
        DynamicArray<Node<K, V>> nodes = inOrderNodes();
        DynamicArray<K> keys = new DynamicArray<>(nodes.size());
        for (Node<K, V> node : nodes) {
            keys.add(node.key);
        }
        return keys;
    }

    /** @return all values in ascending key order. */
    public DynamicArray<V> inOrderValues() {
        DynamicArray<Node<K, V>> nodes = inOrderNodes();
        DynamicArray<V> values = new DynamicArray<>(nodes.size());
        for (Node<K, V> node : nodes) {
            values.add(node.value);
        }
        return values;
    }

    /** @return height of the tree in nodes (0 for an empty tree). */
    public int height() {
        int height = 0;
        DynamicArray<Node<K, V>> level = new DynamicArray<>();
        if (root != null) {
            level.add(root);
        }
        while (!level.isEmpty()) {
            height++;
            DynamicArray<Node<K, V>> nextLevel = new DynamicArray<>();
            for (Node<K, V> node : level) {
                if (node.left != null) {
                    nextLevel.add(node.left);
                }
                if (node.right != null) {
                    nextLevel.add(node.right);
                }
            }
            level = nextLevel;
        }
        return height;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private Node<K, V> findNode(K key) {
        requireKey(key);
        Node<K, V> current = root;
        while (current != null) {
            int comparison = key.compareTo(current.key);
            if (comparison == 0) {
                return current;
            }
            current = comparison < 0 ? current.left : current.right;
        }
        return null;
    }

    /** In-order walk using an explicit stack (the end of the array is the top). */
    private DynamicArray<Node<K, V>> inOrderNodes() {
        DynamicArray<Node<K, V>> result = new DynamicArray<>(size);
        DynamicArray<Node<K, V>> stack = new DynamicArray<>();
        Node<K, V> current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.add(current);
                current = current.left;
            }
            Node<K, V> node = stack.remove(stack.size() - 1);
            result.add(node);
            current = node.right;
        }
        return result;
    }

    private void requireKey(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key must not be null");
        }
    }
}
