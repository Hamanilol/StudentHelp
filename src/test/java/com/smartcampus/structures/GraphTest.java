package com.smartcampus.structures;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Tests for {@link Graph}: vertices, directed and two-way edges, validation and neighbours. */
class GraphTest {

    /** Lists the neighbours of a vertex as "B(2.0),D(5.0)" so a test can compare one string. */
    private static String neighbours(Graph<String> graph, String vertex) {
        StringBuilder text = new StringBuilder();
        for (Graph.Edge<String> edge : graph.getNeighbours(vertex)) {
            if (text.length() > 0) {
                text.append(",");
            }
            text.append(edge.getTarget()).append("(").append(edge.getWeight()).append(")");
        }
        return text.toString();
    }

    private static Graph<String> graphWithVertices(String... vertices) {
        Graph<String> graph = new Graph<>();
        for (String vertex : vertices) {
            graph.addVertex(vertex);
        }
        return graph;
    }

    // ---- vertices ----

    @Test
    void newGraphIsEmpty() {
        Graph<String> graph = new Graph<>();

        assertEquals(0, graph.vertexCount());
        assertEquals(0, graph.edgeCount());
    }

    @Test
    void addVertexIgnoresDuplicates() {
        Graph<String> graph = new Graph<>();
        graph.addVertex("A");
        graph.addVertex("A");

        assertEquals(1, graph.vertexCount());
        assertTrue(graph.hasVertex("A"));
    }

    @Test
    void nullVertexIsRejected() {
        Graph<String> graph = new Graph<>();

        assertThrows(IllegalArgumentException.class, () -> graph.addVertex(null));
    }

    @Test
    void hasVertexIsFalseForUnknownAndNull() {
        Graph<String> graph = graphWithVertices("A");

        assertFalse(graph.hasVertex("Z"));
        assertFalse(graph.hasVertex(null));
    }

    @Test
    void verticesKeepInsertionOrder() {
        Graph<String> graph = graphWithVertices("C", "A", "B");

        assertEquals("C", graph.getVertices().get(0));
        assertEquals("A", graph.getVertices().get(1));
        assertEquals("B", graph.getVertices().get(2));
    }

    // ---- edges ----

    @Test
    void bidirectionalEdgeCreatesBothDirections() {
        Graph<String> graph = graphWithVertices("A", "B");

        graph.addEdge("A", "B", 4, true);

        assertTrue(graph.hasEdge("A", "B"));
        assertTrue(graph.hasEdge("B", "A"));
        assertEquals(2, graph.edgeCount());   // edgeCount counts directed edges
    }

    @Test
    void oneWayEdgeGoesOnlyOneDirection() {
        Graph<String> graph = graphWithVertices("A", "B");

        graph.addEdge("A", "B", 4, false);

        assertTrue(graph.hasEdge("A", "B"));
        assertFalse(graph.hasEdge("B", "A"));
        assertEquals(1, graph.edgeCount());
    }

    @Test
    void duplicateEdgeIsIgnoredAndFirstWeightIsKept() {
        Graph<String> graph = graphWithVertices("A", "B");
        graph.addEdge("A", "B", 4, false);

        graph.addEdge("A", "B", 1, false);

        assertEquals(1, graph.edgeCount());
        assertEquals("B(4.0)", neighbours(graph, "A"));
    }

    @Test
    void addingTwoWayEdgeAfterOneWayOnlyAddsTheMissingDirection() {
        Graph<String> graph = graphWithVertices("A", "B");
        graph.addEdge("A", "B", 4, false);

        graph.addEdge("A", "B", 4, true);

        assertEquals(2, graph.edgeCount());
    }

    @Test
    void selfLoopTwoWayAddsOnlyOneEdge() {
        Graph<String> graph = graphWithVertices("A");

        graph.addEdge("A", "A", 3, true);

        assertEquals(1, graph.edgeCount());
        assertTrue(graph.hasEdge("A", "A"));
    }

    @Test
    void zeroWeightIsAllowed() {
        Graph<String> graph = graphWithVertices("A", "B");

        graph.addEdge("A", "B", 0, false);

        assertTrue(graph.hasEdge("A", "B"));
    }

    @Test
    void negativeWeightIsRejected() {
        Graph<String> graph = graphWithVertices("A", "B");

        assertThrows(IllegalArgumentException.class, () -> graph.addEdge("A", "B", -1, true));
        assertEquals(0, graph.edgeCount());
    }

    @Test
    void notANumberWeightIsRejected() {
        Graph<String> graph = graphWithVertices("A", "B");

        assertThrows(IllegalArgumentException.class, () -> graph.addEdge("A", "B", Double.NaN, true));
    }

    @Test
    void edgeToUnknownVertexIsRejected() {
        Graph<String> graph = graphWithVertices("A");

        assertThrows(IllegalArgumentException.class, () -> graph.addEdge("A", "Z", 1, true));
        assertThrows(IllegalArgumentException.class, () -> graph.addEdge("Z", "A", 1, true));
        assertEquals(0, graph.edgeCount());
    }

    @Test
    void hasEdgeIsFalseWhenEitherVertexIsUnknown() {
        Graph<String> graph = graphWithVertices("A");

        assertFalse(graph.hasEdge("A", "Z"));
        assertFalse(graph.hasEdge("Z", "A"));
    }

    // ---- neighbours ----

    @Test
    void getNeighboursReturnsOutgoingEdges() {
        // Lecture slide 13 graph (one-way edges): C goes to B (2) and D (5).
        Graph<String> graph = graphWithVertices("A", "B", "C", "D", "E");
        graph.addEdge("A", "B", 4, false);
        graph.addEdge("A", "C", 1, false);
        graph.addEdge("C", "B", 2, false);
        graph.addEdge("B", "D", 1, false);
        graph.addEdge("C", "D", 5, false);
        graph.addEdge("D", "E", 3, false);

        assertEquals("B(4.0),C(1.0)", neighbours(graph, "A"));
        assertEquals("B(2.0),D(5.0)", neighbours(graph, "C"));
        assertEquals("", neighbours(graph, "E"));   // E has no outgoing edges
    }

    @Test
    void twoWayExampleGraphGivesAlphabeticalNeighbourLists() {
        // Lecture A-F example, edges added in the slide 14 order.
        Graph<String> graph = graphWithVertices("A", "B", "C", "D", "E", "F");
        graph.addEdge("A", "B", 1, true);
        graph.addEdge("A", "C", 1, true);
        graph.addEdge("B", "D", 1, true);
        graph.addEdge("C", "D", 1, true);
        graph.addEdge("C", "E", 1, true);
        graph.addEdge("D", "F", 1, true);
        graph.addEdge("E", "F", 1, true);

        assertEquals("B(1.0),C(1.0)", neighbours(graph, "A"));
        assertEquals("A(1.0),D(1.0),E(1.0)", neighbours(graph, "C"));
        assertEquals("B(1.0),C(1.0),F(1.0)", neighbours(graph, "D"));
        assertEquals(14, graph.edgeCount());   // 7 pathways x 2 directions
    }

    @Test
    void getNeighboursOfUnknownVertexThrows() {
        Graph<String> graph = graphWithVertices("A");

        assertThrows(IllegalArgumentException.class, () -> graph.getNeighbours("Z"));
    }

    @Test
    void worksWithOtherVertexTypes() {
        Graph<Integer> graph = new Graph<>();
        graph.addVertex(1);
        graph.addVertex(2);

        graph.addEdge(1, 2, 5, true);

        assertTrue(graph.hasEdge(2, 1));
    }

    @Test
    void manyVerticesForceTheInternalTablesToGrow() {
        Graph<String> graph = new Graph<>();
        for (int i = 0; i < 500; i++) {
            graph.addVertex("V" + i);
        }
        for (int i = 0; i < 499; i++) {
            graph.addEdge("V" + i, "V" + (i + 1), 1, true);
        }

        assertEquals(500, graph.vertexCount());
        assertEquals(998, graph.edgeCount());
        assertTrue(graph.hasEdge("V250", "V251"));
        assertFalse(graph.hasEdge("V250", "V252"));
    }
}
