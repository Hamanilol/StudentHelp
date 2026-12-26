package com.smartcampus.structures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DynamicArrayTest {

    // makes an array holding the given items
    private DynamicArray<String> listOf(String... items) {
        DynamicArray<String> list = new DynamicArray<>();
        for (String item : items) {
            list.add(item);
        }
        return list;
    }

    @Test
    void addGrowsBeyondInitialCapacity() {
        DynamicArray<Integer> list = new DynamicArray<>(2);
        for (int i = 0; i < 5; i++) {
            list.add(i);
        }
        assertEquals(5, list.size());
        assertEquals(4, list.get(4));
    }

    @Test
    void getReturnsElementAtIndex() {
        DynamicArray<String> list = listOf("A", "B");
        assertEquals("B", list.get(1));
    }

    @Test
    void insertShiftsElementsRight() {
        DynamicArray<String> list = listOf("A", "C");
        list.add(1, "B");
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    @Test
    void removeShiftsElementsLeft() {
        DynamicArray<String> list = listOf("A", "B", "C");
        list.remove(0);
        assertEquals(2, list.size());
        assertEquals("B", list.get(0));
        assertEquals("C", list.get(1));
    }

    @Test
    void invalidIndexThrowsException() {
        DynamicArray<String> list = new DynamicArray<>();
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }

    @Test
    void iteratorVisitsAllElementsInOrder() {
        String result = "";
        for (String item : listOf("A", "B", "C")) {
            result += item;
        }
        assertEquals("ABC", result);
    }
}
