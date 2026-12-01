package com.smartcampus.structures;

/**
 * A weighted graph stored as an adjacency list. Generic so the same class serves both the
 * campus map (vertices = building ids, weights = walking distance in metres) and the timetable
 * conflict graph (vertices = course codes, weight = 1).
 *
 * <p><b>How it works:</b> a {@link HashTable} maps each vertex to an integer index; a
 * {@link DynamicArray} at that index holds a {@link SinglyLinkedList} of outgoing
 * {@link Edge}s.</p>
 *
 * <p><b>Why an adjacency list (not a matrix):</b> a campus map is sparse (each building connects
 * to only a few others, so E is close to V). A list needs O(V + E) space and lets BFS/DFS/Dijkstra
 * visit only real neighbours, while a matrix needs O(V^2) space and O(V) per neighbour scan.</p>
 *
 * <p><b>Target complexity:</b> addVertex O(1) average; addEdge O(1) average; getNeighbours O(1)
 * average; space O(V + E).</p>
 *
 * <p><b>Owner:</b> Member 1 (Sprint 1 priority - Member 4's scheduler depends on it).</p>
 */
public class Graph<V> {

    /** A directed connection to {@code target} with a non-negative weight. */
    public static class Edge<V> {
        private V target;
        private double weight;

        public Edge(V target, double weight) {
            // TODO: assign fields
        }

        public V getTarget() { throw new UnsupportedOperationException("TODO"); }

        public double getWeight() { throw new UnsupportedOperationException("TODO"); }
    }

    private HashTable<V, Integer> vertexIndex;
    private DynamicArray<V> vertices;
    private DynamicArray<SinglyLinkedList<Edge<V>>> adjacency;
    private int edgeCount;

    public Graph() {
        // TODO: initialise internal structures
    }

    /** Adds a vertex; does nothing if it already exists. */
    public void addVertex(V vertex) { throw new UnsupportedOperationException("TODO"); }

    /**
     * Adds an edge. When {@code bidirectional} is true the reverse edge is added too
     * (pathways between buildings can be walked both ways). Both vertices must exist and the
     * weight must not be negative (Dijkstra requires this).
     */
    public void addEdge(V from, V to, double weight, boolean bidirectional) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean hasVertex(V vertex) { throw new UnsupportedOperationException("TODO"); }

    /** @return the outgoing edges of {@code vertex}; throws IllegalArgumentException if unknown. */
    public SinglyLinkedList<Edge<V>> getNeighbours(V vertex) { throw new UnsupportedOperationException("TODO"); }

    /** @return true if a direct edge from {@code from} to {@code to} exists. */
    public boolean hasEdge(V from, V to) { throw new UnsupportedOperationException("TODO"); }

    public DynamicArray<V> getVertices() { throw new UnsupportedOperationException("TODO"); }

    public int vertexCount() { throw new UnsupportedOperationException("TODO"); }

    public int edgeCount() { throw new UnsupportedOperationException("TODO"); }
}
