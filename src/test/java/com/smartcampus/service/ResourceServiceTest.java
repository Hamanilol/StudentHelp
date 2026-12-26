package com.smartcampus.service;

import com.smartcampus.model.Resource;
import com.smartcampus.model.ResourceType;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests for the component named by this class. Record the pass/fail outcome in the "Test Cases and Results" section of
 * the report.
 */
class ResourceServiceTest {

    @Test
    void addedResourceIsFoundById() {
        ResourceService service = new ResourceService();
        Resource lab = lab("L1", "Lab/Computer");
        service.addResource(lab);
        assertSame(lab, service.findById("L1"));
        assertNull(service.findById("L2"));
        assertEquals(Resource.DEFAULT_WEEKLY_SLOTS, lab.getAvailableSlots());
    }

    @Test
    void duplicateIdIsRejected() {
        ResourceService service = new ResourceService();
        service.addResource(lab("L1", "Lab/Computer"));
        assertThrows(IllegalArgumentException.class,
                () -> service.addResource(lab("L1", "Lab/Physics")));
        assertEquals(1, service.getAllResources().size());
    }

    @Test
    void removeUpdatesHashTableAndCategoryTree() {
        ResourceService service = new ResourceService();
        service.addResource(lab("L1", "Lab/Computer"));
        service.addResource(lab("L2", "Lab/Computer"));
        assertTrue(service.removeResource("L1"));
        assertNull(service.findById("L1"));
        assertEquals(1, service.getByCategory("Lab/Computer").size());
        assertTrue(service.removeResource("L2"));
        assertTrue(service.listCategories().isEmpty());
        assertFalse(service.removeResource("L2"));
    }

    @Test
    void categoriesListedAlphabetically() {
        ResourceService service = new ResourceService();
        service.addResource(lab("L1", "Lab/Physics"));
        service.addResource(lab("L2", "Lab/Chemistry"));
        service.addResource(lab("L3", "Lab/Computer"));
        assertEquals("Lab/Chemistry", service.listCategories().get(0));
        assertEquals("Lab/Computer", service.listCategories().get(1));
        assertEquals("Lab/Physics", service.listCategories().get(2));
    }

    @Test
    void returnedListsAreCopies() {
        ResourceService service = new ResourceService();
        service.addResource(lab("L1", "Lab/Computer"));
        service.getByCategory("Lab/Computer").clear();
        assertEquals(1, service.getByCategory("Lab/Computer").size());
    }

    @Test
    void sampleDataLoads() {
        ResourceService service = new ResourceService();
        service.loadSampleResources();
        assertEquals(10, service.getAllResources().size());
        assertEquals(7, service.listCategories().size());
    }

    private static Resource lab(String id, String category) {
        return new Resource(id, "Test lab", ResourceType.LAB, category, "B1", 20);
    }
}
