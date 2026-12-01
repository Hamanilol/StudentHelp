package com.smartcampus.structures;

import java.util.Comparator;

/**
 * An array-backed binary min-heap that implements the priority-queue ADT.
 * "Min" means the element the comparator ranks first is at the root, so a comparator that ranks
 * "more urgent" first gives a highest-priority-first queue.
 *
 * <p><b>How it works:</b> the tree is stored in an array; the children of index i are at 2i+1
 * and 2i+2. Insert places the item at the end and sifts it up; poll swaps the root with the last
 * item, removes it and sifts the new root down.</p>
 *
 * <p><b>Why:</b> booking and waiting-list requests must be served by priority, not arrival.
 * A heap gives O(log n) insert/remove-top, while a sorted list would pay O(n) per insert and an
 * unsorted list O(n) per removal.</p>
 *
 * <p><b>Target complexity:</b> offer, poll O(log n); peek O(1); remove(item) O(n) (needs a
 * linear search first); space O(n).</p>
 *
 * <p><b>Owner:</b> Member 3.</p>
 */
public class MinHeap<T> {

    private Object[] heap;
    private int size;
    private Comparator<? super T> comparator;

    public MinHeap(Comparator<? super T> comparator) {
        // TODO: store comparator, allocate initial array
    }

    /** Adds an item. */
    public void offer(T item) { throw new UnsupportedOperationException("TODO"); }

    /** Removes and returns the highest-priority item, or null if empty. */
    public T poll() { throw new UnsupportedOperationException("TODO"); }

    /** Returns the highest-priority item without removing it, or null if empty. */
    public T peek() { throw new UnsupportedOperationException("TODO"); }

    /** Removes a specific item (used when a waiting student cancels). @return true if found. */
    public boolean remove(T item) { throw new UnsupportedOperationException("TODO"); }

    public int size() { throw new UnsupportedOperationException("TODO"); }

    public boolean isEmpty() { throw new UnsupportedOperationException("TODO"); }

    private void siftUp(int index) { throw new UnsupportedOperationException("TODO"); }

    private void siftDown(int index) { throw new UnsupportedOperationException("TODO"); }

    private void swap(int i, int j) { throw new UnsupportedOperationException("TODO"); }

    private void grow() { throw new UnsupportedOperationException("TODO"); }
}
