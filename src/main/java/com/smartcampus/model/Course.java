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

    //Returns true if this course has a class at the same time as the other course. //
    public boolean clashesWith(Course other) {     for (int i = 0; i < meetingTimes.size(); i++) {
        for (int j = 0; j < other.getMeetingTimes().size(); j++) {
            if (meetingTimes.get(i).overlaps(other.getMeetingTimes().get(j))) {
                return true;
            }
        }
    }
    return false; }
}
