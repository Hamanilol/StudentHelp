package com.smartcampus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.smartcampus.model.Building;
import com.smartcampus.model.Route;
import com.smartcampus.structures.DynamicArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link NavigationService} using the built-in sample campus. Expected values were
 * worked out by hand from the pathway lengths in {@code loadSampleMap()}:
 * ADM to GYM is 620 m by ADM-LIB-ENG-SCI-GYM, but only 3 hops (650 m) by ADM-CAF-SCI-GYM.
 */
class NavigationServiceTest {

    private static final double DELTA = 1e-9;

    private NavigationService service;

    @BeforeEach
    void loadCampus() {
        service = new NavigationService();
        service.loadSampleMap();
    }

    private static String text(Route route) {
        StringBuilder text = new StringBuilder();
        for (String id : route.getBuildingIds()) {
            if (text.length() > 0) {
                text.append(",");
            }
            text.append(id);
        }
        return text.toString();
    }

    // ---- buildings and pathways ----

    @Test
    void sampleMapHasEightBuildingsInInsertionOrder() {
        DynamicArray<Building> all = service.listBuildings();

        assertEquals(8, all.size());
        assertEquals("ADM", all.get(0).getId());
        assertEquals("ANX", all.get(7).getId());
    }

    @Test
    void getBuildingFindsKnownAndReturnsNullForUnknown() {
        assertEquals("Library", service.getBuilding("LIB").getName());
        assertNull(service.getBuilding("XXX"));
    }

    @Test
    void duplicateBuildingIdIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addBuilding(new Building("LIB", "Another Library", "")));
    }

    @Test
    void nullBuildingIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.addBuilding(null));
    }

    @Test
    void loadingTheSampleMapTwiceFails() {
        assertThrows(IllegalArgumentException.class, () -> service.loadSampleMap());
    }

    @Test
    void pathwayToUnknownBuildingIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.addPathway("LIB", "XXX", 10));
        assertThrows(IllegalArgumentException.class, () -> service.addPathway("XXX", "LIB", 10));
    }

    @Test
    void negativePathwayLengthIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.addPathway("LIB", "GYM", -5));
    }

    @Test
    void newPathwayCanBeWalkedBothWays() {
        service.addPathway("ANX", "GYM", 40);

        assertEquals(40, service.findShortestRoute("ANX", "GYM").getTotalDistance(), DELTA);
        assertEquals(40, service.findShortestRoute("GYM", "ANX").getTotalDistance(), DELTA);
    }

    // ---- shortest route (Dijkstra) ----

    @Test
    void shortestRouteIsRecordedInHistory() {
        Route route = service.findShortestRoute("ADM", "GYM");

        assertEquals("ADM,LIB,ENG,SCI,GYM", text(route));
        assertEquals(620, route.getTotalDistance(), DELTA);
        assertTrue(service.hasHistory());
    }

    @Test
    void shortestRouteIsTheSameInBothDirections() {
        assertEquals(620, service.findShortestRoute("GYM", "ADM").getTotalDistance(), DELTA);
    }

    @Test
    void directNeighbourRoute() {
        Route route = service.findShortestRoute("ADM", "LIB");

        assertEquals("ADM,LIB", text(route));
        assertEquals(120, route.getTotalDistance(), DELTA);
    }

    @Test
    void shortestRoutePicksTheCheapestOfSeveralOptions() {
        // ADM-CAF is 200 m direct; the detour ADM-LIB-CAF is 120 + 90 = 210, so direct wins.
        assertEquals(200, service.findShortestRoute("ADM", "CAF").getTotalDistance(), DELTA);
        // ADM to SCI: ADM-CAF-SCI = 400, ADM-LIB-ENG-SCI = 370.
        Route route = service.findShortestRoute("ADM", "SCI");
        assertEquals("ADM,LIB,ENG,SCI", text(route));
        assertEquals(370, route.getTotalDistance(), DELTA);
    }

    // ---- fewest stops (BFS) ----

    @Test
    void fewestStopsRouteUsesBfs() {
        Route route = service.findFewestStopsRoute("ADM", "GYM");

        assertEquals("ADM,CAF,SCI,GYM", text(route));
        assertEquals(3, route.getBuildingIds().size() - 1);   // 3 hops
        assertEquals(650, route.getTotalDistance(), DELTA);   // a real distance, not 0
        assertTrue(service.hasHistory());
    }

    @Test
    void shortestAndFewestStopsGiveDifferentAnswersForAdmToGym() {
        Route shortest = service.findShortestRoute("ADM", "GYM");
        Route fewest = service.findFewestStopsRoute("ADM", "GYM");

        assertTrue(shortest.getTotalDistance() < fewest.getTotalDistance());
        assertTrue(shortest.getBuildingIds().size() > fewest.getBuildingIds().size());
    }

    // ---- unreachable and invalid input ----

    @Test
    void unreachableBuildingGivesEmptyRouteAndIsNotRecorded() {
        Route shortest = service.findShortestRoute("ADM", "ANX");
        Route fewest = service.findFewestStopsRoute("ADM", "ANX");

        assertTrue(shortest.isEmpty());
        assertTrue(fewest.isEmpty());
        assertEquals("No route found", shortest.toString());
        assertFalse(service.hasHistory());
    }

    @Test
    void routeFromTheIsolatedBuildingIsAlsoEmpty() {
        assertTrue(service.findShortestRoute("ANX", "LIB").isEmpty());
        assertTrue(service.findFewestStopsRoute("ANX", "LIB").isEmpty());
    }

    @Test
    void unknownBuildingThrowsForBothRouteTypes() {
        assertThrows(IllegalArgumentException.class, () -> service.findShortestRoute("ADM", "XXX"));
        assertThrows(IllegalArgumentException.class, () -> service.findShortestRoute("XXX", "ADM"));
        assertThrows(IllegalArgumentException.class, () -> service.findFewestStopsRoute("ADM", "XXX"));
        assertThrows(IllegalArgumentException.class, () -> service.findShortestRoute(null, "ADM"));
        assertFalse(service.hasHistory());
    }

    @Test
    void sameStartAndEndGivesZeroLengthRoute() {
        // Documented behaviour: a one-building route at 0 m, and it is recorded.
        Route route = service.findShortestRoute("LIB", "LIB");

        assertEquals("LIB", text(route));
        assertEquals(0, route.getTotalDistance(), DELTA);
        assertTrue(service.hasHistory());
    }

    // ---- history (stack) ----

    @Test
    void newServiceHasNoHistory() {
        assertFalse(new NavigationService().hasHistory());
    }

    @Test
    void goBackReturnsMostRecentRouteFirst() {
        Route first = service.findShortestRoute("ADM", "LIB");
        Route second = service.findShortestRoute("ADM", "GYM");
        Route third = service.findFewestStopsRoute("ADM", "GYM");

        assertSame(third, service.goBack());
        assertSame(second, service.goBack());
        assertSame(first, service.goBack());
        assertFalse(service.hasHistory());
    }

    @Test
    void goBackWithEmptyHistoryThrows() {
        assertThrows(IllegalStateException.class, () -> service.goBack());
    }

    @Test
    void goBackAfterUnreachableSearchStillReturnsEarlierRoute() {
        Route reachable = service.findShortestRoute("ADM", "LIB");
        service.findShortestRoute("ADM", "ANX");   // not recorded

        assertSame(reachable, service.goBack());
        assertFalse(service.hasHistory());
    }
}
