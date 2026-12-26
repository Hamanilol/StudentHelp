package com.smartcampus.ui;

/*
 * <p><b>Owner:</b> Member 3.</p>
 */



import com.smartcampus.model.Booking;
import com.smartcampus.model.BookingRequest;
import com.smartcampus.model.TimeSlot;
import com.smartcampus.service.BookingService;
import com.smartcampus.structures.DynamicArray;
import java.io.BufferedReader;

import java.util.Objects;
import java.util.Scanner;


public class BookingMenu {

    private final BookingService bookingService;
    private final Scanner scanner;
    private int nextRequestNumber;

    public BookingMenu(BookingService bookingService, BufferedReader input) {
        this.bookingService = Objects.requireNonNull(bookingService, "bookingService must not be null");
        this.scanner = new Scanner(System.in);
        this.nextRequestNumber = 1;
    }

    
    public void run() {
        boolean running = true;
        while (running) {
            showOptions();
            int choice = readInt("Select an option: ");
            switch (choice) {
                case 1 -> submitRequestScreen();
                case 2 -> processNextScreen();
                case 3 -> processAllScreen();
                case 4 -> cancelBookingScreen();
                case 5 -> viewWaitingListScreen();
                case 6 -> viewStudentBookingsScreen();
                case 0 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void submitRequestScreen() {
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine().trim();
        System.out.print("Resource ID: ");
        String resourceId = scanner.nextLine().trim();
        int day = readInt("Day of week (1-7): ");
        int startHour = readInt("Start hour (0-23): ");
        int endHour = readInt("End hour (1-24): ");
        int priority = readInt("Priority level (higher = more urgent): ");

        TimeSlot slot = new TimeSlot(day, startHour, endHour);
        String requestId = "REQ-" + (nextRequestNumber++);
        BookingRequest request = new BookingRequest(requestId, studentId, resourceId, slot, priority);
        bookingService.submitRequest(request);
        System.out.println("Queued request " + requestId + ". Pending: " + bookingService.getPendingRequestCount());
    }

    private void processNextScreen() {
        if (bookingService.getPendingRequestCount() == 0) {
            System.out.println("No pending requests.");
            return;
        }
        Booking booking = bookingService.processNextRequest();
        if (booking != null) {
            System.out.println("Confirmed booking: " + booking.getBookingId()
                    + " for request " + booking.getRequest().getRequestId());
        } else {
            System.out.println("Slot occupied; request placed on waiting list.");
        }
    }

    private void processAllScreen() {
        int count = bookingService.getPendingRequestCount();
        bookingService.processAllRequests();
        System.out.println("Processed " + count + " request(s).");
    }

    private void cancelBookingScreen() {
        System.out.print("Booking ID to cancel: ");
        String bookingId = scanner.nextLine().trim();
        boolean cancelled = bookingService.cancelBooking(bookingId);
        System.out.println(cancelled ? "Booking cancelled." : "Booking not found or already cancelled.");
    }

    private void viewWaitingListScreen() {
        System.out.print("Resource ID: ");
        String resourceId = scanner.nextLine().trim();
        int day = readInt("Day of week (1-7): ");
        int startHour = readInt("Start hour (0-23): ");
        int endHour = readInt("End hour (1-24): ");
        TimeSlot slot = new TimeSlot(day, startHour, endHour);
        int size = bookingService.getWaitingListSize(resourceId, slot);
        System.out.println("Waiting list size: " + size);
    }

    private void viewStudentBookingsScreen() {
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine().trim();
        DynamicArray<Booking> bookings = bookingService.getBookingsForStudent(studentId);
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            System.out.println(b.getBookingId() + " | " + b.getStatus()
                    + " | " + b.getRequest().getResourceId()
                    + " | " + b.getRequest().getTimeSlot());
        }
    }

    
    private void showOptions() {
        System.out.println("\n--- Booking Menu ---");
        System.out.println("1. Submit booking request");
        System.out.println("2. Process next request");
        System.out.println("3. Process all requests");
        System.out.println("4. Cancel booking");
        System.out.println("5. View waiting list size");
        System.out.println("6. View bookings for student");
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
