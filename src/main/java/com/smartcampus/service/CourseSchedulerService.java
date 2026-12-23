package com.smartcampus.service;

import com.smartcampus.algorithms.DepthFirstSearch;
import com.smartcampus.model.Course;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import com.smartcampus.structures.HashTable;

/**
 *
 * <p>
 * <b>Owner:Yassine</b> Member 4.</p>
 */
public class CourseSchedulerService {

    private HashTable<String, Course> courses;
    private Graph<String> conflictGraph;

    public CourseSchedulerService() {
        courses = new HashTable<>();
        conflictGraph = new Graph<>();
    }

    // Adds a course to the table and to the conflict graph also //
    public void addCourse(Course course) {
        courses.put(course.getCode(), course);
        conflictGraph.addVertex(course.getCode());
    }

    // Checks every pair of courses and links the ones that clash inside the graph //
    public void buildConflictGraph() {
        DynamicArray<Course> all = courses.values();
        for (int i = 0; i < all.size(); i++) {
            for (int j = i + 1; j < all.size(); j++) {
                Course a = all.get(i);
                Course b = all.get(j);
                if (a.clashesWith(b) && !conflictGraph.hasEdge(a.getCode(), b.getCode())) {
                    conflictGraph.addEdge(a.getCode(), b.getCode(), 1, true);
                }
            }
        }
    }

    //checks if two courses clash and returns true if they do//
    public boolean hasConflict(String courseCodeA, String courseCodeB) {
        if (!courses.containsKey(courseCodeA) || !courses.containsKey(courseCodeB)) {
            return false;
        }
        return conflictGraph.hasEdge(courseCodeA, courseCodeB);
    }

    // Finds which of the student s chosen courses clash andthen returns them in groups. //
public DynamicArray<DynamicArray<String>> findConflictGroups(DynamicArray<String> selectedCourseCodes) {
    // Makes sure the course is an actually added course 
    DynamicArray<String> valid = new DynamicArray<>();
    for (int i = 0; i < selectedCourseCodes.size(); i++) {
        if (courses.containsKey(selectedCourseCodes.get(i))) {
            valid.add(selectedCourseCodes.get(i));
        }
    }
    DynamicArray<DynamicArray<String>> all = DepthFirstSearch.connectedComponents(conflictGraph, valid);
    // Only keep groups with 2 or more courses because if there is 1 course that means there is no possible  clash //
    DynamicArray<DynamicArray<String>> groups = new DynamicArray<>();
    for (int i = 0; i < all.size(); i++) {
        if (all.get(i).size() > 1) {
            groups.add(all.get(i));
        }
    }
    return groups;
}

    public void loadSampleCourses() {
        throw new UnsupportedOperationException("TODO");
    }
}
