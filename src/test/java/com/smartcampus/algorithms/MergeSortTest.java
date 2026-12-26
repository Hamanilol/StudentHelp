package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import java.util.Comparator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MergeSortTest {

    // makes an array holding the given numbers
    private DynamicArray<Integer> numbers(int... values) {
        DynamicArray<Integer> list = new DynamicArray<>();
        for (int value : values) {
            list.add(value);
        }
        return list;
    }

    // checks the array holds exactly these numbers in this order
    private void assertOrder(DynamicArray<Integer> list, int... expected) {
        assertEquals(expected.length, list.size());
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], list.get(i));
        }
    }

    @Test
    void sortsAscendingByComparator() {
        DynamicArray<Integer> list = numbers(5, 1, 4, 2, 3);
        MergeSort.sort(list, Comparator.naturalOrder());
        assertOrder(list, 1, 2, 3, 4, 5);
    }

    @Test
    void isStableForEqualKeys() {
        DynamicArray<String> list = new DynamicArray<>();
        list.add("B1");
        list.add("A1");
        list.add("B2");
        list.add("A2");
        // only the first letter is compared, so items with the same letter are equal
        Comparator<String> byLetter = Comparator.comparing(s -> s.charAt(0));
        MergeSort.sort(list, byLetter);
        assertEquals("A1", list.get(0));
        assertEquals("A2", list.get(1));
        assertEquals("B1", list.get(2));
        assertEquals("B2", list.get(3));
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        DynamicArray<Integer> empty = numbers();
        DynamicArray<Integer> one = numbers(7);
        MergeSort.sort(empty, Comparator.naturalOrder());
        MergeSort.sort(one, Comparator.naturalOrder());
        assertOrder(empty);
        assertOrder(one, 7);
    }

    @Test
    void handlesAlreadySortedAndReversedInput() {
        DynamicArray<Integer> sorted = numbers(1, 2, 3, 4);
        DynamicArray<Integer> reversed = numbers(4, 3, 2, 1);
        MergeSort.sort(sorted, Comparator.naturalOrder());
        MergeSort.sort(reversed, Comparator.naturalOrder());
        assertOrder(sorted, 1, 2, 3, 4);
        assertOrder(reversed, 1, 2, 3, 4);
    }
}
