package com.smartcampus.algorithms;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link BreadthFirstSearch}. The main graph is the lecture's A-F example
 * (Week 12, slides 14 and 26), where BFS from A visits A, B, C, D, E, F.
 */
class BreadthFirstSearchTest {

    private static String text(DynamicArray<String> path) {
        StringBuilder text = new StringBuilder();
        for (String id : path) {
            if (text.length() > 0) {
                text.append(",");
            }
            text.append(id);
        }
        return text.toString();
    }

    /** Edges added in slide 14 order so every neighbour list is alphabetical. */
    private static Graph<String> lectureGraph() {
        Graph<String> graph = new Graph<>();
        for (String v : new String[] {"A", "B", "C", "D", "E", "F"}) {
            graph.addVertex(v);
        }
        graph.addEdge("A", "B", 1, true);
        graph.addEdge("A", "C", 1, true);
        graph.addEdge("B", "D", 1, true);
        graph.addEdge("C", "D", 1, true);
        graph.addEdge("C", "E", 1, true);
        graph.addEdge("D", "F", 1, true);
        graph.addEdge("E", "F", 1, true);
        return graph;
    }

    // ---- fewestHopsPath ----

    @Test
    void fewestHopsPathMatchesTheLectureTrace() {
        // Slide 26: A -> B -> D -> F (3 edges); A -> C -> E -> F is also 3, BFS finds B first.
        DynamicArray<String> path = BreadthFirstSearch.fewestHopsPath(lectureGraph(), "A", "F");

        assertEquals("A,B,D,F", text(path));
    }

    @Test
    void fewestHopsIgnoresWeights() {
        // The direct A-B pathway is very long, but it is still the fewest stops.
        Graph<String> graph = new Graph<>();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addEdge("A", "B", 100, true);
        graph.addEdge("A", "C", 1, true);
        graph.addEdge("C", "B", 1, true);

        assertEquals("A,B", text(BreadthFirstSearch.fewestHopsPath(graph, "A", "B")));
    }

    @Test
    void sourceEqualsDestinationGivesOneVertex() {
        assertEquals("C", text(BreadthFirstSearch.fewestHopsPath(lectureGraph(), "C", "C")));
    }

    @Test
    void neighbouringVerticesGiveTwoVertexPath() {
        assertEquals("A,C", text(BreadthFirstSearch.fewestHopsPath(lectureGraph(), "A", "C")));
    }

    @Test
    void pathCanBeFoundInTheOppositeDirection() {
        DynamicArray<String> path = BreadthFirstSearch.fewestHopsPath(lectureGraph(), "F", "A");

        assertEquals(4, path.size());               // 3 edges, 4 vertices
        assertEquals("F", path.get(0));
        assertEquals("A", path.get(3));
    }

    @Test
    void unreachableDestinationReturnsEmptyPath() {
        Graph<String> graph = lectureGraph();
        graph.addVertex("G");   // no edges

        assertTrue(BreadthFirstSearch.fewestHopsPath(graph, "A", "G").isEmpty());
        assertTrue(BreadthFirstSearch.fewestHopsPath(graph, "G", "A").isEmpty());
    }

    @Test
    void followsEdgeDirection() {
        Graph<String> graph = new Graph<>();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addEdge("A", "B", 1, false);

        assertEquals("A,B", text(BreadthFirstSearch.fewestHopsPath(graph, "A", "B")));
        assertTrue(BreadthFirstSearch.fewestHopsPath(graph, "B", "A").isEmpty());
    }

    @Test
    void cyclesDoNotCauseAnEndlessLoop() {
        // A-B-C-A is a cycle; D hangs off C.
        Graph<String> graph = new Graph<>();
        for (String v : new String[] {"A", "B", "C", "D"}) {
            graph.addVertex(v);
        }
        graph.addEdge("A", "B", 1, true);
        graph.addEdge("B", "C", 1, true);
        graph.addEdge("C", "A", 1, true);
        graph.addEdge("C", "D", 1, true);

        assertEquals("A,C,D", text(BreadthFirstSearch.fewestHopsPath(graph, "A", "D")));
    }

    @Test
    void unknownVertexThrows() {
        Graph<String> graph = lectureGraph();

        assertThrows(IllegalArgumentException.class, () -> BreadthFirstSearch.fewestHopsPath(graph, "A", "Q"));
        assertThrows(IllegalArgumentException.class, () -> BreadthFirstSearch.fewestHopsPath(graph, "Q", "A"));
    }

    // ---- reachableWithin ----

    @Test
    void reachableWithinRespectsMaxHops() {
        Graph<String> graph = lectureGraph();

        assertEquals("A", text(BreadthFirstSearch.reachableWithin(graph, "A", 0)));
        assertEquals("A,B,C", text(BreadthFirstSearch.reachableWithin(graph, "A", 1)));
        assertEquals("A,B,C,D,E", text(BreadthFirstSearch.reachableWithin(graph, "A", 2)));
        assertEquals("A,B,C,D,E,F", text(BreadthFirstSearch.reachableWithin(graph, "A", 3)));
    }

    @Test
    void reachableWithinLargeLimitStopsAtTheEdgeOfTheGraph() {
        assertEquals("A,B,C,D,E,F", text(BreadthFirstSearch.reachableWithin(lectureGraph(), "A", 100)));
    }

    @Test
    void reachableWithinListsEachVertexOnce() {
        // C has three neighbours and the graph has cycles, but nothing may repeat.
        DynamicArray<String> found = BreadthFirstSearch.reachableWithin(lectureGraph(), "C", 5);

        assertEquals(6, found.size());
    }

    @Test
    void reachableWithinIgnoresVerticesInOtherComponents() {
        Graph<String> graph = lectureGraph();
        graph.addVertex("G");

        assertEquals("A,B,C,D,E,F", text(BreadthFirstSearch.reachableWithin(graph, "A", 10)));
        assertEquals("G", text(BreadthFirstSearch.reachableWithin(graph, "G", 10)));
    }

    @Test
    void reachableWithinRejectsBadInput() {
        Graph<String> graph = lectureGraph();

        assertThrows(IllegalArgumentException.class, () -> BreadthFirstSearch.reachableWithin(graph, "Q", 1));
        assertThrows(IllegalArgumentException.class, () -> BreadthFirstSearch.reachableWithin(graph, "A", -1));
    }
}
