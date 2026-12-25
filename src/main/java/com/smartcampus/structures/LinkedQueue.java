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
import java.util.Objects;

public class LinkedQueue<T> {

    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public LinkedQueue() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void enqueue(T value) {
        Objects.requireNonNull(value, "value must not be null");
        Node<T> node = new Node<>(value);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    /** Removes and returns the front item; throws IllegalStateException if empty. */
    public T dequeue() {
        if (head == null) {
            throw new IllegalStateException("Queue is empty");
        }
        T value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    /** Returns the front item without removing it; throws IllegalStateException if empty. */
    public T peek() {
        if (head == null) {
            throw new IllegalStateException("Queue is empty");
        }
        return head.value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
