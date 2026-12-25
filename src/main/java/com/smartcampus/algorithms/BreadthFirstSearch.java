package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import com.smartcampus.structures.HashTable;
import com.smartcampus.structures.LinkedQueue;

/**
 * Breadth-first search on a graph.
 *
 * <p><b>How it works:</b> visit the start vertex, then all vertices one edge away, then two
 * edges away, and so on, using a FIFO {@code LinkedQueue} and a visited table.</p>
 *
 * <p><b>Why it is in the navigation feature:</b> BFS finds the route with the <i>fewest
 * stops</i> (hops) regardless of distance, a useful second option next to Dijkstra. It also
 * answers "which buildings are reachable within N hops?".</p>
 *
 * <p><b>Rules:</b> a vertex is marked visited when it is added to the queue, not when it is
 * removed. Neighbours are explored in the order their edges were added.</p>
 *
 * <p><b>Complexity:</b> time O(V + E); space O(V).</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class BreadthFirstSearch {

    private BreadthFirstSearch() { }

    /** @return vertices of the fewest-hops path from source to destination, or an empty array. */
    public static <V> DynamicArray<V> fewestHopsPath(Graph<V> graph, V source, V destination) {
        if (!graph.hasVertex(source) || !graph.hasVertex(destination)) {
            throw new IllegalArgumentException("Unknown vertex: " + source + " or " + destination);
        }

        HashTable<V, Boolean> visited = new HashTable<>();
        HashTable<V, V> parent = new HashTable<>();      // who discovered each vertex
        LinkedQueue<V> queue = new LinkedQueue<>();

        visited.put(source, true);
        queue.enqueue(source);

        while (!queue.isEmpty()) {
            V current = queue.dequeue();
            if (current.equals(destination)) {
                break;
            }
            for (Graph.Edge<V> edge : graph.getNeighbours(current)) {
                V next = edge.getTarget();
                if (!visited.containsKey(next)) {
                    visited.put(next, true);             // mark when ADDED to the queue
                    parent.put(next, current);
                    queue.enqueue(next);
                }
            }
        }

        DynamicArray<V> path = new DynamicArray<>();
        if (!visited.containsKey(destination)) {
            return path;                                 // unreachable: empty path
        }

        V step = destination;
        path.add(step);
        while (!step.equals(source)) {
            step = parent.get(step);
            path.add(step);
        }
        for (int i = 0, j = path.size() - 1; i < j; i++, j--) {
            V temp = path.get(i);
            path.set(i, path.get(j));
            path.set(j, temp);
        }
        return path;
    }

    /**
     * @return every vertex reachable from {@code source} in at most {@code maxHops} edges,
     *         including the source itself, in the order BFS visits them.
     */
    public static <V> DynamicArray<V> reachableWithin(Graph<V> graph, V source, int maxHops) {
        if (!graph.hasVertex(source)) {
            throw new IllegalArgumentException("Unknown vertex: " + source);
        }
        if (maxHops < 0) {
            throw new IllegalArgumentException("maxHops must not be negative");
        }

        HashTable<V, Integer> depth = new HashTable<>();  // hops from the source; also "visited"
        LinkedQueue<V> queue = new LinkedQueue<>();
        DynamicArray<V> result = new DynamicArray<>();

        depth.put(source, 0);
        queue.enqueue(source);

        while (!queue.isEmpty()) {
            V current = queue.dequeue();
            result.add(current);
            int currentDepth = depth.get(current);
            if (currentDepth == maxHops) {
                continue;                                // too far to go any further
            }
            for (Graph.Edge<V> edge : graph.getNeighbours(current)) {
                V next = edge.getTarget();
                if (!depth.containsKey(next)) {
                    depth.put(next, currentDepth + 1);
                    queue.enqueue(next);
                }
            }
        }
        return result;
    }
}