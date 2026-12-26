package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import java.util.Comparator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SearchAlgorithmsTest {

    // makes an array holding the given numbers
    private DynamicArray<Integer> numbers(int... values) {
        DynamicArray<Integer> list = new DynamicArray<>();
        for (int value : values) {
            list.add(value);
        }
        return list;
    }

    @Test
    void linearSearchReturnsAllMatches() {
        DynamicArray<Integer> matches = SearchAlgorithms.linearSearch(numbers(5, 1, 8, 2, 9), x -> x > 4);
        assertEquals(3, matches.size());
        assertEquals(5, matches.get(0));
        assertEquals(8, matches.get(1));
        assertEquals(9, matches.get(2));
    }

    @Test
    void linearSearchWithNoMatchReturnsEmpty() {
        DynamicArray<Integer> matches = SearchAlgorithms.linearSearch(numbers(1, 2, 3), x -> x > 10);
        assertTrue(matches.isEmpty());
    }

    @Test
    void binarySearchFindsExistingKey() {
        int index = SearchAlgorithms.binarySearch(numbers(10, 20, 30, 40, 50), 40, Comparator.naturalOrder());
        assertEquals(3, index);
    }

    @Test
    void binarySearchReturnsMinusOneWhenMissing() {
        int index = SearchAlgorithms.binarySearch(numbers(10, 20, 30), 25, Comparator.naturalOrder());
        assertEquals(-1, index);
    }

    @Test
    void binarySearchOnEmptyArray() {
        int index = SearchAlgorithms.binarySearch(numbers(), 5, Comparator.naturalOrder());
        assertEquals(-1, index);
    }
}
