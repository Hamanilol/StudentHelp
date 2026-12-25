package com.smartcampus.structures;

/**
 * A hash table using separate chaining.
 *
 * <p><b>How it works:</b> the key's hash code is turned into a bucket index. Each bucket holds a
 * chain of {@code Entry} nodes, so keys that collide share a bucket. When the load factor
 * (entries / buckets) would exceed 0.75 the table doubles its bucket count and re-hashes every
 * entry.</p>
 *
 * <p><b>Why chaining:</b> deletion is simple (unlink a node), performance degrades gradually
 * as the table fills, and it is easier to get right than open addressing.</p>
 *
 * <p><b>Rules:</b> null keys are rejected. Null values are allowed, so use
 * {@link #containsKey} to tell "absent" apart from "stored as null".</p>
 *
 * <p><b>Complexity:</b> put/get/remove average O(1), worst case O(n) if all keys collide;
 * resize is O(n) but amortised O(1) per insert; space O(n). The bucket array does not shrink.</p>
 *
 * <p><b>Owner:</b> Member 2.</p>
 */
public class HashTable<K, V> {

    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value, Entry<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private static final int INITIAL_CAPACITY = 16;
    private static final double MAX_LOAD_FACTOR = 0.75;

    private Entry<K, V>[] buckets;
    private int size;

    public HashTable() {
        buckets = newBuckets(INITIAL_CAPACITY);
    }

    /** Inserts or replaces the value for {@code key}. */
    public void put(K key, V value) {
        Entry<K, V> existing = findEntry(key);
        if (existing != null) {
            existing.value = value;
            return;
        }
        if (size + 1 > buckets.length * MAX_LOAD_FACTOR) {
            resize();
        }
        int index = indexFor(key);
        buckets[index] = new Entry<>(key, value, buckets[index]);
        size++;
    }

    /** @return the value for {@code key}, or null if absent. */
    public V get(K key) {
        Entry<K, V> entry = findEntry(key);
        return entry == null ? null : entry.value;
    }

    /** Removes the key. @return the removed value, or null if the key was absent. */
    public V remove(K key) {
        int index = indexFor(key);
        Entry<K, V> previous = null;
        for (Entry<K, V> e = buckets[index]; e != null; previous = e, e = e.next) {
            if (e.key.equals(key)) {
                if (previous == null) {
                    buckets[index] = e.next;
                } else {
                    previous.next = e.next;
                }
                size--;
                return e.value;
            }
        }
        return null;
    }

    public boolean containsKey(K key) {
        return findEntry(key) != null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** @return every key (order not guaranteed). */
    public DynamicArray<K> keys() {
        DynamicArray<K> result = new DynamicArray<>(size);
        for (Entry<K, V> head : buckets) {
            for (Entry<K, V> e = head; e != null; e = e.next) {
                result.add(e.key);
            }
        }
        return result;
    }

    /** @return every value (order not guaranteed). */
    public DynamicArray<V> values() {
        DynamicArray<V> result = new DynamicArray<>(size);
        for (Entry<K, V> head : buckets) {
            for (Entry<K, V> e = head; e != null; e = e.next) {
                result.add(e.value);
            }
        }
        return result;
    }

    /** Length of the longest chain; package-private, for tests and benchmarks. */
    int longestChain() {
        int longest = 0;
        for (Entry<K, V> head : buckets) {
            int length = 0;
            for (Entry<K, V> e = head; e != null; e = e.next) {
                length++;
            }
            longest = Math.max(longest, length);
        }
        return longest;
    }

    private Entry<K, V> findEntry(K key) {
        for (Entry<K, V> e = buckets[indexFor(key)]; e != null; e = e.next) {
            if (e.key.equals(key)) {
                return e;
            }
        }
        return null;
    }

    /** Maps a key to a bucket index in [0, buckets.length). */
    private int indexFor(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Key must not be null");
        }
        int hash = key.hashCode();
        // Mix the high bits into the low bits; floorMod keeps the index non-negative.
        return Math.floorMod(hash ^ (hash >>> 16), buckets.length);
    }

    /** Doubles the bucket array and re-hashes all entries. */
    private void resize() {
        Entry<K, V>[] old = buckets;
        buckets = newBuckets(old.length * 2);
        for (Entry<K, V> head : old) {
            Entry<K, V> e = head;
            while (e != null) {
                Entry<K, V> next = e.next;
                int index = indexFor(e.key);
                e.next = buckets[index];
                buckets[index] = e;
                e = next;
            }
        }
    }

    @SuppressWarnings("unchecked")
    private Entry<K, V>[] newBuckets(int capacity) {
        return (Entry<K, V>[]) new Entry[capacity];
    }
}
