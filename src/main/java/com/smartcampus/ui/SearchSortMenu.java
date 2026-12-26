package com.smartcampus.ui;

/*
 * <p><b>Owner:</b> Member 3.</p>
 */


import com.smartcampus.model.Resource;
import com.smartcampus.service.SearchSortService;
import com.smartcampus.service.SortCriterion;
import com.smartcampus.structures.DynamicArray;
import java.io.BufferedReader;

import java.util.Objects;
import java.util.Scanner;


public class SearchSortMenu {

    private final SearchSortService searchSortService;
    private final Scanner scanner;

    public SearchSortMenu(SearchSortService searchSortService, BufferedReader input) {
        this.searchSortService = Objects.requireNonNull(searchSortService, "searchSortService must not be null");
        this.scanner = new Scanner(System.in);
    }

    
    public void run() {
        boolean running = true;
        while (running) {
            showOptions();
            int choice = readInt("Select an option: ");
            switch (choice) {
                case 1 -> searchByNameScreen();
                case 2 -> filterByCapacityScreen();
                case 3 -> sortResourcesScreen();
                case 4 -> findExactCapacityScreen();
                case 0 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void searchByNameScreen() {
        System.out.print("Search text: ");
        String text = scanner.nextLine().trim();
        printResources(searchSortService.searchByName(text));
    }

    private void filterByCapacityScreen() {
        int minCapacity = readInt("Minimum capacity: ");
        printResources(searchSortService.filterByMinCapacity(minCapacity));
    }

    private void sortResourcesScreen() {
        System.out.println("Sort by: 1) Capacity  2) Availability  3) Popularity");
        int choice = readInt("Choice: ");
        SortCriterion criterion = switch (choice) {
            case 1 -> SortCriterion.CAPACITY;
            case 2 -> SortCriterion.AVAILABILITY;
            case 3 -> SortCriterion.POPULARITY;
            default -> {
                System.out.println("Invalid criterion; defaulting to CAPACITY.");
                yield SortCriterion.CAPACITY;
            }
        };
        printResources(searchSortService.sortBy(criterion));
    }

    private void findExactCapacityScreen() {
        int capacity = readInt("Exact capacity: ");
        Resource match = searchSortService.findByExactCapacity(capacity);
        if (match == null) {
            System.out.println("No resource found with capacity " + capacity + ".");
        } else {
            System.out.println(match);
        }
    }

    private void printResources(DynamicArray<Resource> resources) {
        if (resources == null || resources.isEmpty()) {
            System.out.println("No matching resources.");
            return;
        }
        for (int i = 0; i < resources.size(); i++) {
            System.out.println(resources.get(i));
        }
    }

    
    private void showOptions() {
        System.out.println("\n--- Search & Sort Menu ---");
        System.out.println("1. Search by name");
        System.out.println("2. Filter by minimum capacity");
        System.out.println("3. Sort resources");
        System.out.println("4. Find resource by exact capacity");
        System.out.println("0. Back");
    }

    
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
}
