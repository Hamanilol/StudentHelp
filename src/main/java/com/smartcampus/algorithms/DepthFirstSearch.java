package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import com.smartcampus.structures.HashTable;

/**
 * Depth-first search on a graph.
 *
 * <p><b>How it works:</b> from a start vertex, follow one unvisited neighbour as deep as
 * possible, then backtrack. Implemented with recursion (or an explicit {@code LinkedStack}).</p>
 *
 * <p><b>Why it is in the course scheduler:</b> in the conflict graph, two courses are joined if
 * their times overlap. For a student's chosen courses, DFS finds the connected components of the
 * conflict graph restricted to those courses. Any component with more than one course is a
 * <i>group of mutually clashing courses</i>, so one traversal reports every conflict group
 * instead of testing course pairs one by one.</p>
 *
 * <p><b>Target complexity:</b> time O(V + E) over the chosen subset; space O(V) (recursion depth
 * and visited set).</p>
 *
 * <p><b>Owner:</b> Member 4.</p>
 */
public class DepthFirstSearch {

    private DepthFirstSearch() { }

    /**
     * @param subset the vertices to consider (e.g. a student's selected course codes)
     * @return the connected components of the subgraph induced by {@code subset}
     */
    public static <V> DynamicArray<DynamicArray<V>> connectedComponents(Graph<V> graph, DynamicArray<V> subset) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Recursive helper that visits {@code current} and its unvisited neighbours inside the subset. */
    private static <V> void visit(Graph<V> graph, V current, HashTable<V, Boolean> inSubset,
                                  HashTable<V, Boolean> visited, DynamicArray<V> component) {
        throw new UnsupportedOperationException("TODO");
    }
}
