package com.smartcampus.model;

/*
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
