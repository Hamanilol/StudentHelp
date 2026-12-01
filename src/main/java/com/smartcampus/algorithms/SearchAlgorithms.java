package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import java.util.Comparator;
import java.util.function.Predicate;

/**
 * Linear and binary search over {@link DynamicArray}.
 *
 * <p><b>Why both:</b></p>
 * <ul>
 *   <li><b>Linear search</b> works on unsorted data and any condition (name contains "lab",
 *       capacity at least 30, free this afternoon). It must look at every item.</li>
 *   <li><b>Binary search</b> halves the search range each step but only works on data already
 *       sorted by the same key. It is used for exact lookups after sorting (e.g. exact capacity).</li>
 * </ul>
 * Using both lets the report compare them with measured timings.
 *
 * <p><b>Target complexity:</b> linear O(n) time, O(1) extra space (O(k) for k results);
 * binary O(log n) time, O(1) space.</p>
 *
 * <p><b>Owner:</b> Member 4.</p>
 */
public class SearchAlgorithms {

    private SearchAlgorithms() { }

    /** @return every element that satisfies the condition, in original order. */
    public static <T> DynamicArray<T> linearSearch(DynamicArray<T> data, Predicate<T> condition) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Precondition: {@code sortedData} is sorted according to {@code comparator}.
     * @return index of a matching element, or -1 if none exists
     */
    public static <T> int binarySearch(DynamicArray<T> sortedData, T key, Comparator<? super T> comparator) {
        throw new UnsupportedOperationException("TODO");
    }
}
