package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import com.smartcampus.structures.HashTable;

/**

 * <p><b>Owner:Yassine</b> Member 4.</p>
 */
public class DepthFirstSearch {

    private DepthFirstSearch() { }

   // Takes the courses a student chose and splits it into groups that clash, directly or through another course // 
public static <V> DynamicArray<DynamicArray<V>> connectedComponents(Graph<V> graph, DynamicArray<V> subset) {
    HashTable<V, Boolean> inSubset = new HashTable<>();
    HashTable<V, Boolean> visited = new HashTable<>();
    DynamicArray<DynamicArray<V>> components = new DynamicArray<>();

    for (int i = 0; i < subset.size(); i++) {
        inSubset.put(subset.get(i), true);
    }
    for (int i = 0; i < subset.size(); i++) {
        V start = subset.get(i);
        if (!visited.containsKey(start)) {          // The course is not in a group yet so start a new group
            DynamicArray<V> component = new DynamicArray<>();
            visit(graph, start, inSubset, visited, component);
            components.add(component);              
        }
    }
    return components;
}

    // Adds this course to the group and then does the same for each clashing course that hasn't been visited yet //
private static <V> void visit(Graph<V> graph, V current, HashTable<V, Boolean> inSubset,
                              HashTable<V, Boolean> visited, DynamicArray<V> component) {
    visited.put(current, true);                     
    component.add(current);                         
    for (Graph.Edge<V> edge : graph.getNeighbours(current)) { 
        V next = edge.getTarget();
        if (inSubset.containsKey(next) && !visited.containsKey(next)) { //  non visited courses
            visit(graph, next, inSubset, visited, component);   // search more
        }
    }
}
}
