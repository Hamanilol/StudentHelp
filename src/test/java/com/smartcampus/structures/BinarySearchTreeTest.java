package com.smartcampus.structures;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests for the component named by this class. Record the pass/fail outcome in the "Test Cases and Results" section of
 * the report.
 */
class BinarySearchTreeTest {

    @Test
    void insertThenFindReturnsValue() {
        BinarySearchTree<Integer, String> tree = treeOf(50, 30, 70);
        assertEquals("v30", tree.find(30));
        assertNull(tree.find(99));
        tree.insert(30, "new");
        assertEquals("new", tree.find(30));
        assertEquals(3, tree.size());
    }

    @Test
    void inOrderKeysAreSorted() {
        BinarySearchTree<Integer, String> tree = treeOf(50, 30, 70, 20, 40);
        assertEquals("20 30 40 50 70", keys(tree));
    }

    @Test
    void deleteLeafNode() {
        BinarySearchTree<Integer, String> tree = treeOf(50, 30, 70);
        assertTrue(tree.delete(30));
        assertFalse(tree.delete(30));
        assertEquals("50 70", keys(tree));
    }

    @Test
    void deleteNodeWithOneChild() {
        BinarySearchTree<Integer, String> tree = treeOf(50, 30, 20);
        assertTrue(tree.delete(30));
        assertEquals("20 50", keys(tree));
        assertEquals(2, tree.height());
    }

    @Test
    void deleteNodeWithTwoChildren() {
        BinarySearchTree<Integer, String> tree = treeOf(50, 30, 70, 60, 80, 65);
        assertTrue(tree.delete(50)); // the root
        assertEquals("30 60 65 70 80", keys(tree));
        assertEquals("v60", tree.find(60));
        assertEquals(5, tree.size());
    }

    @Test
    void heightOfSortedInsertionEqualsSize() {
        BinarySearchTree<Integer, String> tree = treeOf(1, 2, 3, 4, 5);
        assertEquals(tree.size(), tree.height());
    }

    private static BinarySearchTree<Integer, String> treeOf(int... keys) {
        BinarySearchTree<Integer, String> tree = new BinarySearchTree<>();
        for (int key : keys) {
            tree.insert(key, "v" + key);
        }
        return tree;
    }

    private static String keys(BinarySearchTree<Integer, String> tree) {
        StringBuilder text = new StringBuilder();
        for (int key : tree.inOrderKeys()) {
            text.append(key).append(' ');
        }
        return text.toString().trim();
    }
}
