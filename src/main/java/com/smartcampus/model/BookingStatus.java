package com.smartcampus.model;

/** Lifecycle state of a booking request. */
public enum BookingStatus {
    PENDING,      // sitting in the student request queue
    CONFIRMED,    // slot assigned
    WAITLISTED,   // slot taken, request is in the waiting-list heap
    CANCELLED
}
