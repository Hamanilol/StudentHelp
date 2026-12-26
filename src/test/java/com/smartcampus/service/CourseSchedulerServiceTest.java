package com.smartcampus.service;

import com.smartcampus.model.Course;
import com.smartcampus.model.TimeSlot;
import com.smartcampus.structures.DynamicArray;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseSchedulerServiceTest {

    // makes a course that meets once a week
    private Course course(String code, int day, int start, int end) {
        DynamicArray<TimeSlot> times = new DynamicArray<>();
        times.add(new TimeSlot(day, start, end));
        return new Course(code, code, times);
    }

    // makes a scheduler holding the given courses, with clashes linked
    private CourseSchedulerService schedulerWith(Course... courses) {
        CourseSchedulerService service = new CourseSchedulerService();
        for (Course c : courses) {
            service.addCourse(c);
        }
        service.buildConflictGraph();
        return service;
    }

    @Test
    void overlappingCoursesAreConflicting() {
        CourseSchedulerService service = schedulerWith(course("A", 1, 8, 10), course("B", 1, 9, 11));
        assertTrue(service.hasConflict("A", "B"));
        assertTrue(service.hasConflict("B", "A"));
    }

    @Test
    void adjacentCoursesDoNotConflict() {
        CourseSchedulerService service = schedulerWith(course("A", 1, 8, 10), course("B", 1, 10, 12));
        assertFalse(service.hasConflict("A", "B"));
    }

    @Test
    void findConflictGroupsReportsClashingSelection() {
        CourseSchedulerService service = schedulerWith(
                course("A", 1, 8, 10), course("B", 1, 9, 11), course("C", 2, 8, 10));
        DynamicArray<String> chosen = new DynamicArray<>();
        chosen.add("A");
        chosen.add("B");
        chosen.add("C");
        DynamicArray<DynamicArray<String>> groups = service.findConflictGroups(chosen);
        assertEquals(1, groups.size());
        assertEquals(2, groups.get(0).size());
        assertTrue(groups.get(0).contains("A") && groups.get(0).contains("B"));
    }
}
