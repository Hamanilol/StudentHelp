package com.smartcampus.model;

import com.smartcampus.structures.DynamicArray;

/**
 * Result of a navigation query: the ordered list of building ids and the total distance.
 *
 * <p><b>Design decision:</b> a dedicated value object (instead of returning two separate
 * values) so the same object can be pushed onto the navigation-history stack unchanged.</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class Route {

    private DynamicArray<String> buildingIds;
    private double totalDistance;

    public Route(DynamicArray<String> buildingIds, double totalDistance) {
        // TODO: assign fields
    }

    public DynamicArray<String> getBuildingIds() { throw new UnsupportedOperationException("TODO"); }

    public double getTotalDistance() { throw new UnsupportedOperationException("TODO"); }

    /** @return true when no path exists between the requested buildings. */
    public boolean isEmpty() { throw new UnsupportedOperationException("TODO"); }

    @Override
    public String toString() { throw new UnsupportedOperationException("TODO"); }
}
