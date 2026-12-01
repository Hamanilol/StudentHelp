package com.smartcampus.service;

import com.smartcampus.model.Course;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import com.smartcampus.structures.HashTable;

/**
 * Feature 4 - Course Scheduler.
 *
 * <p><b>How it works:</b> every course is a vertex of a conflict {@link Graph}; an edge joins two
 * courses whose meeting times overlap. To check a student's timetable, the chosen course codes are
 * passed to {@code DepthFirstSearch.connectedComponents}; each component with more than one course
 * is a group of clashing courses.</p>
 *
 * <p><b>Why a graph:</b> clashes are a pairwise relationship, and a graph builds the relationship
 * once and answers questions for many students quickly.</p>
 *
 * <p><b>Owner:</b> Member 4.</p>
 */
public class CourseSchedulerService {

    private HashTable<String, Course> courses;
    private Graph<String> conflictGraph;

    public CourseSchedulerService() {
        // TODO: initialise structures
    }

    /** Adds a course and its vertex; edges are added by {@link #buildConflictGraph()}. */
    public void addCourse(Course course) { throw new UnsupportedOperationException("TODO"); }

    /** Compares all course pairs (O(n^2)) and adds an edge for each clash. */
    public void buildConflictGraph() { throw new UnsupportedOperationException("TODO"); }

    public boolean hasConflict(String courseCodeA, String courseCodeB) {
        throw new UnsupportedOperationException("TODO");
    }

    /** @return groups of mutually clashing courses within the student's selection. */
    public DynamicArray<DynamicArray<String>> findConflictGroups(DynamicArray<String> selectedCourseCodes) {
        throw new UnsupportedOperationException("TODO");
    }

    public void loadSampleCourses() { throw new UnsupportedOperationException("TODO"); }
}
