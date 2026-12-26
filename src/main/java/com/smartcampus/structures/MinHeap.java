package com.smartcampus.structures;

import java.util.Comparator;

/*
 * <p><b>Owner:</b> Member 3.</p>
 */
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

public class MinHeap<T> {

    private static final int DEFAULT_CAPACITY = 16;

    private Object[] heap;
    private int size;
    private Comparator<? super T> comparator;

    public MinHeap(Comparator<? super T> comparator) {
        this.comparator = Objects.requireNonNull(comparator, "comparator must not be null");
        this.heap = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /** Adds an item. */
    public void offer(T item) {
        Objects.requireNonNull(item, "item must not be null");
        if (size == heap.length) {
            grow();
        }
        heap[size] = item;
        siftUp(size);
        size++;
    }

    /** Removes and returns the highest-priority item, or null if empty. */
    @SuppressWarnings("unchecked")
    public T poll() {
        if (size == 0) {
            return null;
        }
        T top = (T) heap[0];
        size--;
        if (size > 0) {
            heap[0] = heap[size];
            heap[size] = null;
            siftDown(0);
        } else {
            heap[0] = null;
        }
        return top;
    }

    /** Returns the highest-priority item without removing it, or null if empty. */
    @SuppressWarnings("unchecked")
    public T peek() {
        return size == 0 ? null : (T) heap[0];
    }

    /** Removes a specific item (used when a waiting student cancels). @return true if found. */
    @SuppressWarnings("unchecked")
    public boolean remove(T item) {
        if (item == null) {
            return false;
        }
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (item.equals(heap[i])) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return false;
        }

        size--;
        if (index == size) {
            heap[size] = null;
            return true;
        }

        T moved = (T) heap[size];
        heap[size] = null;
        heap[index] = moved;
        siftDown(index);
        if (heap[index] == moved) {
            siftUp(index);
        }
        return true;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (comparator.compare((T) heap[index], (T) heap[parent]) >= 0) {
                break;
            }
            swap(index, parent);
            index = parent;
        }
    }

    @SuppressWarnings("unchecked")
    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = left + 1;
            int smallest = index;

            if (left < size && comparator.compare((T) heap[left], (T) heap[smallest]) < 0) {
                smallest = left;
            }
            if (right < size && comparator.compare((T) heap[right], (T) heap[smallest]) < 0) {
                smallest = right;
            }
            if (smallest == index) {
                break;
            }
            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {
        Object temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    private void grow() {
        int newCapacity = heap.length + (heap.length >> 1);
        if (newCapacity <= heap.length) {
            newCapacity = heap.length + 1;
        }
        heap = Arrays.copyOf(heap, newCapacity);
    }
}
