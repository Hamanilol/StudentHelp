package com.smartcampus.service;

import com.smartcampus.model.Resource;
import com.smartcampus.structures.DynamicArray;

/**
 *
 * <p>
 * <b>Owner:Yassine</b> Member 4.</p>
 */
public class SearchSortService {

    private ResourceService resourceService;

    public SearchSortService(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

  // searches resources by name //
    public DynamicArray<Resource> searchByName(String text) {
        DynamicArray<Resource> all = resourceService.getAllResources();
        DynamicArray<Resource> matches = new DynamicArray<>();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getName().toLowerCase().contains(text.toLowerCase())) {
                matches.add(all.get(i));
            }
        }
        return matches; 
    }

// finds resources with enough seats to at least fit the number of people given //
    public DynamicArray<Resource> filterByMinCapacity(int minCapacity) {
        DynamicArray<Resource> all = resourceService.getAllResources();
        DynamicArray<Resource> matches = new DynamicArray<>();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getCapacity() >= minCapacity) {
                matches.add(all.get(i));
            }
        }
        return matches;
    }

    /**
     * Sorts a copy of all resources with merge sort.
     */
    public DynamicArray<Resource> sortBy(SortCriterion criterion) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Sorts by capacity, then binary-searches for a resource with exactly this
     * capacity.
     */
    public Resource findByExactCapacity(int capacity) {
        throw new UnsupportedOperationException("TODO");
    }
}
