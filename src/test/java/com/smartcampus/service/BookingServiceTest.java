package com.smartcampus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.smartcampus.model.Booking;
import com.smartcampus.model.BookingRequest;
import com.smartcampus.model.BookingStatus;
import com.smartcampus.model.Resource;
import com.smartcampus.model.ResourceType;
import com.smartcampus.model.TimeSlot;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link BookingService}. Every test uses one lab ("LAB-1") and, unless it says
 * otherwise, the same Monday 09:00-10:00 slot, so a second request for it must wait.
 */
class BookingServiceTest {

    private static final TimeSlot MONDAY_9 = new TimeSlot(1, 9, 10);
    private static final TimeSlot MONDAY_10 = new TimeSlot(1, 10, 11);

    private ResourceService resources;
    private BookingService service;
    private Resource lab;

    @BeforeEach
    void setUp() {
        resources = new ResourceService();
        lab = new Resource("LAB-1", "Computer Lab 1", ResourceType.LAB, "Lab/Computer", "ITB", 30);
        resources.addResource(lab);
        service = new BookingService(resources);
    }

    private BookingRequest request(String id, String student, int priority) {
        return request(id, student, "LAB-1", MONDAY_9, priority);
    }

    private BookingRequest request(String id, String student, String resourceId, TimeSlot slot, int priority) {
        return new BookingRequest(id, student, resourceId, slot, priority);
    }

    /** Submits a request and processes it straight away. */
    private Booking submitAndProcess(BookingRequest request) {
        service.submitRequest(request);
        return service.processNextRequest();
    }

    // ---- confirming ----

    @Test
    void freeSlotIsConfirmed() {
        BookingRequest request = request("R1", "S1", 1);

        Booking booking = submitAndProcess(request);

        assertNotNull(booking);
        assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
        assertEquals(BookingStatus.CONFIRMED, request.getStatus());
        assertSame(request, booking.getRequest());
        assertEquals(Resource.DEFAULT_WEEKLY_SLOTS - 1, lab.getAvailableSlots());
        assertEquals(1, lab.getBookingCount());
    }

    @Test
    void bookingIdsAreUnique() {
        Booking first = submitAndProcess(request("R1", "S1", "LAB-1", MONDAY_9, 1));
        Booking second = submitAndProcess(request("R2", "S2", "LAB-1", MONDAY_10, 1));

        assertEquals("BKG-1", first.getBookingId());
        assertEquals("BKG-2", second.getBookingId());
    }

    @Test
    void differentSlotsOfTheSameResourceAreBothConfirmed() {
        assertNotNull(submitAndProcess(request("R1", "S1", "LAB-1", MONDAY_9, 1)));
        assertNotNull(submitAndProcess(request("R2", "S2", "LAB-1", MONDAY_10, 1)));
    }

    @Test
    void sameSlotOnDifferentResourcesIsBothConfirmed() {
        resources.addResource(new Resource("LAB-2", "Computer Lab 2", ResourceType.LAB, "Lab/Computer", "ITB", 30));

        assertNotNull(submitAndProcess(request("R1", "S1", "LAB-1", MONDAY_9, 1)));
        assertNotNull(submitAndProcess(request("R2", "S2", "LAB-2", MONDAY_9, 1)));
    }

    // ---- waiting list ----

    @Test
    void takenSlotGoesToWaitingList() {
        submitAndProcess(request("R1", "S1", 1));
        BookingRequest second = request("R2", "S2", 1);

        Booking booking = submitAndProcess(second);

        assertNull(booking);
        assertEquals(BookingStatus.WAITLISTED, second.getStatus());
        assertEquals(1, service.getWaitingListSize("LAB-1", MONDAY_9));
        assertEquals(1, lab.getBookingCount());   // the waiting request did not use the room
    }

    @Test
    void waitingListSizeCountsEveryWaitingRequest() {
        submitAndProcess(request("R1", "S1", 1));
        submitAndProcess(request("R2", "S2", 1));
        submitAndProcess(request("R3", "S3", 1));

        assertEquals(2, service.getWaitingListSize("LAB-1", MONDAY_9));
        assertEquals(0, service.getWaitingListSize("LAB-1", MONDAY_10));
        assertEquals(0, service.getWaitingListSize("LAB-2", MONDAY_9));
    }

    @Test
    void waitingListSizeIsZeroForNullInput() {
        assertEquals(0, service.getWaitingListSize(null, MONDAY_9));
        assertEquals(0, service.getWaitingListSize("LAB-1", null));
    }

    // ---- promotion ----

    @Test
    void higherPriorityIsPromotedFirst() {
        Booking original = submitAndProcess(request("R1", "S1", 1));
        BookingRequest low = request("R2", "S2", 1);
        BookingRequest urgent = request("R3", "S3", 5);
        submitAndProcess(low);      // arrives first, but low priority
        submitAndProcess(urgent);   // arrives later, high priority

        service.cancelBooking(original.getBookingId());

        assertEquals(BookingStatus.CONFIRMED, urgent.getStatus());
        assertEquals(BookingStatus.WAITLISTED, low.getStatus());
        assertEquals(1, service.getWaitingListSize("LAB-1", MONDAY_9));
    }

    @Test
    void equalPriorityPromotedByArrivalOrder() {
        Booking original = submitAndProcess(request("R1", "S1", 1));
        BookingRequest earlier = request("R2", "S2", 3);
        BookingRequest later = request("R3", "S3", 3);
        submitAndProcess(earlier);
        submitAndProcess(later);

        service.cancelBooking(original.getBookingId());

        assertEquals(BookingStatus.CONFIRMED, earlier.getStatus());
        assertEquals(BookingStatus.WAITLISTED, later.getStatus());
    }

    @Test
    void cancelPromotesWaitingRequest() {
        Booking original = submitAndProcess(request("R1", "S1", 1));
        BookingRequest waiting = request("R2", "S2", 1);
        submitAndProcess(waiting);
        int slotsBefore = lab.getAvailableSlots();

        boolean cancelled = service.cancelBooking(original.getBookingId());

        assertTrue(cancelled);
        assertEquals(BookingStatus.CANCELLED, original.getStatus());
        assertEquals(BookingStatus.CANCELLED, original.getRequest().getStatus());
        assertEquals(BookingStatus.CONFIRMED, waiting.getStatus());
        assertEquals(0, service.getWaitingListSize("LAB-1", MONDAY_9));
        // One booking was cancelled and one confirmed, so the room's free slots do not change.
        assertEquals(slotsBefore, lab.getAvailableSlots());
        assertEquals(2, lab.getBookingCount());
    }

    @Test
    void cancelWithNobodyWaitingFreesTheSlot() {
        Booking booking = submitAndProcess(request("R1", "S1", 1));

        assertTrue(service.cancelBooking(booking.getBookingId()));

        assertEquals(Resource.DEFAULT_WEEKLY_SLOTS, lab.getAvailableSlots());
        // The slot is free again, so a new request for it is confirmed at once.
        assertNotNull(submitAndProcess(request("R2", "S2", 1)));
    }

    @Test
    void promotedBookingCanBeCancelledToo() {
        Booking original = submitAndProcess(request("R1", "S1", 1));
        BookingRequest second = request("R2", "S2", 1);
        BookingRequest third = request("R3", "S3", 1);
        submitAndProcess(second);
        submitAndProcess(third);
        service.cancelBooking(original.getBookingId());   // promotes R2
        String promotedId = service.getBookingsForStudent("S2").get(0).getBookingId();

        assertTrue(service.cancelBooking(promotedId));    // promotes R3

        assertEquals(BookingStatus.CANCELLED, second.getStatus());
        assertEquals(BookingStatus.CONFIRMED, third.getStatus());
    }

    // ---- cancel validation ----

    @Test
    void cancelUnknownOrNullIdReturnsFalse() {
        assertFalse(service.cancelBooking("BKG-999"));
        assertFalse(service.cancelBooking(null));
    }

    @Test
    void cancellingTwiceOnlyWorksOnce() {
        Booking booking = submitAndProcess(request("R1", "S1", 1));

        assertTrue(service.cancelBooking(booking.getBookingId()));
        assertFalse(service.cancelBooking(booking.getBookingId()));
    }

    // ---- queue order ----

    @Test
    void requestsProcessedInArrivalOrder() {
        // Three requests for three different slots: all confirm, and the booking numbers
        // follow the order the requests were submitted in.
        BookingRequest first = request("R1", "S1", "LAB-1", MONDAY_9, 1);
        BookingRequest second = request("R2", "S2", "LAB-1", MONDAY_10, 1);
        BookingRequest third = request("R3", "S3", "LAB-1", new TimeSlot(1, 11, 12), 1);
        service.submitRequest(first);
        service.submitRequest(second);
        service.submitRequest(third);

        assertSame(first, service.processNextRequest().getRequest());
        assertSame(second, service.processNextRequest().getRequest());
        assertSame(third, service.processNextRequest().getRequest());
    }

    @Test
    void earlierRequestWinsTheSlotEvenWithLowerPriority() {
        // Priority only decides who is promoted from the waiting list. The request queue is
        // first come, first served, so the earlier request takes a free slot.
        BookingRequest early = request("R1", "S1", 1);
        BookingRequest laterButUrgent = request("R2", "S2", 9);
        service.submitRequest(early);
        service.submitRequest(laterButUrgent);

        service.processAllRequests();

        assertEquals(BookingStatus.CONFIRMED, early.getStatus());
        assertEquals(BookingStatus.WAITLISTED, laterButUrgent.getStatus());
    }

    @Test
    void submitStampsIncreasingSequenceNumbers() {
        BookingRequest first = request("R1", "S1", 1);
        BookingRequest second = request("R2", "S2", 1);

        service.submitRequest(first);
        service.submitRequest(second);

        assertEquals(1, first.getSequenceNumber());
        assertEquals(2, second.getSequenceNumber());
        assertEquals(BookingStatus.PENDING, first.getStatus());
    }

    @Test
    void pendingCountFollowsSubmitAndProcess() {
        service.submitRequest(request("R1", "S1", "LAB-1", MONDAY_9, 1));
        service.submitRequest(request("R2", "S2", "LAB-1", MONDAY_10, 1));
        assertEquals(2, service.getPendingRequestCount());

        service.processNextRequest();
        assertEquals(1, service.getPendingRequestCount());

        service.processAllRequests();
        assertEquals(0, service.getPendingRequestCount());
    }

    @Test
    void processingAnEmptyQueueReturnsNull() {
        assertNull(service.processNextRequest());
        service.processAllRequests();   // must not fail
        assertEquals(0, service.getPendingRequestCount());
    }

    // ---- lookups and validation ----

    @Test
    void bookingsForStudentReturnsOnlyThatStudentsBookings() {
        submitAndProcess(request("R1", "S1", "LAB-1", MONDAY_9, 1));
        submitAndProcess(request("R2", "S2", "LAB-1", MONDAY_10, 1));
        submitAndProcess(request("R3", "S1", "LAB-1", new TimeSlot(2, 9, 10), 1));

        assertEquals(2, service.getBookingsForStudent("S1").size());
        assertEquals(1, service.getBookingsForStudent("S2").size());
        assertEquals(0, service.getBookingsForStudent("S9").size());
        assertEquals(0, service.getBookingsForStudent(null).size());
    }

    @Test
    void waitingRequestsAreNotListedAsBookings() {
        submitAndProcess(request("R1", "S1", 1));
        submitAndProcess(request("R2", "S2", 1));   // waitlisted

        assertEquals(0, service.getBookingsForStudent("S2").size());
    }

    @Test
    void nullRequestIsRejected() {
        assertThrows(NullPointerException.class, () -> service.submitRequest(null));
    }

    @Test
    void serviceNeedsAResourceService() {
        assertThrows(NullPointerException.class, () -> new BookingService(null));
    }
}
