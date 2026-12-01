package com.smartcampus.model;

/**
 * A weekly time block, e.g. Monday 10:00-12:00.
 *
 * <p><b>Design decision:</b> time is discretised into whole hours on a weekly cycle.
 * This keeps overlap checks to simple integer comparisons and lets a slot be turned into a
 * String key ({@link #toKey()}) for O(1) hash-table lookups of "is this room taken?".</p>
 *
 * <p><b>Owner:</b> Member 3 (shared with Member 4's course scheduler).</p>
 */
public class TimeSlot {

    private int dayOfWeek;   // 1 = Monday ... 7 = Sunday
    private int startHour;   // 0-23
    private int endHour;     // exclusive, must be greater than startHour

    public TimeSlot(int dayOfWeek, int startHour, int endHour) {
        // TODO: assign fields and validate
    }

    public int getDayOfWeek() { throw new UnsupportedOperationException("TODO"); }

    public int getStartHour() { throw new UnsupportedOperationException("TODO"); }

    public int getEndHour() { throw new UnsupportedOperationException("TODO"); }

    /** @return true if both slots fall on the same day and their hours intersect. */
    public boolean overlaps(TimeSlot other) { throw new UnsupportedOperationException("TODO"); }

    /** @return a unique text key such as "1-10-12", used inside hash-table keys. */
    public String toKey() { throw new UnsupportedOperationException("TODO"); }

    @Override
    public String toString() { throw new UnsupportedOperationException("TODO"); }
}
