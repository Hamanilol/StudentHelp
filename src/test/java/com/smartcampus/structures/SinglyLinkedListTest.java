package com.smartcampus.structures;

import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests for the component named by this class. Record the pass/fail outcome in the "Test Cases and Results" section of
 * the report.
 */
class SinglyLinkedListTest {

    @Test
    void addFirstAndAddLastKeepOrder() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("b");
        list.addFirst("a");
        list.addLast("c");
        assertEquals("abc", join(list));
        assertEquals(3, list.size());
    }

    @Test
    void removeFirstOnEmptyListFails() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertThrows(NoSuchElementException.class, list::removeFirst);
    }

    @Test
    void removeByValueUpdatesHeadAndTail() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("a");
        list.addLast("b");
        list.addLast("c");
        assertTrue(list.remove("a"));
        assertTrue(list.remove("c"));
        assertFalse(list.remove("z"));
        list.addLast("d"); // only correct if the tail was updated
        assertEquals("bd", join(list));
    }

    @Test
    void iteratorVisitsAllNodes() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertFalse(list.iterator().hasNext());
        list.addLast("x");
        list.addLast("y");
        assertEquals("xy", join(list));
    }

    @Test
    void emptiedListCanBeReused() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addFirst("a");
        assertEquals("a", list.removeFirst());
        assertTrue(list.isEmpty());
        list.addLast("b");
        assertEquals("b", join(list));
    }

    private static String join(SinglyLinkedList<String> list) {
        StringBuilder text = new StringBuilder();
        for (String value : list) {
            text.append(value);
        }
        return text.toString();
    }
}
