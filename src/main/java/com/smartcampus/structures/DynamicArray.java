package com.smartcampus.structures;

import java.util.Iterator;
import java.util.NoSuchElementException;


public class DynamicArray<T> implements Iterable<T> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] elements;
    private int size;

    // Creates a list with the default capacity.//
    public DynamicArray() {
        this(DEFAULT_CAPACITY);
    }
    
    // Creates a list with the chosen starting capacity.//
    public DynamicArray(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("The capacity cannot be a negative number." + initialCapacity);
        }
        elements = new Object[initialCapacity];
    }

    // Adds an element to the end. //
    public void add(T element) {
        if (size == elements.length) {
            grow();
        }
        elements[size] = element;
        size++;
    }

    // Inserts an element at a specific index, shifting the other elements right.//
    public void add(int index, T element) {
    if (index < 0 || index > size) {
        throw new IndexOutOfBoundsException("Index " + index + " size " + size);
    }
    if (size == elements.length) {
        grow();
    }
    for (int i = size; i > index; i--) {
        elements[i] = elements[i - 1];
    }
    elements[index] = element;
    size++;
}
    // Returns the element at the given index.//
    public T get(int index) {         
        checkIndex(index);
        return (T) elements[index]; }
    
    // Replaces or adds the element at the given index.//
    
    public void set(int index, T element) {
        checkIndex(index);
        elements[index] = element;
    }

    // Removes and returns the element at {@code index}, shifting later elements left. //
    public T remove(int index) {
    T removed = get(index);
    for (int i = index; i < size - 1; i++) {
        elements[i] = elements[i + 1];
    }
    size--;
    return removed;
}

// return index of the first found element  or -1 if not found. //
public int indexOf(T element) {
    for (int i = 0; i < size; i++) {
        if (element == null ? elements[i] == null : element.equals(elements[i])) {
            return i;
        }
    }
    return -1;
}
    // Checks if the element is in the list.//
    public boolean contains(T element) {return indexOf(element) != -1;}
    // Returns the number of elements.//
    public int size() { return size; }
    // Checks if the list has no elements.//
    public boolean isEmpty() { return size == 0; }

    // Removes all elements from the list.//
    public void clear() {
    for (int i = 0; i < size; i++) {
        elements[i] = null;
    }
    size = 0;
}

    @Override
    // Lets a for-each loop go through the entire list.//
public Iterator<T> iterator() {
    return new Iterator<T>() {
        private int next = 0;

        @Override
        public boolean hasNext() {
            return next < size;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return get(next++);
        }
    };
}

    // Doubles the capacity when the array is full. //
    private void grow() {
        int newCapacity = Math.max(1, elements.length * 2);
        Object[] bigger = new Object[newCapacity];
        System.arraycopy(elements, 0, bigger, 0, size);
        elements = bigger;
    }

    // Throws IndexOutOfBoundsException when the index is not found. //
    private void checkIndex(int index) { 
        
        if (index < 0 || index >=size){
            throw new IndexOutOfBoundsException ("Index"+ index + " size " + size); 
        }
      
    }
}
