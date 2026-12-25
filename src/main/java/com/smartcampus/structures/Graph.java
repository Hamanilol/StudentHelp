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
            this.target = target;
            this.weight = weight;
        }

        public V getTarget() {  
            return target;
        }

        public double getWeight() { 
            return weight;
        }
    }

    private HashTable<V, Integer> vertexIndex;
    private DynamicArray<V> vertices;
    private DynamicArray<SinglyLinkedList<Edge<V>>> adjacency;
    private int edgeCount;

    public Graph() {
        vertexIndex = new HashTable<>();
        vertices = new DynamicArray<>();
        adjacency = new DynamicArray<>();
        edgeCount = 0;
    }

    /** Adds a vertex; does nothing if it already exists. */
    public void addVertex(V vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex must not be null");
        }
        if (vertexIndex.containsKey(vertex)) {
            return;
        }
        vertexIndex.put(vertex, vertices.size());
        vertices.add(vertex);
        adjacency.add(new SinglyLinkedList<>());
    }

    /**
     * Adds an edge. When {@code bidirectional} is true the reverse edge is added too
     * (pathways between buildings can be walked both ways). Both vertices must exist and the
     * weight must not be negative (Dijkstra requires this).
     */
    public void addEdge(V from, V to, double weight, boolean bidirectional) {
        if (!hasVertex(from) || !hasVertex(to)) {
            throw new IllegalArgumentException("Both vertices must exist before adding an edge");
        }
        if (weight < 0 || Double.isNaN(weight)) {
            throw new IllegalArgumentException("Weight must not be negative: " + weight);
        }
        addDirectedEdge(from, to, weight);
        if (bidirectional && !from.equals(to)) {
            addDirectedEdge(to, from, weight);
        }
    }

    public boolean hasVertex(V vertex) {  
        return vertex != null && vertexIndex.containsKey(vertex);
    }

    /** @return the outgoing edges of {@code vertex}; throws IllegalArgumentException if unknown. */
    public SinglyLinkedList<Edge<V>> getNeighbours(V vertex) { if (!hasVertex(vertex)) {
            throw new IllegalArgumentException("Unknown vertex: " + vertex);
        }
        return adjacency.get(vertexIndex.get(vertex)); }

    /** @return true if a direct edge from {@code from} to {@code to} exists. */
    public boolean hasEdge(V from, V to) { if (!hasVertex(from)) {
            return false;
        }
        for (Edge<V> edge : getNeighbours(from)) {
            if (edge.getTarget().equals(to)) {
                return true;
            }
        }
        return false; }

    public DynamicArray<V> getVertices() { 
        return vertices;
    }

    public int vertexCount() { 
        return vertices.size();
    }

    public int edgeCount() { 
        return edgeCount;
    }
     /** Adds one directed edge unless it already exists. */
    private void addDirectedEdge(V from, V to, double weight) {
        if (hasEdge(from, to)) {
            return;
        }
        getNeighbours(from).addLast(new Edge<>(to, weight));
        edgeCount++;
    }
}
