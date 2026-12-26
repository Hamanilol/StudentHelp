package com.smartcampus.ui;

import com.smartcampus.model.Building;
import com.smartcampus.model.Route;
import com.smartcampus.service.NavigationService;
import com.smartcampus.structures.DynamicArray;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;

/**
 * Console screens for Feature 1 (route finding and navigation history).
 *
 * <p><b>Design decision:</b> menus only read input and print output; all logic is in
 * {@link NavigationService}. All menus should share one reader on {@code System.in}, because
 * each {@link BufferedReader} reads ahead. Use the two-argument constructor for that.</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class NavigationMenu {

    private static final int BACK = 0;

    private final NavigationService service;
    private final BufferedReader input;

    public NavigationMenu(NavigationService service) {
        this(service, new BufferedReader(new InputStreamReader(System.in)));
    }

    public NavigationMenu(NavigationService service, BufferedReader input) {
        this.service = service;
        this.input = input;
    }

    /** Runs this menu's input loop until the user chooses to go back. */
    public void run() {
        while (true) {
            showOptions();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> listBuildings();
                case 2 -> findRoute(true);
                case 3 -> findRoute(false);
                case 4 -> undoLastRoute();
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
        System.out.println("=== Campus Navigation ===");
        System.out.println("1. List buildings");
        System.out.println("2. Shortest route (least walking distance)");
        System.out.println("3. Fewest-stops route (fewest buildings crossed)");
        System.out.println("4. Undo last route (remove it from the history)");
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

    private void listBuildings() {
        DynamicArray<Building> buildings = service.listBuildings();
        if (buildings.isEmpty()) {
            System.out.println("No buildings yet.");
            return;
        }
        for (Building building : buildings) {
            System.out.println(building + " - " + building.getDescription());
        }
    }

    /** Asks for two building ids and prints the route; {@code shortest} picks the algorithm. */
    private void findRoute(boolean shortest) {
        String from = readText("From (building ID): ").toUpperCase();
        String to = readText("To (building ID): ").toUpperCase();
        try {
            Route route = shortest
                    ? service.findShortestRoute(from, to)
                    : service.findFewestStopsRoute(from, to);
            System.out.println(route);   // an empty route prints "No route found"
        } catch (IllegalArgumentException e) {
            System.out.println("Cannot find a route: " + e.getMessage());
        }
    }

    private void undoLastRoute() {
        if (!service.hasHistory()) {
            System.out.println("There are no routes in the history.");
            return;
        }
        System.out.println("Removed from history: " + service.goBack());
    }
}