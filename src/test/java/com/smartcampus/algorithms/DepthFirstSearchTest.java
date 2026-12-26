package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DepthFirstSearchTest {

    // makes a graph with courses A, B, C, D and no links yet
    private Graph<String> fourCourses() {
        Graph<String> graph = new Graph<>();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        return graph;
    }

    // makes an array holding the given course codes
    private DynamicArray<String> listOf(String... items) {
        DynamicArray<String> list = new DynamicArray<>();
        for (String item : items) {
            list.add(item);
        }
        return list;
    }

    @Test
    void singleComponentWhenAllCoursesClash() {
        Graph<String> graph = fourCourses();
        graph.addEdge("A", "B", 1, true);
        graph.addEdge("B", "C", 1, true);
        graph.addEdge("C", "D", 1, true);
        DynamicArray<DynamicArray<String>> groups =
                DepthFirstSearch.connectedComponents(graph, listOf("A", "B", "C", "D"));
        assertEquals(1, groups.size());
        assertEquals(4, groups.get(0).size());
    }

    @Test
    void separateComponentsForIndependentClashes() {
        Graph<String> graph = fourCourses();
        graph.addEdge("A", "B", 1, true);
        graph.addEdge("C", "D", 1, true);
        DynamicArray<DynamicArray<String>> groups =
                DepthFirstSearch.connectedComponents(graph, listOf("A", "B", "C", "D"));
        assertEquals(2, groups.size());
        assertTrue(groups.get(0).contains("A") && groups.get(0).contains("B"));
        assertTrue(groups.get(1).contains("C") && groups.get(1).contains("D"));
    }

    @Test
    void noClashesGivesSingletonComponents() {
        DynamicArray<DynamicArray<String>> groups =
                DepthFirstSearch.connectedComponents(fourCourses(), listOf("A", "B", "C", "D"));
        assertEquals(4, groups.size());
        for (DynamicArray<String> group : groups) {
            assertEquals(1, group.size());
        }
    }

    @Test
    void subsetIgnoresVerticesOutsideSelection() {
        Graph<String> graph = fourCourses();
        graph.addEdge("A", "B", 1, true);
        graph.addEdge("B", "C", 1, true);
        // B is not chosen, so A and C are not linked
        DynamicArray<DynamicArray<String>> groups =
                DepthFirstSearch.connectedComponents(graph, listOf("A", "C"));
        assertEquals(2, groups.size());
        assertFalse(groups.get(0).contains("B"));
        assertFalse(groups.get(1).contains("B"));
    }
}
