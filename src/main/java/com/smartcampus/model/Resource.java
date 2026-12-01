package com.smartcampus.model;

/**
 * A bookable campus resource (classroom, lab or study room).
 *
 * <p><b>Design decision:</b> {@code availableSlots} and {@code bookingCount} are stored on the
 * resource so that the "sort by availability / popularity" feature only needs to compare
 * fields; it does not have to query the booking system for every comparison.
 * {@code BookingService} is responsible for keeping both counters up to date.</p>
 *
 * <p><b>Owner:</b> Member 2.</p>
 */
public class Resource {

    private String id;             // unique key in the resource hash table, e.g. "LAB-B2-101"
    private String name;
    private ResourceType type;
    private String category;       // BST key, e.g. "Lab/Computer"
    private String buildingId;     // links the resource to a graph vertex
    private int capacity;
    private int availableSlots;
    private int bookingCount;

    public Resource(String id, String name, ResourceType type, String category,
                    String buildingId, int capacity) {
        // TODO: assign fields
    }

    public String getId() { throw new UnsupportedOperationException("TODO"); }

    public String getName() { throw new UnsupportedOperationException("TODO"); }

    public ResourceType getType() { throw new UnsupportedOperationException("TODO"); }

    public String getCategory() { throw new UnsupportedOperationException("TODO"); }

    public String getBuildingId() { throw new UnsupportedOperationException("TODO"); }

    public int getCapacity() { throw new UnsupportedOperationException("TODO"); }

    public int getAvailableSlots() { throw new UnsupportedOperationException("TODO"); }

    public void setAvailableSlots(int availableSlots) { throw new UnsupportedOperationException("TODO"); }

    public int getBookingCount() { throw new UnsupportedOperationException("TODO"); }

    public void incrementBookingCount() { throw new UnsupportedOperationException("TODO"); }

    @Override
    public String toString() { throw new UnsupportedOperationException("TODO"); }
}
