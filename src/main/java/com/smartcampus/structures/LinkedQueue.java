package com.smartcampus.structures;

/**
 * A FIFO queue built on linked nodes with head and tail pointers.
 *
 * <p><b>Why:</b> student booking requests arrive over time and must be processed in arrival
 * order. A linked queue gives O(1) enqueue and dequeue (an array-based queue would need a
 * circular buffer or O(n) shifting). Like {@link LinkedStack}, it owns its node class so it has
 * no dependency on other members' code.</p>
 *
 * <p><b>Target complexity:</b> enqueue, dequeue, peek O(1); space O(n).</p>
 *
 * <p><b>Owner:</b> Member 3.</p>
 */
public class LinkedQueue<T> {

    private static class Node<T> {
        T value;
        Node<T> next;
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public LinkedQueue() {
        // TODO: initialise empty queue
    }

    public void enqueue(T value) { throw new UnsupportedOperationException("TODO"); }

    /** Removes and returns the front item; throws IllegalStateException if empty. */
    public T dequeue() { throw new UnsupportedOperationException("TODO"); }

    /** Returns the front item without removing it; throws IllegalStateException if empty. */
    public T peek() { throw new UnsupportedOperationException("TODO"); }

    public boolean isEmpty() { throw new UnsupportedOperationException("TODO"); }

    public int size() { throw new UnsupportedOperationException("TODO"); }
}
