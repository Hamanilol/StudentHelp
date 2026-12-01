package com.smartcampus.algorithms;

import com.smartcampus.model.Route;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import com.smartcampus.structures.HashTable;

/**
 * Dijkstra's shortest-path algorithm over the campus graph.
 *
 * <p><b>How it works:</b> keep the best-known distance to every building (initially infinity,
 * 0 for the source). Repeatedly take the closest unfinished building from a {@code MinHeap},
 * and try to improve the distance of each neighbour. Stop when the destination is taken.</p>
 *
 * <p><b>Design decisions:</b></p>
 * <ul>
 *   <li>Uses our own {@code MinHeap} so the work is O((V + E) log V) instead of O(V^2).</li>
 *   <li>"Lazy" updates: when a distance improves, a new heap entry is added rather than
 *       changing the old one (our heap has no decrease-key). Stale entries are skipped when
 *       polled. This keeps the heap simple at the cost of up to E entries.</li>
 *   <li>Requires non-negative weights; the graph rejects negative weights on insertion.</li>
 * </ul>
 *
 * <p><b>Target complexity:</b> time O((V + E) log V); space O(V + E).</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class Dijkstra {

    private Dijkstra() { }

    /**
     * @return the shortest route by distance, or an empty Route if the destination is
     *         unreachable. Throws IllegalArgumentException if either vertex is unknown.
     */
    public static Route findShortestPath(Graph<String> graph, String source, String destination) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Walks the "previous building" table backwards to build the ordered path. */
    private static DynamicArray<String> reconstructPath(HashTable<String, String> previous,
                                                        String source, String destination) {
        throw new UnsupportedOperationException("TODO");
    }
}
