package com.smartcampus.ui;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;

/**
 * Top-level menu. Shows the five features and routes to the matching feature menu.
 *
 * <p><b>Design decision:</b> the main menu owns no logic. It receives the finished feature menus
 * and the shared reader from {@code Main}, so it never creates a second reader on
 * {@code System.in} (each {@link BufferedReader} reads ahead and would lose input).</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class MainMenu {

    private static final int EXIT = 0;

    private final NavigationMenu navigationMenu;
    private final ResourceMenu resourceMenu;
    private final BookingMenu bookingMenu;
    private final SchedulerMenu schedulerMenu;
    private final SearchSortMenu searchSortMenu;
    private final BufferedReader input;

    public MainMenu(NavigationMenu navigationMenu, ResourceMenu resourceMenu,
                    BookingMenu bookingMenu, SchedulerMenu schedulerMenu,
                    SearchSortMenu searchSortMenu, BufferedReader input) {
        this.navigationMenu = navigationMenu;
        this.resourceMenu = resourceMenu;
        this.bookingMenu = bookingMenu;
        this.schedulerMenu = schedulerMenu;
        this.searchSortMenu = searchSortMenu;
        this.input = input;
    }

    /** Runs the main input loop until the user chooses to exit. */
    public void run() {
        while (true) {
            showOptions();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> navigationMenu.run();
                case 2 -> resourceMenu.run();
                case 3 -> bookingMenu.run();
                case 4 -> schedulerMenu.run();
                case 5 -> searchSortMenu.run();
                case EXIT -> {
                    System.out.println("Goodbye.");
                    return;
                }
                default -> System.out.println("Please choose a number from the menu.");
            }
        }
    }

    /** Prints the menu options. */
    private void showOptions() {
        System.out.println();
        System.out.println("=== Smart Campus ===");
        System.out.println("1. Campus navigation");
        System.out.println("2. Resource management");
        System.out.println("3. Bookings");
        System.out.println("4. Course scheduler");
        System.out.println("5. Search and sort resources");
        System.out.println("0. Exit");
    }

    /** Reads a validated integer from the console; returns 0 (exit) if input has ended. */
    private int readInt(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (line == null) {
                return EXIT;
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
}