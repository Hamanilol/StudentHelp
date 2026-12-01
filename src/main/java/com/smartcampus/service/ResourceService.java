package com.smartcampus.service;

import com.smartcampus.model.Resource;
import com.smartcampus.structures.BinarySearchTree;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.HashTable;

/**
 * Feature 2 - Resource Management.
 *
 * <p><b>How it works:</b> two indexes are kept in step. The primary index is a {@link HashTable}
 * keyed by resource id for O(1) lookup. The secondary index is a {@link BinarySearchTree} keyed by
 * category name whose values are the resources in that category, giving sorted category listings.
 * Every add or remove must update both indexes.</p>
 *
 * <p><b>Owner:</b> Member 2.</p>
 */
public class ResourceService {

    private HashTable<String, Resource> resourcesById;
    private BinarySearchTree<String, DynamicArray<Resource>> categoryTree;

    public ResourceService() {
        // TODO: initialise indexes
    }

    /** Adds to both indexes; rejects duplicate ids. */
    public void addResource(Resource resource) { throw new UnsupportedOperationException("TODO"); }

    /** Removes from both indexes. @return true if the resource existed. */
    public boolean removeResource(String resourceId) { throw new UnsupportedOperationException("TODO"); }

    /** O(1) average lookup, or null if unknown. */
    public Resource findById(String resourceId) { throw new UnsupportedOperationException("TODO"); }

    /** @return all resources in one category (empty array if the category is unknown). */
    public DynamicArray<Resource> getByCategory(String category) { throw new UnsupportedOperationException("TODO"); }

    /** @return category names in alphabetical order (BST in-order traversal). */
    public DynamicArray<String> listCategories() { throw new UnsupportedOperationException("TODO"); }

    /** @return every resource; feeds the search and sort service. */
    public DynamicArray<Resource> getAllResources() { throw new UnsupportedOperationException("TODO"); }

    public void loadSampleResources() { throw new UnsupportedOperationException("TODO"); }
}
