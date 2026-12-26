package com.smartcampus.service;

import com.smartcampus.model.Booking;
import com.smartcampus.model.BookingRequest;
import com.smartcampus.model.TimeSlot;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.HashTable;
import com.smartcampus.structures.LinkedQueue;
import com.smartcampus.structures.MinHeap;
import com.smartcampus.model.BookingStatus;
import com.smartcampus.model.Resource;
import java.util.Comparator;
import java.util.Objects;
/*
 * Feature 3 - Booking System.
 *
 * <p><b>Owner:</b> Member 3.</p>
 */

public class BookingService {

    private LinkedQueue<BookingRequest> incomingRequests;
    private HashTable<String, Booking> confirmedBySlot;       // key: resourceId|slotKey
    private HashTable<String, Booking> bookingsById;
    private HashTable<String, MinHeap<BookingRequest>> waitingLists; // key: resourceId|slotKey
    private ResourceService resourceService;
    private long nextSequenceNumber;
    private long nextBookingNumber;

    public BookingService(ResourceService resourceService) {
        this.resourceService = Objects.requireNonNull(resourceService, "resourceService must not be null");
        this.incomingRequests = new LinkedQueue<>();
        this.confirmedBySlot = new HashTable<>();
        this.bookingsById = new HashTable<>();
        this.waitingLists = new HashTable<>();
        this.nextSequenceNumber = 1L;
        this.nextBookingNumber = 1L;
    }

    /** Stamps a sequence number and enqueues the request. */
    public void submitRequest(BookingRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        request.setSequenceNumber(nextSequenceNumber++);
        request.setStatus(BookingStatus.PENDING);
        incomingRequests.enqueue(request);
    }

    /** Processes the oldest queued request. @return the confirmed booking, or null if waitlisted. */
    public Booking processNextRequest() {
        if (incomingRequests.isEmpty()) {
            return null;
        }
        BookingRequest request = incomingRequests.dequeue();
        String key = slotKey(request.getResourceId(), request.getTimeSlot());

        if (confirmedBySlot.containsKey(key)) {
            request.setStatus(BookingStatus.WAITLISTED);
            MinHeap<BookingRequest> heap = waitingLists.get(key);
            if (heap == null) {
                heap = new MinHeap<>(Comparator.naturalOrder());
                waitingLists.put(key, heap);
            }
            heap.offer(request);
            return null;
        }

        return confirmRequest(request, key);
    }

    /** Processes everything currently in the queue. */
    public void processAllRequests() {
        while (!incomingRequests.isEmpty()) {
            processNextRequest();
        }
    }

    /** Cancels a confirmed booking and promotes the best waiting request, if any. */
    public boolean cancelBooking(String bookingId) {
        if (bookingId == null) {
            return false;
        }
        Booking booking = bookingsById.get(bookingId);
        if (booking == null || booking.getStatus() != BookingStatus.CONFIRMED) {
            return false;
        }

        BookingRequest request = booking.getRequest();
        String key = slotKey(request.getResourceId(), request.getTimeSlot());

        booking.setStatus(BookingStatus.CANCELLED);
        request.setStatus(BookingStatus.CANCELLED);
        confirmedBySlot.remove(key);

        Resource resource = resourceService.findById(request.getResourceId());
        if (resource != null) {
            resource.setAvailableSlots(resource.getAvailableSlots() + 1);
        }

        promoteFromWaitingList(key);
        return true;
    }

    public int getWaitingListSize(String resourceId, TimeSlot slot) {
        if (resourceId == null || slot == null) {
            return 0;
        }
        MinHeap<BookingRequest> heap = waitingLists.get(slotKey(resourceId, slot));
        return heap == null ? 0 : heap.size();
    }

    public int getPendingRequestCount() {
        return incomingRequests.size();
    }

    public DynamicArray<Booking> getBookingsForStudent(String studentId) {
        DynamicArray<Booking> result = new DynamicArray<>();
        if (studentId == null) {
            return result;
        }
        DynamicArray<Booking> all = bookingsById.values();
        for (int i = 0; i < all.size(); i++) {
            Booking booking = all.get(i);
            if (booking != null && booking.getRequest() != null
                    && studentId.equals(booking.getRequest().getStudentId())) {
                result.add(booking);
            }
        }
        return result;
    }

    /** Builds the "resourceId|slotKey" hash key. */
    private String slotKey(String resourceId, TimeSlot slot) {
        return resourceId + "|" + slot.toKey();
    }

    /** Moves the highest-priority waiting request into a confirmed booking. */
    private void promoteFromWaitingList(String slotKey) {
        MinHeap<BookingRequest> heap = waitingLists.get(slotKey);
        if (heap == null || heap.isEmpty()) {
            return;
        }
        BookingRequest next = heap.poll();
        if (next != null) {
            confirmRequest(next, slotKey);
        }
    }

    private Booking confirmRequest(BookingRequest request, String key) {
        request.setStatus(BookingStatus.CONFIRMED);
        String bookingId = "BKG-" + (nextBookingNumber++);
        Booking booking = new Booking(bookingId, request);
        confirmedBySlot.put(key, booking);
        bookingsById.put(bookingId, booking);

        Resource resource = resourceService.findById(request.getResourceId());
        if (resource != null) {
            if (resource.getAvailableSlots() > 0) {
                resource.setAvailableSlots(resource.getAvailableSlots() - 1);
            }
            resource.incrementBookingCount();
        }
        return booking;
    }
}