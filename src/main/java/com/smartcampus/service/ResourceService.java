package com.smartcampus.service;

import com.smartcampus.model.Resource;
import com.smartcampus.model.ResourceType;
import com.smartcampus.structures.BinarySearchTree;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.HashTable;

/**
 * Feature 2 - Resource Management.
 *
 * <p><b>How it works:</b> two indexes are kept in step. The primary index is a {@link HashTable}
 * keyed by resource id for O(1) lookup. The secondary index is a {@link BinarySearchTree} keyed by
 * category name whose values are the resources in that category, giving sorted category listings.
 * Every add or remove updates both indexes. Methods that return lists return copies, so callers
 * cannot put the two indexes out of step. A category is deleted when its last resource is.</p>
 *
 * <p><b>Complexity</b> (c categories, m resources in one category, n resources): findById O(1)
 * average; addResource O(1) average + O(log c); removeResource O(log c + m) average;
 * getByCategory O(log c + m); listCategories O(c); getAllResources O(c + n). The O(log c)
 * terms become O(c) if the tree is unbalanced.</p>
 *
 * <p><b>Owner:</b> Member 2.</p>
 */
public class ResourceService {

    private final HashTable<String, Resource> resourcesById;
    private final BinarySearchTree<String, DynamicArray<Resource>> categoryTree;

    public ResourceService() {
        resourcesById = new HashTable<>();
        categoryTree = new BinarySearchTree<>();
    }

    /** Adds to both indexes; rejects duplicate ids. */
    public void addResource(Resource resource) {
        if (resource == null) {
            throw new IllegalArgumentException("Resource must not be null");
        }
        if (resourcesById.containsKey(resource.getId())) {
            throw new IllegalArgumentException("Duplicate resource id: " + resource.getId());
        }
        resourcesById.put(resource.getId(), resource);
        DynamicArray<Resource> group = categoryTree.find(resource.getCategory());
        if (group == null) {
            group = new DynamicArray<>();
            categoryTree.insert(resource.getCategory(), group);
        }
        group.add(resource);
    }

    /** Removes from both indexes. @return true if the resource existed. */
    public boolean removeResource(String resourceId) {
        Resource resource = findById(resourceId);
        if (resource == null) {
            return false;
        }
        resourcesById.remove(resourceId);
        DynamicArray<Resource> group = categoryTree.find(resource.getCategory());
        group.remove(group.indexOf(resource));
        if (group.isEmpty()) {
            categoryTree.delete(resource.getCategory());
        }
        return true;
    }

    /** O(1) average lookup, or null if unknown. */
    public Resource findById(String resourceId) {
        return resourceId == null ? null : resourcesById.get(resourceId);
    }

    /** @return all resources in one category (empty array if the category is unknown). */
    public DynamicArray<Resource> getByCategory(String category) {
        DynamicArray<Resource> result = new DynamicArray<>();
        DynamicArray<Resource> group = category == null ? null : categoryTree.find(category);
        if (group != null) {
            for (Resource resource : group) {
                result.add(resource);
            }
        }
        return result;
    }

    /** @return category names in alphabetical order (BST in-order traversal). */
    public DynamicArray<String> listCategories() {
        return categoryTree.inOrderKeys();
    }

    /** @return every resource, grouped by category; feeds the search and sort service. */
    public DynamicArray<Resource> getAllResources() {
        DynamicArray<Resource> result = new DynamicArray<>(resourcesById.size());
        for (DynamicArray<Resource> group : categoryTree.inOrderValues()) {
            for (Resource resource : group) {
                result.add(resource);
            }
        }
        return result;
    }

    /**
     * Loads made-up demonstration data; call once on an empty service. Categories are added in a
     * non-alphabetical order so that the category tree stays reasonably bushy.
     */
    public void loadSampleResources() {
        add("LAB-B2-101", "Programming Lab", ResourceType.LAB, "Lab/Computer", "B2", 30);
        add("CR-B1-201", "Lecture Hall A", ResourceType.CLASSROOM, "Classroom/Lecture", "B1", 120);
        add("SR-B3-001", "Group Room 1", ResourceType.STUDY_ROOM, "Study Room/Group", "B3", 8);
        add("CR-B1-105", "Seminar Room 1", ResourceType.CLASSROOM, "Classroom/Seminar", "B1", 35);
        add("SR-B3-010", "Silent Pod", ResourceType.STUDY_ROOM, "Study Room/Silent", "B3", 1);
        add("LAB-B4-012", "Chemistry Lab", ResourceType.LAB, "Lab/Chemistry", "B4", 24);
        add("LAB-B4-020", "Physics Lab", ResourceType.LAB, "Lab/Physics", "B4", 28);
        add("LAB-B2-102", "Networking Lab", ResourceType.LAB, "Lab/Computer", "B2", 25);
        add("CR-B5-110", "Lecture Hall B", ResourceType.CLASSROOM, "Classroom/Lecture", "B5", 90);
        add("SR-B5-003", "Group Room 2", ResourceType.STUDY_ROOM, "Study Room/Group", "B5", 6);
    }

    private void add(String id, String name, ResourceType type, String category,
                     String buildingId, int capacity) {
        addResource(new Resource(id, name, type, category, buildingId, capacity));
    }
}
