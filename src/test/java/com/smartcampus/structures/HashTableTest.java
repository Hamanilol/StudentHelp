package com.smartcampus.structures;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests for the component named by this class. Record the pass/fail outcome in the "Test Cases and Results" section of
 * the report.
 */
class HashTableTest {

    @Test
    void putThenGetReturnsValue() {
        HashTable<String, Integer> table = new HashTable<>();
        table.put("a", 1);
        assertEquals(1, table.get("a"));
        assertEquals(1, table.size());
    }

    @Test
    void putSameKeyReplacesValue() {
        HashTable<String, Integer> table = new HashTable<>();
        table.put("a", 1);
        table.put("a", 2);
        assertEquals(2, table.get("a"));
        assertEquals(1, table.size());
    }

    @Test
    void getMissingKeyReturnsNull() {
        HashTable<String, Integer> table = new HashTable<>();
        assertNull(table.get("missing"));
        assertFalse(table.containsKey("missing"));
    }

    @Test
    void removeDeletesEntry() {
        HashTable<String, Integer> table = new HashTable<>();
        table.put("a", 1);
        assertEquals(1, table.remove("a"));
        assertNull(table.remove("a"));
        assertTrue(table.isEmpty());
    }

    @Test
    void collidingKeysAreBothRetrievable() {
        HashTable<SameHash, Integer> table = new HashTable<>();
        table.put(new SameHash("a"), 1);
        table.put(new SameHash("b"), 2);
        table.put(new SameHash("c"), 3);
        assertEquals(3, table.longestChain());
        assertEquals(2, table.remove(new SameHash("b"))); // middle of the chain
        assertEquals(1, table.get(new SameHash("a")));
        assertEquals(3, table.get(new SameHash("c")));
    }

    @Test
    void resizeKeepsAllEntries() {
        HashTable<Integer, Integer> table = new HashTable<>();
        for (int i = -500; i < 500; i++) {
            table.put(i, i * 2);
        }
        assertEquals(1000, table.size());
        for (int i = -500; i < 500; i++) {
            assertEquals(i * 2, table.get(i));
        }
    }

    @Test
    void keysAndValuesReturnEveryEntry() {
        HashTable<String, Integer> table = new HashTable<>();
        table.put("a", 1);
        table.put("b", 2);
        assertEquals(2, table.keys().size());
        assertTrue(table.keys().contains("a") && table.keys().contains("b"));
        assertTrue(table.values().contains(1) && table.values().contains(2));
    }

    @Test
    void nullKeyIsRejected() {
        HashTable<String, Integer> table = new HashTable<>();
        assertThrows(IllegalArgumentException.class, () -> table.put(null, 1));
    }

    /** A key whose hash always collides. */
    private record SameHash(String name) {
        @Override
        public int hashCode() {
            return 42;
        }
    }
}
