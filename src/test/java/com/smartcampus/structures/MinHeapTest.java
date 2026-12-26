package com.smartcampus.structures;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.smartcampus.model.BookingRequest;
import com.smartcampus.model.TimeSlot;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link MinHeap}. The first group uses plain numbers (smallest first); the second
 * uses {@link BookingRequest}, whose natural order is "highest priority first, then earliest".
 */
class MinHeapTest {

    private static MinHeap<Integer> numberHeap() {
        return new MinHeap<>(Integer::compare);
    }

    private static BookingRequest request(String id, int priority, long sequence) {
        BookingRequest request = new BookingRequest(id, "S1", "LAB-1", new TimeSlot(1, 9, 10), priority);
        request.setSequenceNumber(sequence);
        return request;
    }

    /** Polls everything and joins it as "1,2,3" so a test can compare one string. */
    private static String drain(MinHeap<Integer> heap) {
        StringBuilder text = new StringBuilder();
        while (!heap.isEmpty()) {
            if (text.length() > 0) {
                text.append(",");
            }
            text.append(heap.poll());
        }
        return text.toString();
    }

    // ---- ordering ----

    @Test
    void pollReturnsHighestPriorityFirst() {
        MinHeap<BookingRequest> heap = new MinHeap<>(BookingRequest::compareTo);
        heap.offer(request("low", 1, 1));
        heap.offer(request("urgent", 5, 2));
        heap.offer(request("medium", 3, 3));

        assertEquals("urgent", heap.poll().getRequestId());
        assertEquals("medium", heap.poll().getRequestId());
        assertEquals("low", heap.poll().getRequestId());
    }

    @Test
    void equalPriorityFollowsComparatorTieBreak() {
        // Same priority, so the lower sequence number (earlier arrival) must come out first.
        MinHeap<BookingRequest> heap = new MinHeap<>(BookingRequest::compareTo);
        heap.offer(request("third", 2, 3));
        heap.offer(request("first", 2, 1));
        heap.offer(request("second", 2, 2));

        assertEquals("first", heap.poll().getRequestId());
        assertEquals("second", heap.poll().getRequestId());
        assertEquals("third", heap.poll().getRequestId());
    }

    @Test
    void numbersComeOutSmallestFirst() {
        MinHeap<Integer> heap = numberHeap();
        for (int n : new int[] {5, 1, 4, 2, 3}) {
            heap.offer(n);
        }

        assertEquals("1,2,3,4,5", drain(heap));
    }

    @Test
    void duplicateValuesAreAllKept() {
        MinHeap<Integer> heap = numberHeap();
        for (int n : new int[] {3, 1, 3, 1, 2}) {
            heap.offer(n);
        }

        assertEquals("1,1,2,3,3", drain(heap));
    }

    // ---- peek, poll, size ----

    @Test
    void peekDoesNotRemove() {
        MinHeap<Integer> heap = numberHeap();
        heap.offer(7);
        heap.offer(3);

        assertEquals(3, heap.peek());
        assertEquals(3, heap.peek());   // still there after the first peek
        assertEquals(2, heap.size());
    }

    @Test
    void pollOnEmptyHeapReturnsNull() {
        MinHeap<Integer> heap = numberHeap();

        assertNull(heap.poll());
        assertNull(heap.peek());
        assertTrue(heap.isEmpty());
    }

    @Test
    void sizeFollowsOfferAndPoll() {
        MinHeap<Integer> heap = numberHeap();
        heap.offer(1);
        heap.offer(2);
        assertEquals(2, heap.size());

        heap.poll();

        assertEquals(1, heap.size());
        assertFalse(heap.isEmpty());
    }

    @Test
    void heapIsUsableAfterBecomingEmpty() {
        MinHeap<Integer> heap = numberHeap();
        heap.offer(1);
        heap.poll();

        heap.offer(9);
        heap.offer(4);

        assertEquals("4,9", drain(heap));
    }

    // ---- growth ----

    @Test
    void heapGrowsBeyondInitialCapacity() {
        // The starting array is small (16), so 1,000 items force several resizes.
        MinHeap<Integer> heap = numberHeap();
        for (int n = 1000; n >= 1; n--) {
            heap.offer(n);
        }

        assertEquals(1000, heap.size());
        for (int expected = 1; expected <= 1000; expected++) {
            int next = heap.poll();
            assertEquals(expected, next);
        }
    }

    // ---- remove ----

    @Test
    void removeSpecificItemKeepsHeapValid() {
        MinHeap<Integer> heap = numberHeap();
        for (int n : new int[] {8, 3, 9, 1, 6, 2, 7, 4, 5}) {
            heap.offer(n);
        }

        assertTrue(heap.remove(4));

        assertEquals(8, heap.size());
        assertEquals("1,2,3,5,6,7,8,9", drain(heap));
    }

    @Test
    void removeTheRootTheLastAndAMissingItem() {
        MinHeap<Integer> heap = numberHeap();
        for (int n : new int[] {1, 2, 3, 4, 5}) {
            heap.offer(n);
        }

        assertTrue(heap.remove(1));      // the root
        assertTrue(heap.remove(5));      // a leaf (the largest)
        assertFalse(heap.remove(99));    // not in the heap
        assertFalse(heap.remove(null));  // null is never in the heap

        assertEquals("2,3,4", drain(heap));
    }

    @Test
    void removeFromSingleItemHeapEmptiesIt() {
        MinHeap<Integer> heap = numberHeap();
        heap.offer(42);

        assertTrue(heap.remove(42));

        assertTrue(heap.isEmpty());
        assertNull(heap.poll());
    }

    @Test
    void removeCanMoveTheReplacementUp() {
        // Removing 5 pulls the last item (2) into 5's place. 2 is smaller than 5's parent (4),
        // so it must move UP. If it stays put the heap is broken and values come out unsorted.
        MinHeap<Integer> heap = numberHeap();
        for (int n : new int[] {4, 5, 7, 3, 6, 1, 2}) {
            heap.offer(n);
        }

        assertTrue(heap.remove(5));

        assertEquals("1,2,3,4,6,7", drain(heap));
    }

    @Test
    void removeMovesTheLastItemUpOrDownAsNeeded() {
        // Random removals exercise both the "sift up" and "sift down" branches. Whatever is
        // left must still come out in sorted order.
        Random random = new Random(11);
        MinHeap<Integer> heap = numberHeap();
        boolean[] present = new boolean[300];
        // Insert in shuffled order so the last array slot is not always the largest value.
        int[] order = new int[300];
        for (int n = 0; n < 300; n++) {
            order[n] = n;
        }
        for (int n = 299; n > 0; n--) {
            int other = random.nextInt(n + 1);
            int swap = order[n];
            order[n] = order[other];
            order[other] = swap;
        }
        for (int n : order) {
            heap.offer(n);
            present[n] = true;
        }
        for (int i = 0; i < 150; i++) {
            int victim = random.nextInt(300);
            boolean wasPresent = present[victim];
            assertEquals(wasPresent, heap.remove(victim));
            present[victim] = false;
        }

        StringBuilder expected = new StringBuilder();
        for (int n = 0; n < 300; n++) {
            if (present[n]) {
                if (expected.length() > 0) {
                    expected.append(",");
                }
                expected.append(n);
            }
        }
        assertEquals(expected.toString(), drain(heap));
    }

    @Test
    void removingAWaitingRequestKeepsPriorityOrder() {
        MinHeap<BookingRequest> heap = new MinHeap<>(BookingRequest::compareTo);
        BookingRequest cancelled = request("cancelled", 4, 2);
        heap.offer(request("a", 5, 1));
        heap.offer(cancelled);
        heap.offer(request("c", 3, 3));

        assertTrue(heap.remove(cancelled));

        assertEquals("a", heap.poll().getRequestId());
        assertEquals("c", heap.poll().getRequestId());
        assertTrue(heap.isEmpty());
    }

    // ---- validation ----

    @Test
    void nullComparatorIsRejected() {
        assertThrows(NullPointerException.class, () -> new MinHeap<Integer>(null));
    }

    @Test
    void nullItemIsRejected() {
        MinHeap<Integer> heap = numberHeap();

        assertThrows(NullPointerException.class, () -> heap.offer(null));
        assertTrue(heap.isEmpty());
    }

    @Test
    void pollReturnsTheSameObjectThatWasOffered() {
        MinHeap<BookingRequest> heap = new MinHeap<>(BookingRequest::compareTo);
        BookingRequest only = request("only", 1, 1);
        heap.offer(only);

        assertSame(only, heap.poll());
    }
}
