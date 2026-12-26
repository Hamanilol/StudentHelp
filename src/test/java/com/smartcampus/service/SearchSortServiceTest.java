package com.smartcampus.service;

import com.smartcampus.model.Resource;
import com.smartcampus.model.ResourceType;
import com.smartcampus.structures.DynamicArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SearchSortServiceTest {

    private ResourceService resources;
    private SearchSortService service;

    // runs before every test: three resources with 50, 20 and 30 seats
    @BeforeEach
    void setUp() {
        resources = new ResourceService();
        resources.addResource(new Resource("R1", "Computer Lab", ResourceType.LAB, "Lab/Computer", "B1", 50));
        resources.addResource(new Resource("R2", "Study Room", ResourceType.STUDY_ROOM, "Study/Group", "B1", 20));
        resources.addResource(new Resource("R3", "Physics lab", ResourceType.LAB, "Lab/Physics", "B2", 30));
        service = new SearchSortService(resources);
    }

    @Test
    void searchByNameIsCaseInsensitive() {
        assertEquals(2, service.searchByName("LAB").size());
    }

    @Test
    void filterByMinCapacity() {
        DynamicArray<Resource> matches = service.filterByMinCapacity(30);
        assertEquals(2, matches.size());
        for (Resource r : matches) {
            assertTrue(r.getCapacity() >= 30);
        }
    }

    @Test
    void sortByCapacityDoesNotModifyOriginalIndexes() {
        String before = ids(resources.getAllResources());
        DynamicArray<Resource> sorted = service.sortBy(SortCriterion.CAPACITY);
        assertEquals("R2 R3 R1 ", ids(sorted));
        assertEquals(before, ids(resources.getAllResources()));
    }

    @Test
    void findByExactCapacity() {
        assertEquals("R3", service.findByExactCapacity(30).getId());
        assertNull(service.findByExactCapacity(99));
    }

    // joins the resource ids so their order can be compared
    private String ids(DynamicArray<Resource> list) {
        String result = "";
        for (Resource r : list) {
            result += r.getId() + " ";
        }
        return result;
    }
}
