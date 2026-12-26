package com.smartcampus.structures;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Tests for {@link LinkedQueue}: first-in, first-out behaviour and empty-queue rules. */
class LinkedQueueTest {

    @Test
    void newQueueIsEmpty() {
        LinkedQueue<String> queue = new LinkedQueue<>();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void dequeueReturnsItemsInArrivalOrder() {
        LinkedQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
        assertEquals("C", queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void peekDoesNotRemove() {
        LinkedQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("A");
        queue.enqueue("B");

        assertEquals("A", queue.peek());
        assertEquals("A", queue.peek());   // still the front after the first peek
        assertEquals(2, queue.size());
    }

    @Test
    void dequeueOnEmptyQueueThrows() {
        LinkedQueue<String> queue = new LinkedQueue<>();

        assertThrows(IllegalStateException.class, queue::dequeue);
    }

    @Test
    void peekOnEmptyQueueThrows() {
        LinkedQueue<String> queue = new LinkedQueue<>();

        assertThrows(IllegalStateException.class, queue::peek);
    }

    @Test
    void queueUsableAfterBecomingEmpty() {
        // Emptying the queue must reset both the front and the back pointer.
        LinkedQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("A");
        queue.dequeue();
        assertTrue(queue.isEmpty());

        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals(2, queue.size());
        assertEquals("B", queue.dequeue());
        assertEquals("C", queue.dequeue());
    }

    @Test
    void sizeFollowsEnqueueAndDequeue() {
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals(2, queue.size());

        queue.dequeue();

        assertEquals(1, queue.size());
        assertFalse(queue.isEmpty());
    }

    @Test
    void nullItemsAreRejected() {
        LinkedQueue<String> queue = new LinkedQueue<>();

        assertThrows(NullPointerException.class, () -> queue.enqueue(null));
        assertTrue(queue.isEmpty());
    }

    @Test
    void holdsManyItemsInOrder() {
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        for (int i = 0; i < 10_000; i++) {
            queue.enqueue(i);
        }

        assertEquals(10_000, queue.size());
        for (int i = 0; i < 10_000; i++) {
            int next = queue.dequeue();
            assertEquals(i, next);
        }
        assertTrue(queue.isEmpty());
    }
}
