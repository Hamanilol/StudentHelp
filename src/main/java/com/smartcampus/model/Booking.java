package com.smartcampus.model;

/**
 * A confirmed reservation: the outcome of a {@link BookingRequest} that obtained its slot.
 *
 * <p><b>Design decision:</b> kept separate from the request so the request (with its
 * priority data) can be discarded or re-queued without losing the permanent booking record.</p>
 *
 * <p><b>Owner:</b> Member 3.</p>
 */
public class Booking {

    private String bookingId;
    private BookingRequest request;
    private BookingStatus status;

    public Booking(String bookingId, BookingRequest request) {
        this.bookingId = bookingId;
        this.request = request;
        this.status = BookingStatus.CONFIRMED;
    }

    public String getBookingId() {
        return bookingId;
    }

    public BookingRequest getRequest() {
        return request;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }
}
