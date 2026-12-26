package com.smartcampus.model;

import com.smartcampus.structures.DynamicArray;
import java.util.Locale;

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
         if (buildingIds == null) {
            throw new IllegalArgumentException("Building ids must not be null");
        }
        if (totalDistance < 0) {
            throw new IllegalArgumentException("Distance must not be negative");
        }
        this.buildingIds = buildingIds;
        this.totalDistance = totalDistance;
        
    }

    public DynamicArray<String> getBuildingIds() { 
    return buildingIds;
    }

    public double getTotalDistance() { 
        return totalDistance;
    }

    /** @return true when no path exists between the requested buildings. */
    public boolean isEmpty() { 
        return buildingIds.isEmpty();
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "No route found";
        }
        StringBuilder text = new StringBuilder();
       for (int i = 0; i < buildingIds.size(); i++) {
        String id = buildingIds.get(i);
        if (text.length() > 0) {
            text.append(" -> ");
        }
        text.append(id);
}
        text.append(" (").append(String.format(Locale.ROOT, "%.1f", totalDistance)).append(" m)");
        return text.toString();
    }

}
