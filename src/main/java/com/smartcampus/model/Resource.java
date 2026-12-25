package com.smartcampus.model;

/**
 * A bookable campus resource (classroom, lab or study room).
 *
 * <p><b>Design decision:</b> {@code availableSlots} and {@code bookingCount} are stored on the
 * resource so that sorting by availability or popularity only compares fields.
 * {@code BookingService} is responsible for keeping both counters up to date.</p>
 *
 * <p>Every resource starts with {@value #DEFAULT_WEEKLY_SLOTS} available slots
 * (5 days x 8 one-hour slots) and no bookings.</p>
 *
 * <p><b>Owner:</b> Member 2.</p>
 */
public class Resource {

    public static final int DEFAULT_WEEKLY_SLOTS = 40;

    private final String id;             // unique key in the resource hash table
    private final String name;
    private final ResourceType type;
    private final String category;       // BST key, e.g. "Lab/Computer"
    private final String buildingId;     // links the resource to a graph vertex
    private final int capacity;
    private int availableSlots;
    private int bookingCount;

    public Resource(String id, String name, ResourceType type, String category,
                    String buildingId, int capacity) {
        this.id = requireText(id, "id");
        this.name = requireText(name, "name");
        if (type == null) {
            throw new IllegalArgumentException("type must not be null");
        }
        this.type = type;
        this.category = requireText(category, "category");
        this.buildingId = requireText(buildingId, "buildingId");
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive: " + capacity);
        }
        this.capacity = capacity;
        this.availableSlots = DEFAULT_WEEKLY_SLOTS;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ResourceType getType() {
        return type;
    }

    public String getCategory() {
        return category;
    }

    public String getBuildingId() {
        return buildingId;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }

    public void setAvailableSlots(int availableSlots) {
        if (availableSlots < 0) {
            throw new IllegalArgumentException("availableSlots must not be negative");
        }
        this.availableSlots = availableSlots;
    }

    public int getBookingCount() {
        return bookingCount;
    }

    public void incrementBookingCount() {
        bookingCount++;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + category + " | building " + buildingId
                + " | capacity " + capacity + " | free slots " + availableSlots
                + " | bookings " + bookingCount;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value;
    }
}
