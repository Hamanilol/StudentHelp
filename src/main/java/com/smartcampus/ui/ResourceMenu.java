package com.smartcampus.ui;

import com.smartcampus.model.Resource;
import com.smartcampus.model.ResourceType;
import com.smartcampus.service.ResourceService;
import com.smartcampus.structures.DynamicArray;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;

/**
 * Console screens for Feature 2 (view, add, remove and look up resources and categories).
 *
 * <p><b>Design decision:</b> one small class per feature so each member edits only their own
 * file. Menus only read input and print output; all logic is in the services.</p>
 *
 * <p>All menus should share one reader on {@code System.in}, because each
 * {@link BufferedReader} reads ahead. Use the two-argument constructor for that.</p>
 *
 * <p><b>Owner:</b> Member 2.</p>
 */
public class ResourceMenu {

    private static final int BACK = 0;

    private final ResourceService service;
    private final BufferedReader input;

    public ResourceMenu(ResourceService service) {
        this(service, new BufferedReader(new InputStreamReader(System.in)));
    }

    public ResourceMenu(ResourceService service, BufferedReader input) {
        this.service = service;
        this.input = input;
    }

    /** Runs this menu's input loop until the user chooses to go back. */
    public void run() {
        while (true) {
            showOptions();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> print(service.getAllResources(), "No resources yet.");
                case 2 -> findById();
                case 3 -> browseCategory();
                case 4 -> addResource();
                case 5 -> removeResource();
                case BACK -> {
                    return;
                }
                default -> System.out.println("Please choose a number from the menu.");
            }
        }
    }

    /** Prints the menu options. */
    private void showOptions() {
        System.out.println();
        System.out.println("=== Resource Management ===");
        System.out.println("1. View all resources");
        System.out.println("2. Find a resource by ID");
        System.out.println("3. Browse by category");
        System.out.println("4. Add a resource");
        System.out.println("5. Remove a resource");
        System.out.println("0. Back");
    }

    /** Reads a validated integer from the console; returns 0 (back) if input has ended. */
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

    /** @return the trimmed line, or null if input has ended. */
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

    private void findById() {
        Resource resource = service.findById(readText("Resource ID: ").toUpperCase());
        System.out.println(resource == null ? "No resource has that ID." : resource);
    }

    private void browseCategory() {
        DynamicArray<String> categories = service.listCategories();
        if (categories.isEmpty()) {
            System.out.println("No categories yet.");
            return;
        }
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }
        int choice = readInt("Category number (0 to cancel): ");
        if (choice >= 1 && choice <= categories.size()) {
            print(service.getByCategory(categories.get(choice - 1)), "That category is empty.");
        } else if (choice != BACK) {
            System.out.println("There is no category with that number.");
        }
    }

    private void addResource() {
        String id = readText("ID (e.g. LAB-B2-103): ").toUpperCase();
        String name = readText("Name: ");
        System.out.println("Type: 1. Classroom  2. Lab  3. Study room");
        int typeChoice = readInt("Type number: ");
        ResourceType[] types = ResourceType.values();
        if (typeChoice < 1 || typeChoice > types.length) {
            System.out.println("Unknown type; nothing was added.");
            return;
        }
        ResourceType type = types[typeChoice - 1];
        // The prefix comes from the type, so categories stay consistent.
        String prefix = switch (type) {
            case CLASSROOM -> "Classroom/";
            case LAB -> "Lab/";
            case STUDY_ROOM -> "Study Room/";
        };
        String subcategory = readText("Category " + prefix);
        if (subcategory.isEmpty()) {
            System.out.println("A category is required; nothing was added.");
            return;
        }
        String buildingId = readText("Building ID (e.g. B2): ").toUpperCase();
        int capacity = readInt("Capacity: ");
        try {
            service.addResource(new Resource(id, name, type, prefix + subcategory,
                    buildingId, capacity));
            System.out.println("Added " + id + ".");
        } catch (IllegalArgumentException e) {
            System.out.println("Not added: " + e.getMessage());
        }
    }

    private void removeResource() {
        String id = readText("Resource ID to remove: ").toUpperCase();
        System.out.println(service.removeResource(id) ? "Removed " + id + "."
                : "No resource has that ID.");
    }

    private void print(DynamicArray<Resource> resources, String emptyMessage) {
        if (resources.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (Resource resource : resources) {
            System.out.println(resource);
        }
    }
}
