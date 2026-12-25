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
import java.util.Objects;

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
        this.requestId = requestId;
        this.studentId = studentId;
        this.resourceId = resourceId;
        this.timeSlot = timeSlot;
        this.priorityLevel = priorityLevel;
        this.sequenceNumber = 0L;
        this.status = BookingStatus.PENDING;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getResourceId() {
        return resourceId;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public long getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(long sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    @Override
    public int compareTo(BookingRequest other) {
        Objects.requireNonNull(other, "other must not be null");
        if (this.priorityLevel != other.priorityLevel) {
            return Integer.compare(other.priorityLevel, this.priorityLevel);
        }
        return Long.compare(this.sequenceNumber, other.sequenceNumber);
    }
}