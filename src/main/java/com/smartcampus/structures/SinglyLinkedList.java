package com.smartcampus.structures;

import java.util.Iterator;

/**
 * A singly linked list with head and tail references.
 *
 * <p><b>How it works:</b> each {@code Node} stores a value and a reference to the next node.
 * Keeping a tail reference makes adding at both ends O(1).</p>
 *
 * <p><b>Why:</b> used for graph adjacency lists, where each vertex has a small, constantly
 * changing set of neighbours that is only ever iterated, never accessed by index. A linked list
 * avoids the resize-and-copy cost of an array for thousands of tiny lists.</p>
 *
 * <p><b>Target complexity:</b> addFirst/addLast/removeFirst O(1); remove(value)/contains O(n).</p>
 *
 * <p><b>Owner:</b> Member 2 (Sprint 1 priority - other members depend on it).</p>
 */
public class SinglyLinkedList<T> implements Iterable<T> {

    private static class Node<T> {
        T value;
        Node<T> next;
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public SinglyLinkedList() {
        // TODO: initialise empty list
    }

    public void addFirst(T value) { throw new UnsupportedOperationException("TODO"); }

    public void addLast(T value) { throw new UnsupportedOperationException("TODO"); }

    public T removeFirst() { throw new UnsupportedOperationException("TODO"); }

    /** Removes the first node equal to {@code value}. @return true if something was removed. */
    public boolean remove(T value) { throw new UnsupportedOperationException("TODO"); }

    public boolean contains(T value) { throw new UnsupportedOperationException("TODO"); }

    public int size() { throw new UnsupportedOperationException("TODO"); }

    public boolean isEmpty() { throw new UnsupportedOperationException("TODO"); }

    @Override
    public Iterator<T> iterator() { throw new UnsupportedOperationException("TODO"); }
}
