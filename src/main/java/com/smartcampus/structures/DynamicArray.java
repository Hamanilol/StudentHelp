package com.smartcampus.structures;

import java.util.Iterator;

/**
 * A resizable array (our own "ArrayList").
 *
 * <p><b>How it works:</b> items live in a plain {@code Object[]}. When the array is full a new
 * array of double the size is allocated and the items are copied across.</p>
 *
 * <p><b>Why:</b> random access by index is O(1) and appending is amortised O(1). It is the
 * general-purpose list used for result sets, graph vertex lists and anything that is sorted or
 * binary-searched (which require index access).</p>
 *
 * <p><b>Target complexity:</b> get/set O(1); add at end amortised O(1); insert/remove in the
 * middle O(n); space O(n).</p>
 *
 * <p><b>Owner:</b> Member 4 (Sprint 1 priority - other members depend on it).</p>
 */
public class DynamicArray<T> implements Iterable<T> {

    private Object[] elements;
    private int size;

    public DynamicArray() {
        // TODO: allocate initial capacity
    }

    public DynamicArray(int initialCapacity) {
        // TODO: allocate the given capacity
    }

    /** Appends an element to the end. */
    public void add(T element) { throw new UnsupportedOperationException("TODO"); }

    /** Inserts an element at {@code index}, shifting later elements right. */
    public void add(int index, T element) { throw new UnsupportedOperationException("TODO"); }

    public T get(int index) { throw new UnsupportedOperationException("TODO"); }

    public void set(int index, T element) { throw new UnsupportedOperationException("TODO"); }

    /** Removes and returns the element at {@code index}, shifting later elements left. */
    public T remove(int index) { throw new UnsupportedOperationException("TODO"); }

    /** @return index of the first equal element, or -1 if absent. */
    public int indexOf(T element) { throw new UnsupportedOperationException("TODO"); }

    public boolean contains(T element) { throw new UnsupportedOperationException("TODO"); }

    public int size() { throw new UnsupportedOperationException("TODO"); }

    public boolean isEmpty() { throw new UnsupportedOperationException("TODO"); }

    public void clear() { throw new UnsupportedOperationException("TODO"); }

    @Override
    public Iterator<T> iterator() { throw new UnsupportedOperationException("TODO"); }

    /** Doubles the capacity when the array is full. */
    private void grow() { throw new UnsupportedOperationException("TODO"); }

    /** Throws IndexOutOfBoundsException when the index is invalid. */
    private void checkIndex(int index) { throw new UnsupportedOperationException("TODO"); }
}
