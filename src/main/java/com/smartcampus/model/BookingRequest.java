package com.smartcampus.model;

/**
 * A student's request to reserve a resource for a time slot.
 *
 * <p>Implements {@link Comparable} so the booking heap can order requests. Ordering rule
 * (to be implemented): higher {@code priorityLevel} first; on a tie, the lower
 * {@code sequenceNumber} (earlier arrival) first.</p>
 *
 * <p><b>Why a sequence number and not a timestamp:</b> two requests can share the same
 * millisecond; a strictly increasing counter guarantees a fair, deterministic tie-break
 * and makes tests repeatable.</p>
 *
 * <p><b>Owner:</b> Member 3.</p>
 */
public class BookingRequest implements Comparable<BookingRequest> {

    private String requestId;
    private String studentId;
    private String resourceId;
    private TimeSlot timeSlot;
    private int priorityLevel;      // larger number = more urgent
    private long sequenceNumber;    // assigned on submission
    private BookingStatus status;

    public BookingRequest(String requestId, String studentId, String resourceId,
                          TimeSlot timeSlot, int priorityLevel) {
        // TODO: assign fields
    }

    public String getRequestId() { throw new UnsupportedOperationException("TODO"); }

    public String getStudentId() { throw new UnsupportedOperationException("TODO"); }

    public String getResourceId() { throw new UnsupportedOperationException("TODO"); }

    public TimeSlot getTimeSlot() { throw new UnsupportedOperationException("TODO"); }

    public int getPriorityLevel() { throw new UnsupportedOperationException("TODO"); }

    public long getSequenceNumber() { throw new UnsupportedOperationException("TODO"); }

    public void setSequenceNumber(long sequenceNumber) { throw new UnsupportedOperationException("TODO"); }

    public BookingStatus getStatus() { throw new UnsupportedOperationException("TODO"); }

    public void setStatus(BookingStatus status) { throw new UnsupportedOperationException("TODO"); }

    @Override
    public int compareTo(BookingRequest other) { throw new UnsupportedOperationException("TODO"); }
}
