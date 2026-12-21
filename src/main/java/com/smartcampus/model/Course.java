package com.smartcampus.model;

import com.smartcampus.structures.DynamicArray;

/**
 * <p><b>Owner:Yassine</b> Member 4.</p>
 */
public class Course {

    private String code;                         
    private String title;
    private DynamicArray<TimeSlot> meetingTimes; // inside a dynamic array because a course can have more than one class during the week

  public Course(String code, String title, DynamicArray<TimeSlot> meetingTimes) {
    this.code = code;
    this.title = title;
    this.meetingTimes = meetingTimes;
}
    public String getCode() { return code; }

    public String getTitle() { return title; }

    public DynamicArray<TimeSlot> getMeetingTimes() { return meetingTimes; }

    /** @return true if any meeting of this course overlaps any meeting of {@code other}. */
    public boolean clashesWith(Course other) { throw new UnsupportedOperationException("TODO"); }
}
