package com.smartcampus.structures;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A singly linked list with head and tail references.
 *
 * <p><b>How it works:</b> each {@code Node} stores a value and a reference to the next node.
 * Keeping a tail reference makes adding at both ends O(1).</p>
 *
 * <p><b>Why:</b> used for graph adjacency lists, where each vertex has a small set of neighbours
 * that is iterated, never accessed by index. A linked list avoids the resize-and-copy cost of
 * an array.</p>
 *
 * <p><b>Rules:</b> null values are allowed. {@link #removeFirst} on an empty list throws
 * {@link NoSuchElementException}. Do not change the list while iterating over it.</p>
 *
 * <p><b>Complexity:</b> addFirst/addLast/removeFirst O(1); remove(value)/contains O(n);
 * space O(n).</p>
 *
 * <p><b>Owner:</b> Member 2.</p>
 */
public class SinglyLinkedList<T> implements Iterable<T> {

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

    public SinglyLinkedList() {
        // An empty list has no head or tail.
    }

    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = node;
        }
        size++;
    }

    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    public T removeFirst() {
        if (head == null) {
            throw new NoSuchElementException("The list is empty");
        }
        T value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return value;
    }

    /** Removes the first node equal to {@code value}. @return true if something was removed. */
    public boolean remove(T value) {
        Node<T> previous = null;
        for (Node<T> n = head; n != null; previous = n, n = n.next) {
            if (matches(n.value, value)) {
                if (previous == null) {
                    head = n.next;
                } else {
                    previous.next = n.next;
                }
                if (n == tail) {
                    tail = previous;
                }
                size--;
                return true;
            }
        }
        return false;
    }

    public boolean contains(T value) {
        for (Node<T> n = head; n != null; n = n.next) {
            if (matches(n.value, value)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }
                T value = current.value;
                current = current.next;
                return value;
            }
        };
    }

    private boolean matches(T stored, T wanted) {
        return stored == null ? wanted == null : stored.equals(wanted);
    }
}
