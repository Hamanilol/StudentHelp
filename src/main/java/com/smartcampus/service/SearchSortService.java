package com.smartcampus.service;

import com.smartcampus.model.Resource;
import com.smartcampus.structures.DynamicArray;

/**
 * Feature 5 - Search and Sort.
 *
 * <p><b>How it works:</b> takes a snapshot of all resources from {@link ResourceService} and
 * applies the generic algorithms: linear search for flexible filters, merge sort for ordering, and
 * binary search for exact lookups on an array that has just been sorted by that key.</p>
 *
 * <p><b>Design decision:</b> sorting works on a <i>copy</i> so the hash table and BST are never
 * reordered or corrupted.</p>
 *
 * <p><b>Owner:</b> Member 4.</p>
 */
public class SearchSortService {

    private ResourceService resourceService;

    public SearchSortService(ResourceService resourceService) {
        // TODO: assign service
    }

    /** Linear search: resources whose name contains the text (case-insensitive). */
    public DynamicArray<Resource> searchByName(String text) { throw new UnsupportedOperationException("TODO"); }

    /** Linear search: resources with at least {@code minCapacity} seats. */
    public DynamicArray<Resource> filterByMinCapacity(int minCapacity) { throw new UnsupportedOperationException("TODO"); }

    /** Sorts a copy of all resources with merge sort. */
    public DynamicArray<Resource> sortBy(SortCriterion criterion) { throw new UnsupportedOperationException("TODO"); }

    /** Sorts by capacity, then binary-searches for a resource with exactly this capacity. */
    public Resource findByExactCapacity(int capacity) { throw new UnsupportedOperationException("TODO"); }
}
