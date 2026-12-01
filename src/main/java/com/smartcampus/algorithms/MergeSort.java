package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import java.util.Comparator;

/**
 * Merge sort for {@link DynamicArray}.
 *
 * <p><b>Why merge sort rather than quick sort:</b></p>
 * <ul>
 *   <li><b>Stable:</b> equal elements keep their order, so a user can sort by capacity and then
 *       by availability and still see capacity order inside ties.</li>
 *   <li><b>Guaranteed O(n log n):</b> quick sort can degrade to O(n^2) on already-sorted
 *       resource lists, which are common here.</li>
 *   <li>Trade-off: needs O(n) extra space for the temporary array.</li>
 * </ul>
 *
 * <p><b>Target complexity:</b> time O(n log n) in best, average and worst cases; space O(n).</p>
 *
 * <p><b>Owner:</b> Member 4.</p>
 */
public class MergeSort {

    private MergeSort() { }

    /** Sorts the array in place using the comparator. */
    public static <T> void sort(DynamicArray<T> data, Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Recursively sorts data[low..high]. */
    private static <T> void mergeSort(DynamicArray<T> data, DynamicArray<T> temp,
                                      Comparator<? super T> comparator, int low, int high) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Merges the two sorted halves data[low..mid] and data[mid+1..high]. */
    private static <T> void merge(DynamicArray<T> data, DynamicArray<T> temp,
                                  Comparator<? super T> comparator, int low, int mid, int high) {
        throw new UnsupportedOperationException("TODO");
    }
}
