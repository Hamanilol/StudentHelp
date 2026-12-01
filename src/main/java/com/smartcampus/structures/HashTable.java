package com.smartcampus.structures;

/**
 * A hash table using separate chaining.
 *
 * <p><b>How it works:</b> a hash function turns the key into a bucket index. Each bucket holds a
 * chain of {@code Entry} nodes, so keys that collide share a bucket. When the load factor
 * (entries / buckets) exceeds a threshold (planned: 0.75) the table doubles its bucket count and
 * re-hashes every entry.</p>
 *
 * <p><b>Why chaining:</b> deletion is trivial (unlink a node), performance degrades gradually
 * instead of failing when the table is nearly full, and it is simpler to get correct than open
 * addressing.</p>
 *
 * <p><b>Why a hash table at all:</b> the brief asks for "rapid lookup" of resources; average O(1)
 * lookup by id beats O(n) scanning or O(log n) tree search. It is also reused for graph vertex
 * indexes, booking slots and course lookup.</p>
 *
 * <p><b>Target complexity:</b> put/get/remove average O(1), worst case O(n) if all keys collide;
 * resize is O(n) but amortised O(1) per insert; space O(n).</p>
 *
 * <p><b>Owner:</b> Member 2 (Sprint 1 priority - other members depend on it).</p>
 */
public class HashTable<K, V> {

    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;
    }

    private Entry<K, V>[] buckets;
    private int size;
    private static final double MAX_LOAD_FACTOR = 0.75;

    public HashTable() {
        // TODO: allocate initial buckets
    }

    /** Inserts or replaces the value for {@code key}. */
    public void put(K key, V value) { throw new UnsupportedOperationException("TODO"); }

    /** @return the value for {@code key}, or null if absent. */
    public V get(K key) { throw new UnsupportedOperationException("TODO"); }

    /** Removes the key. @return the removed value, or null if the key was absent. */
    public V remove(K key) { throw new UnsupportedOperationException("TODO"); }

    public boolean containsKey(K key) { throw new UnsupportedOperationException("TODO"); }

    public int size() { throw new UnsupportedOperationException("TODO"); }

    public boolean isEmpty() { throw new UnsupportedOperationException("TODO"); }

    /** @return every key (order not guaranteed). */
    public DynamicArray<K> keys() { throw new UnsupportedOperationException("TODO"); }

    /** @return every value (order not guaranteed). */
    public DynamicArray<V> values() { throw new UnsupportedOperationException("TODO"); }

    /** Maps a key to a bucket index in [0, buckets.length). */
    private int indexFor(K key) { throw new UnsupportedOperationException("TODO"); }

    /** Doubles the bucket array and re-hashes all entries. */
    private void resize() { throw new UnsupportedOperationException("TODO"); }
}
