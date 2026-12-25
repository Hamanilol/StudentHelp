package com.smartcampus.service;

import com.smartcampus.algorithms.MergeSort;
import com.smartcampus.algorithms.ResourceComparators;
import com.smartcampus.algorithms.SearchAlgorithms;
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

    //  sorts by the chosen option, either capacity or popularity or availabilty //
    public DynamicArray<Resource> sortBy(SortCriterion criterion) {
        // copies the array first so the original list keeps its order
        DynamicArray<Resource> all = resourceService.getAllResources();
        DynamicArray<Resource> copy = new DynamicArray<>();
        for (int i = 0; i < all.size(); i++) {
            copy.add(all.get(i));
        }

        if (criterion == SortCriterion.CAPACITY) {
            MergeSort.sort(copy, ResourceComparators.byCapacity());
        } else if (criterion == SortCriterion.AVAILABILITY) {
            MergeSort.sort(copy, ResourceComparators.byAvailability());
        } else {
            MergeSort.sort(copy, ResourceComparators.byPopularity());
        }
        return copy;
    }

// finds a resource with exactly the entered amount of seats //
    public Resource findByExactCapacity(int capacity) {
        DynamicArray<Resource> sorted = sortBy(SortCriterion.CAPACITY);
        if (sorted.isEmpty()|| capacity <= 0) {
            return null;
        }

        // binary search compares resources, so make one with the wanted capacity
        Resource first = sorted.get(0);
        Resource key = new Resource(first.getId(), first.getName(), first.getType(),
                first.getCategory(), first.getBuildingId(), capacity);

        int index = SearchAlgorithms.binarySearch(sorted, key, ResourceComparators.byCapacity());
        if (index == -1) {
            return null;
        }
        return sorted.get(index);
    }
}
