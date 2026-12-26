package com.smartcampus.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.smartcampus.structures.DynamicArray;
import org.junit.jupiter.api.Test;

/** Tests for {@link Route}: validation, the empty (unreachable) route and text output. */
class RouteTest {

    private static DynamicArray<String> ids(String... items) {
        DynamicArray<String> list = new DynamicArray<>();
        for (String item : items) {
            list.add(item);
        }
        return list;
    }

    @Test
    void emptyRouteReportsEmptyAndPrintsNoRouteFound() {
        Route route = new Route(ids(), 0);

        assertTrue(route.isEmpty());
        assertEquals("No route found", route.toString());
    }

    @Test
    void normalRoutePrintsArrowsAndDistance() {
        Route route = new Route(ids("LIB", "ENG", "CAF"), 350);

        assertFalse(route.isEmpty());
        assertEquals("LIB -> ENG -> CAF (350.0 m)", route.toString());
    }

    @Test
    void singleBuildingRouteHasNoArrow() {
        Route route = new Route(ids("LIB"), 0);

        assertEquals("LIB (0.0 m)", route.toString());
    }

    @Test
    void distanceIsShownWithOneDecimalPlace() {
        Route route = new Route(ids("A", "B"), 12.34);

        assertEquals("A -> B (12.3 m)", route.toString());
    }

    @Test
    void gettersReturnWhatWasStored() {
        DynamicArray<String> path = ids("A", "B");
        Route route = new Route(path, 42.5);

        assertSame(path, route.getBuildingIds());
        assertEquals(42.5, route.getTotalDistance(), 1e-9);
    }

    @Test
    void nullBuildingListIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Route(null, 10));
    }

    @Test
    void negativeDistanceIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Route(ids("A"), -1));
    }

    @Test
    void zeroDistanceIsAllowed() {
        Route route = new Route(ids("A"), 0);

        assertEquals(0, route.getTotalDistance(), 1e-9);
    }
}
