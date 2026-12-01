package com.smartcampus.model;

import com.smartcampus.structures.DynamicArray;

/**
 * A course (section) with its weekly meeting times. Each course is one <b>vertex</b> of the
 * timetable conflict graph.
 *
 * <p><b>Owner:</b> Member 4.</p>
 */
public class Course {

    private String code;                         // e.g. "IT7011-S1"
    private String title;
    private DynamicArray<TimeSlot> meetingTimes; // a course may meet several times a week

    public Course(String code, String title, DynamicArray<TimeSlot> meetingTimes) {
        // TODO: assign fields
    }

    public String getCode() { throw new UnsupportedOperationException("TODO"); }

    public String getTitle() { throw new UnsupportedOperationException("TODO"); }

    public DynamicArray<TimeSlot> getMeetingTimes() { throw new UnsupportedOperationException("TODO"); }

    /** @return true if any meeting of this course overlaps any meeting of {@code other}. */
    public boolean clashesWith(Course other) { throw new UnsupportedOperationException("TODO"); }
}
