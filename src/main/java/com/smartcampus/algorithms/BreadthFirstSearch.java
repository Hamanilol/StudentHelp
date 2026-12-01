package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;

/**
 * Breadth-first search on a graph.
 *
 * <p><b>How it works:</b> visit the start vertex, then all vertices one edge away, then two
 * edges away, and so on, using a FIFO {@code LinkedQueue} and a visited set.</p>
 *
 * <p><b>Why it is in the navigation feature:</b> BFS finds the route with the <i>fewest
 * stops</i> (hops) regardless of distance, which is a useful second option next to Dijkstra
 * ("fewest buildings to cross" vs "shortest walk"). It also answers "which buildings are
 * reachable within N hops?" and "is the destination reachable at all?".</p>
 *
 * <p><b>Target complexity:</b> time O(V + E); space O(V).</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class BreadthFirstSearch {

    private BreadthFirstSearch() { }

    /** @return vertices of the fewest-hops path from source to destination, or an empty array. */
    public static <V> DynamicArray<V> fewestHopsPath(Graph<V> graph, V source, V destination) {
        throw new UnsupportedOperationException("TODO");
    }

    /** @return every vertex reachable from {@code source} in at most {@code maxHops} edges. */
    public static <V> DynamicArray<V> reachableWithin(Graph<V> graph, V source, int maxHops) {
        throw new UnsupportedOperationException("TODO");
    }
}
