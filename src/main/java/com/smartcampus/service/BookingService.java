package com.smartcampus.service;

import com.smartcampus.model.Booking;
import com.smartcampus.model.BookingRequest;
import com.smartcampus.model.TimeSlot;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.HashTable;
import com.smartcampus.structures.LinkedQueue;
import com.smartcampus.structures.MinHeap;

/**
 * Feature 3 - Booking System.
 *
 * <p><b>How it works (three structures, three jobs):</b></p>
 * <ol>
 *   <li>New requests join a FIFO {@link LinkedQueue} (the "student requests" queue). This
 *       decouples the user interface from processing and records arrival order.</li>
 *   <li>{@link #processNextRequest()} dequeues one request and checks a {@link HashTable} of
 *       confirmed bookings keyed by "resourceId|slotKey". A free slot gives a confirmed
 *       {@link Booking} (O(1) check).</li>
 *   <li>If the slot is taken, the request goes into that slot's waiting list: a {@link MinHeap}
 *       ordered by priority then arrival. When a booking is cancelled, the heap's top request is
 *       promoted automatically.</li>
 * </ol>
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

    public BookingService(ResourceService resourceService) {
        // TODO: assign service, initialise structures
    }

    /** Stamps a sequence number and enqueues the request. */
    public void submitRequest(BookingRequest request) { throw new UnsupportedOperationException("TODO"); }

    /** Processes the oldest queued request. @return the confirmed booking, or null if waitlisted. */
    public Booking processNextRequest() { throw new UnsupportedOperationException("TODO"); }

    /** Processes everything currently in the queue. */
    public void processAllRequests() { throw new UnsupportedOperationException("TODO"); }

    /** Cancels a confirmed booking and promotes the best waiting request, if any. */
    public boolean cancelBooking(String bookingId) { throw new UnsupportedOperationException("TODO"); }

    public int getWaitingListSize(String resourceId, TimeSlot slot) { throw new UnsupportedOperationException("TODO"); }

    public int getPendingRequestCount() { throw new UnsupportedOperationException("TODO"); }

    public DynamicArray<Booking> getBookingsForStudent(String studentId) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Builds the "resourceId|slotKey" hash key. */
    private String slotKey(String resourceId, TimeSlot slot) { throw new UnsupportedOperationException("TODO"); }

    /** Moves the highest-priority waiting request into a confirmed booking. */
    private void promoteFromWaitingList(String slotKey) { throw new UnsupportedOperationException("TODO"); }
}
