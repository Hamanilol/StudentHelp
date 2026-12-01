package com.smartcampus.service;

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
 * shortest walk, BFS the fewest stops. Every route the user follows is pushed onto a
 * {@link LinkedStack}, so "back" returns the most recent route first.</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class NavigationService {

    private Graph<String> campusGraph;
    private HashTable<String, Building> buildings;
    private LinkedStack<Route> history;

    public NavigationService() {
        // TODO: initialise graph, hash table, stack
    }

    public void addBuilding(Building building) { throw new UnsupportedOperationException("TODO"); }

    /** Adds a two-way pathway of the given length in metres. */
    public void addPathway(String buildingIdA, String buildingIdB, double distanceMetres) {
        throw new UnsupportedOperationException("TODO");
    }

    public Building getBuilding(String buildingId) { throw new UnsupportedOperationException("TODO"); }

    public DynamicArray<Building> listBuildings() { throw new UnsupportedOperationException("TODO"); }

    /** Shortest route by distance (Dijkstra). The route is recorded in the history. */
    public Route findShortestRoute(String fromId, String toId) { throw new UnsupportedOperationException("TODO"); }

    /** Route with the fewest buildings crossed (BFS). The route is recorded in the history. */
    public Route findFewestStopsRoute(String fromId, String toId) { throw new UnsupportedOperationException("TODO"); }

    /** Pops and returns the previous route; throws IllegalStateException if history is empty. */
    public Route goBack() { throw new UnsupportedOperationException("TODO"); }

    public boolean hasHistory() { throw new UnsupportedOperationException("TODO"); }

    /** Loads a small hard-coded sample campus (called from Main). */
    public void loadSampleMap() { throw new UnsupportedOperationException("TODO"); }
}
