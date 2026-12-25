package com.smartcampus.algorithms;

import com.smartcampus.model.Route;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import com.smartcampus.structures.HashTable;
import com.smartcampus.structures.MinHeap;

/**
 * Dijkstra's shortest-path algorithm over the campus graph.
 *
 * <p><b>How it works:</b> keep the best-known distance to every building (the source starts at 0).
 * Repeatedly take the closest unfinished building from a {@code MinHeap}, and try to improve the
 * distance of each neighbour. Stop when the destination is taken.</p>
 *
 * <p><b>Design decisions:</b></p>
 * <ul>
 *   <li>Uses our own {@code MinHeap} so the work is O((V + E) log V) instead of O(V^2).</li>
 *   <li>"Lazy" updates: when a distance improves, a new heap entry is added rather than changing
 *       the old one (our heap has no decrease-key). Outdated entries are skipped when polled.</li>
 *   <li>Requires non-negative weights; the graph rejects negative weights on insertion.</li>
 * </ul>
 *
 * <p><b>Complexity:</b> time O((V + E) log V); space O(V + E).</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class Dijkstra {

    /** A heap entry: a building and the distance at which it was reached. */
    private static class Entry {
        final String vertex;
        final double distance;

        Entry(String vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    private Dijkstra() { }

    /**
     * @return the shortest route by distance, or an empty Route if the destination is
     *         unreachable. Throws IllegalArgumentException if either vertex is unknown.
     */
    public static Route findShortestPath(Graph<String> graph, String source, String destination) {
        if (!graph.hasVertex(source) || !graph.hasVertex(destination)) {
            throw new IllegalArgumentException("Unknown building: " + source + " or " + destination);
        }

        HashTable<String, Double> distance = new HashTable<>();   // best distance found so far
        HashTable<String, String> previous = new HashTable<>();   // where we came from
        MinHeap<Entry> heap = new MinHeap<>((a, b) -> Double.compare(a.distance, b.distance));

        distance.put(source, 0.0);
        heap.offer(new Entry(source, 0.0));

        while (!heap.isEmpty()) {
            Entry current = heap.poll();

            // A shorter route to this building was found after this entry was added: skip it.
            if (current.distance > distance.get(current.vertex)) {
                continue;
            }
            // The closest unfinished building is the destination, so its distance is final.
            if (current.vertex.equals(destination)) {
                break;
            }

            for (Graph.Edge<String> edge : graph.getNeighbours(current.vertex)) {
                String next = edge.getTarget();
                double newDistance = current.distance + edge.getWeight();

                if (!distance.containsKey(next) || newDistance < distance.get(next)) {
                    distance.put(next, newDistance);
                    previous.put(next, current.vertex);
                    heap.offer(new Entry(next, newDistance));
                }
            }
        }

        if (!distance.containsKey(destination)) {
            return new Route(new DynamicArray<>(), 0);   // unreachable
        }
        return new Route(reconstructPath(previous, source, destination), distance.get(destination));
    }

    /** Walks the "previous building" table backwards to build the ordered path. */
    private static DynamicArray<String> reconstructPath(HashTable<String, String> previous,
                                                        String source, String destination) {
        DynamicArray<String> path = new DynamicArray<>();
        String step = destination;
        path.add(step);
        while (!step.equals(source)) {
            step = previous.get(step);
            path.add(step);
        }

        // The path was built from the end to the start, so reverse it.
        for (int i = 0, j = path.size() - 1; i < j; i++, j--) {
            String temp = path.get(i);
            path.set(i, path.get(j));
            path.set(j, temp);
        }
        return path;
    }
}