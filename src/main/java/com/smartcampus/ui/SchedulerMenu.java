package com.smartcampus.ui;

import com.smartcampus.model.Course;
import com.smartcampus.model.TimeSlot;
import com.smartcampus.service.CourseSchedulerService;
import com.smartcampus.structures.DynamicArray;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;

/**
 * Console screens for Feature 4 (enter courses and check timetable conflicts).
 *
 * <p><b>Owner:Yassine </b> Member 4.</p>
 */
public class SchedulerMenu {

    private static final int BACK = 0;

    private final CourseSchedulerService service;
    private final BufferedReader input;

    public SchedulerMenu(CourseSchedulerService service) {
        this(service, new BufferedReader(new InputStreamReader(System.in)));
    }

    public SchedulerMenu(CourseSchedulerService service, BufferedReader input) {
        this.service = service;
        this.input = input;
    }

    // keeps showing the menu until the user chooses to go back
    public void run() {
        while (true) {
            showOptions();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> listCourses();
                case 2 -> addCourse();
                case 3 -> checkTwoCourses();
                case 4 -> checkTimetable();
                case BACK -> {
                    return;
                }
                default -> System.out.println("Please choose a number from the menu.");
            }
        }
    }

    private void showOptions() {
        System.out.println();
        System.out.println("=== Course Scheduler ===");
        System.out.println("1. List courses");
        System.out.println("2. Add a course");
        System.out.println("3. Check if two courses clash");
        System.out.println("4. Check my timetable");
        System.out.println("0. Back");
    }

    // asks again until a whole number is typed; returns 0 if input has ended
    private int readInt(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (line == null) {
                return BACK;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        try {
            String line = input.readLine();
            return line == null ? null : line.trim();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private String readText(String prompt) {
        String line = readLine(prompt);
        return line == null ? "" : line;
    }

    private void listCourses() {
        DynamicArray<Course> courses = service.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses yet.");
            return;
        }
        for (Course course : courses) {
            System.out.print(course.getCode() + " - " + course.getTitle() + ":");
            for (TimeSlot slot : course.getMeetingTimes()) {
                System.out.print("  [" + slot + "]");
            }
            System.out.println();
        }
    }

    private boolean courseExists(String code) {
        for (Course course : service.getAllCourses()) {
            if (course.getCode().equals(code)) {
                return true;
            }
        }
        return false;
    }

    private void addCourse() {
        String code = readText("Course code: ").toUpperCase();
        if (code.isEmpty() || courseExists(code)) {
            System.out.println("The code is empty or already used.");
            return;
        }
        String title = readText("Title: ");
        int count = readInt("How many classes per week: ");
        if (count < 1) {
            System.out.println("A course needs at least one class.");
            return;
        }
        DynamicArray<TimeSlot> times = new DynamicArray<>();
        for (int i = 0; i < count; i++) {
            int day = readInt("Day (1 = Monday ... 7 = Sunday): ");
            int start = readInt("Start hour (0-23): ");
            int end = readInt("End hour (1-24): ");
            try {
                times.add(new TimeSlot(day, start, end));
            } catch (IllegalArgumentException e) {
                System.out.println("Course not added: " + e.getMessage());
                return;
            }
        }
        service.addCourse(new Course(code, title, times));
        service.buildConflictGraph();
        System.out.println("Course added.");
    }

    private void checkTwoCourses() {
        String first = readText("First course code: ").toUpperCase();
        String second = readText("Second course code: ").toUpperCase();
        if (!courseExists(first) || !courseExists(second)) {
            System.out.println("Unknown course code.");
            return;
        }
        System.out.println(service.hasConflict(first, second) ? "These courses clash." : "No clash.");
    }

    private void checkTimetable() {
        String line = readText("Your course codes, separated by spaces: ").toUpperCase();
        DynamicArray<String> selected = new DynamicArray<>();
        for (String code : line.split("\\s+")) {
            if (code.isEmpty() || selected.contains(code)) {
                continue;
            }
            if (courseExists(code)) {
                selected.add(code);
            } else {
                System.out.println("Unknown course code: " + code);
            }
        }
        if (selected.isEmpty()) {
            System.out.println("No courses to check.");
            return;
        }
        DynamicArray<DynamicArray<String>> groups = service.findConflictGroups(selected);
        if (groups.isEmpty()) {
            System.out.println("No clashes in your timetable.");
            return;
        }
        for (DynamicArray<String> group : groups) {
            System.out.print("Clashing group:");
            for (String code : group) {
                System.out.print(" " + code);
            }
            System.out.println();
        }
    }
}
