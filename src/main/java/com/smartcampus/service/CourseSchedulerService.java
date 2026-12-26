package com.smartcampus.service;

import com.smartcampus.algorithms.DepthFirstSearch;
import com.smartcampus.model.Course;
import com.smartcampus.model.TimeSlot;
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

    // returns all the courses, used by the menu //
    public DynamicArray<Course> getAllCourses() {
        return courses.values();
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

    // adds my sample courses for this semester then finds which ones overlap //
    public void loadSampleCourses() {
        addCourse(new Course("IT7011", "Data Structures and Algorithms", slots(new TimeSlot(1, 8, 10), new TimeSlot(3, 8, 10))));
        addCourse(new Course("IT7012", "Cloud Computing", slots(new TimeSlot(1, 9, 11), new TimeSlot(4, 10, 12))));
        addCourse(new Course("IT7013", "Advanced AI", slots(new TimeSlot(2, 8, 10))));
        addCourse(new Course("IT7014", "Entrepreneurship", slots(new TimeSlot(3, 10, 12))));
        buildConflictGraph();
    }
    
    // puts the time slots into a list //
    private DynamicArray<TimeSlot> slots(TimeSlot... items) {
        DynamicArray<TimeSlot> list = new DynamicArray<>();
        for (TimeSlot item : items) {
            list.add(item);
        }
        return list;
    }
}
