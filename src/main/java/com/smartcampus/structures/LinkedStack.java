package com.smartcampus.structures;

/**
 * A LIFO stack built on linked nodes.
 *
 * <p><b>Why:</b> the navigation history needs "go back to the previous route", which is exactly
 * last-in-first-out. Linked nodes give O(1) push/pop with no resizing. The stack has its own
 * private node class (rather than reusing {@link SinglyLinkedList}) so it can be built and tested
 * independently of other members' work.</p>
 *
 * <p><b>Target complexity:</b> push, pop, peek O(1); space O(n).</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class LinkedStack<T> {

    private static class Node<T> {
        T value;
        Node<T> next;
    }

    private Node<T> top;
    private int size;

    public LinkedStack() {
        // TODO: initialise empty stack
    }

    public void push(T value) { throw new UnsupportedOperationException("TODO"); }

    /** Removes and returns the top item; throws IllegalStateException if empty. */
    public T pop() { throw new UnsupportedOperationException("TODO"); }

    /** Returns the top item without removing it; throws IllegalStateException if empty. */
    public T peek() { throw new UnsupportedOperationException("TODO"); }

    public boolean isEmpty() { throw new UnsupportedOperationException("TODO"); }

    public int size() { throw new UnsupportedOperationException("TODO"); }

    public void clear() { throw new UnsupportedOperationException("TODO"); }
}
