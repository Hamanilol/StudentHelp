package com.smartcampus.service;

import com.smartcampus.algorithms.BreadthFirstSearch;
import com.smartcampus.algorithms.Dijkstra;
import com.smartcampus.model.Building;
import com.smartcampus.model.Route;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import com.smartcampus.structures.HashTable;
import com.smartcampus.structures.LinkedStack;

/**
 * Feature 1 - Campus Map Navigation.
 *
 * <p><b>How it works:</b> buildings are vertices and pathways are weighted, two-way edges in a
 * {@link Graph}. Building details are looked up by id in a {@link HashTable}. Dijkstra gives the
 * shortest walk, BFS the fewest stops. Every route found is pushed onto a {@link LinkedStack}.</p>
 *
 * <p><b>Rules:</b></p>
 * <ul>
 *   <li>Building ids are unique; adding a duplicate id throws IllegalArgumentException.</li>
 *   <li>Only non-empty routes are recorded in the history (an unreachable result is not).</li>
 *   <li>{@link #goBack()} removes the most recent route from the history and returns it.</li>
 *   <li>A BFS route gets its distance by summing the weights of the edges it uses.</li>
 * </ul>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class NavigationService {

    private Graph<String> campusGraph;
    private HashTable<String, Building> buildings;
    private LinkedStack<Route> history;

    public NavigationService() {
        campusGraph = new Graph<>();
        buildings = new HashTable<>();
        history = new LinkedStack<>();
    }

    /** Adds a building as a graph vertex; the id must not already be in use. */
    public void addBuilding(Building building) {
        if (building == null) {
            throw new IllegalArgumentException("Building must not be null");
        }
        if (buildings.containsKey(building.getId())) {
            throw new IllegalArgumentException("Building id already exists: " + building.getId());
        }
        buildings.put(building.getId(), building);
        campusGraph.addVertex(building.getId());
    }

    /** Adds a two-way pathway of the given length in metres. */
    public void addPathway(String buildingIdA, String buildingIdB, double distanceMetres) {
        requireBuilding(buildingIdA);
        requireBuilding(buildingIdB);
        campusGraph.addEdge(buildingIdA, buildingIdB, distanceMetres, true);
    }

    /** @return the building, or null if the id is unknown. */
    public Building getBuilding(String buildingId) {
        return buildings.get(buildingId);
    }

    /** @return all buildings in the order they were added. */
    public DynamicArray<Building> listBuildings() {
        DynamicArray<Building> result = new DynamicArray<>();
        for (String id : campusGraph.getVertices()) {
            result.add(buildings.get(id));
        }
        return result;
    }

    /** Shortest route by distance (Dijkstra). A non-empty route is recorded in the history. */
    public Route findShortestRoute(String fromId, String toId) {
        requireBuilding(fromId);
        requireBuilding(toId);
        Route route = Dijkstra.findShortestPath(campusGraph, fromId, toId);
        if (!route.isEmpty()) {
            history.push(route);
        }
        return route;
    }

    /** Route with the fewest buildings crossed (BFS). A non-empty route is recorded. */
    public Route findFewestStopsRoute(String fromId, String toId) {
        requireBuilding(fromId);
        requireBuilding(toId);
        DynamicArray<String> path = BreadthFirstSearch.fewestHopsPath(campusGraph, fromId, toId);
        if (path.isEmpty()) {
            return new Route(path, 0);
        }
        Route route = new Route(path, totalDistance(path));
        history.push(route);
        return route;
    }

    /** Removes and returns the most recent route; throws IllegalStateException if none. */
    public Route goBack() {
        return history.pop();
    }

    public boolean hasHistory() {
        return !history.isEmpty();
    }

    /**
     * Loads a small sample campus. Call it once on an empty service (a second call throws,
     * because the building ids already exist).
     *
     * <p>Useful test cases: ADM to GYM has a shortest route of 620 m (ADM, LIB, ENG, SCI, GYM,
     * 4 stops) but the fewest-stops route is ADM, CAF, SCI, GYM (650 m, 3 stops). ANX has no
     * pathways, so every route to it is unreachable.</p>
     */
    public void loadSampleMap() {
        addBuilding(new Building("ADM", "Administration", "Registration and student services"));
        addBuilding(new Building("LIB", "Library", "Main library and study rooms"));
        addBuilding(new Building("CAF", "Cafeteria", "Food court"));
        addBuilding(new Building("ENG", "Engineering", "Classrooms and workshops"));
        addBuilding(new Building("SCI", "Science", "Laboratories"));
        addBuilding(new Building("ITB", "IT Block", "Computer labs"));
        addBuilding(new Building("GYM", "Gymnasium", "Sports hall"));
        addBuilding(new Building("ANX", "Annex", "Closed for renovation, no pathways"));

        addPathway("ADM", "LIB", 120);
        addPathway("ADM", "CAF", 200);
        addPathway("LIB", "CAF", 90);
        addPathway("LIB", "ENG", 150);
        addPathway("CAF", "SCI", 200);
        addPathway("ENG", "SCI", 100);
        addPathway("ENG", "ITB", 60);
        addPathway("SCI", "GYM", 250);
        addPathway("ITB", "GYM", 320);
    }

    /** Throws IllegalArgumentException if the id is not a known building. */
    private void requireBuilding(String buildingId) {
        if (buildingId == null || !buildings.containsKey(buildingId)) {
            throw new IllegalArgumentException("Unknown building: " + buildingId);
        }
    }

    /** Adds up the pathway lengths between each consecutive pair of buildings. */
    private double totalDistance(DynamicArray<String> path) {
        double total = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            total += edgeWeight(path.get(i), path.get(i + 1));
        }
        return total;
    }

    /** @return the length of the direct pathway from one building to another. */
    private double edgeWeight(String from, String to) {
        for (Graph.Edge<String> edge : campusGraph.getNeighbours(from)) {
            if (edge.getTarget().equals(to)) {
                return edge.getWeight();
            }
        }
        throw new IllegalStateException("No pathway between " + from + " and " + to);
    }
}