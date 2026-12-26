package com.smartcampus.structures;

/*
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
