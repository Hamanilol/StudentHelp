package com.smartcampus.structures;

/**
 * A LIFO stack built on linked nodes.
 *
 * <p><b>Why:</b> the navigation history needs "go back to the previous route", which is exactly
 * last-in-first-out. Linked nodes give O(1) push/pop with no resizing. The stack has its own
 * private node class (rather than reusing {@link SinglyLinkedList}) so it can be built and tested
 * independently of other members' work.</p>
 *
 * <p><b>Target complexity:</b> push, pop, peek O(1); space O(n).</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class LinkedStack<T> {

    private static class Node<T> {
        T value;
        Node<T> next;
        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> top;
    private int size;

    public LinkedStack() {
        // initialise empty stack
        top = null;
        size = 0;
    }

    public void push(T value) { 
        top = new Node<>(value, top);
        size++; }

    /** Removes and returns the top item;otherwise it should throw IllegalStateException if its empty. */
    public T pop() {  if (isEmpty()) {
            throw new IllegalStateException("Cannot pop from an empty stack");
        }
        T value = top.value;
        top = top.next;
        size--;
        return value; }

    /** Returns the top item without removing it; otherwise it should throw IllegalStateException if its empty. */
    public T peek() {  if (isEmpty()) {
            throw new IllegalStateException("Cannot peek at an empty stack");
        }
        return top.value;}

    public boolean isEmpty() { return top == null; }

    public int size() { return size; }

    public void clear() {  
        top = null;
        size = 0; }
}
