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


import java.util.Objects;

public class TimeSlot {

    private int dayOfWeek;   
    private int startHour;   
    private int endHour;     // exclusive, must be greater than startHour

    public TimeSlot(int dayOfWeek, int startHour, int endHour) {
        if (dayOfWeek < 1 || dayOfWeek > 7) {
            throw new IllegalArgumentException("dayOfWeek must be between 1 and 7: " + dayOfWeek);
        }
        if (startHour < 0 || startHour > 23) {
            throw new IllegalArgumentException("startHour must be between 0 and 23: " + startHour);
        }
        if (endHour < 1 || endHour > 24 || endHour <= startHour) {
            throw new IllegalArgumentException("endHour must be > startHour and <= 24: " + endHour);
        }
        this.dayOfWeek = dayOfWeek;
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public int getDayOfWeek() {
        return dayOfWeek;
    }

    public int getStartHour() {
        return startHour;
    }

    public int getEndHour() {
        return endHour;
    }

    /** @return true if both slots fall on the same day and their hours intersect. */
    public boolean overlaps(TimeSlot other) {
        Objects.requireNonNull(other, "other must not be null");
        if (this.dayOfWeek != other.dayOfWeek) {
            return false;
        }
        return this.startHour < other.endHour && other.startHour < this.endHour;
    }

    /** @return a unique text key such as "1-10-12", used inside hash-table keys. */
    public String toKey() {
        return dayOfWeek + "-" + startHour + "-" + endHour;
    }

    @Override
    public String toString() {
        return "Day " + dayOfWeek + " " + String.format("%02d:00-%02d:00", startHour, endHour);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TimeSlot)) return false;
        TimeSlot that = (TimeSlot) o;
        return dayOfWeek == that.dayOfWeek
                && startHour == that.startHour
                && endHour == that.endHour;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dayOfWeek, startHour, endHour);
    }
}