package com.smartcampus.structures;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Tests for {@link LinkedStack}: last-in, first-out behaviour and empty-stack rules. */
class LinkedStackTest {

    @Test
    void newStackIsEmpty() {
        LinkedStack<String> stack = new LinkedStack<>();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void popReturnsItemsInReverseOrder() {
        LinkedStack<String> stack = new LinkedStack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");

        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void peekDoesNotRemove() {
        LinkedStack<String> stack = new LinkedStack<>();
        stack.push("A");
        stack.push("B");

        assertEquals("B", stack.peek());
        assertEquals("B", stack.peek());   // still there after the first peek
        assertEquals(2, stack.size());
    }

    @Test
    void popOnEmptyStackThrows() {
        LinkedStack<String> stack = new LinkedStack<>();

        assertThrows(IllegalStateException.class, stack::pop);
    }

    @Test
    void peekOnEmptyStackThrows() {
        LinkedStack<String> stack = new LinkedStack<>();

        assertThrows(IllegalStateException.class, stack::peek);
    }

    @Test
    void sizeFollowsPushAndPop() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        stack.push(1);
        stack.push(2);
        assertEquals(2, stack.size());

        stack.pop();
        assertEquals(1, stack.size());
        assertFalse(stack.isEmpty());
    }

    @Test
    void clearEmptiesTheStack() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        stack.push(1);
        stack.push(2);

        stack.clear();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertThrows(IllegalStateException.class, stack::pop);
    }

    @Test
    void stackIsUsableAfterBecomingEmpty() {
        LinkedStack<String> stack = new LinkedStack<>();
        stack.push("A");
        stack.pop();

        stack.push("B");

        assertEquals("B", stack.pop());
    }

    @Test
    void holdsManyItemsWithoutALimit() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        for (int i = 0; i < 10_000; i++) {
            stack.push(i);
        }

        assertEquals(10_000, stack.size());
        int top = stack.pop();
        assertEquals(9_999, top);
    }
}
