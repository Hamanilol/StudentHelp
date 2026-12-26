package com.smartcampus.algorithms;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.smartcampus.model.Route;
import com.smartcampus.structures.DynamicArray;
import com.smartcampus.structures.Graph;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link Dijkstra}. Expected answers were worked out by hand from the lecture
 * (Week 12, slide 13 graph and slide 37 self-check: A 0, B 3, C 1, D 4, E 7).
 */
class DijkstraTest {

    private static final double DELTA = 1e-9;

    /** Turns a path into "A,C,B,D" so a test can compare it as one string. */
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

    /** Slide 13: A->B 4, A->C 1, C->B 2, B->D 1, C->D 5, D->E 3, all one-way. */
    private static Graph<String> lectureGraph() {
        Graph<String> graph = new Graph<>();
        for (String v : new String[] {"A", "B", "C", "D", "E"}) {
            graph.addVertex(v);
        }
        graph.addEdge("A", "B", 4, false);
        graph.addEdge("A", "C", 1, false);
        graph.addEdge("C", "B", 2, false);
        graph.addEdge("B", "D", 1, false);
        graph.addEdge("C", "D", 5, false);
        graph.addEdge("D", "E", 3, false);
        return graph;
    }

    @Test
    void shortestPathOnSimpleGraph() {
        Route route = Dijkstra.findShortestPath(lectureGraph(), "A", "D");

        assertEquals("A,C,B,D", text(route.getBuildingIds()));
        assertEquals(4, route.getTotalDistance(), DELTA);
    }

    @Test
    void prefersLongerHopCountWhenShorterDistance() {
        // Direct A->B costs 4, but A->C->B costs 1 + 2 = 3.
        Route route = Dijkstra.findShortestPath(lectureGraph(), "A", "B");

        assertEquals("A,C,B", text(route.getBuildingIds()));
        assertEquals(3, route.getTotalDistance(), DELTA);
    }

    @Test
    void matchesTheLectureSelfCheckForEveryDestination() {
        Graph<String> graph = lectureGraph();

        assertEquals(0, Dijkstra.findShortestPath(graph, "A", "A").getTotalDistance(), DELTA);
        assertEquals(3, Dijkstra.findShortestPath(graph, "A", "B").getTotalDistance(), DELTA);
        assertEquals(1, Dijkstra.findShortestPath(graph, "A", "C").getTotalDistance(), DELTA);
        assertEquals(4, Dijkstra.findShortestPath(graph, "A", "D").getTotalDistance(), DELTA);
        assertEquals(7, Dijkstra.findShortestPath(graph, "A", "E").getTotalDistance(), DELTA);
        assertEquals("A,C,B,D,E", text(Dijkstra.findShortestPath(graph, "A", "E").getBuildingIds()));
    }

    @Test
    void twoWayEdgesGiveTheSameShortestRoute() {
        Graph<String> graph = new Graph<>();
        for (String v : new String[] {"A", "B", "C", "D"}) {
            graph.addVertex(v);
        }
        graph.addEdge("A", "B", 4, true);
        graph.addEdge("A", "C", 1, true);
        graph.addEdge("C", "B", 2, true);
        graph.addEdge("B", "D", 1, true);
        graph.addEdge("C", "D", 5, true);

        Route route = Dijkstra.findShortestPath(graph, "A", "D");
        Route backwards = Dijkstra.findShortestPath(graph, "D", "A");

        assertEquals("A,C,B,D", text(route.getBuildingIds()));
        assertEquals("D,B,C,A", text(backwards.getBuildingIds()));
        assertEquals(4, backwards.getTotalDistance(), DELTA);
    }

    @Test
    void sourceEqualsDestination() {
        Route route = Dijkstra.findShortestPath(lectureGraph(), "C", "C");

        assertEquals("C", text(route.getBuildingIds()));
        assertEquals(0, route.getTotalDistance(), DELTA);
    }

    @Test
    void unreachableDestinationReturnsEmptyRoute() {
        // The lecture graph is one-way, so nothing leads back to A.
        Route route = Dijkstra.findShortestPath(lectureGraph(), "E", "A");

        assertTrue(route.isEmpty());
        assertEquals(0, route.getTotalDistance(), DELTA);
    }

    @Test
    void isolatedVertexIsUnreachable() {
        Graph<String> graph = lectureGraph();
        graph.addVertex("Z");

        assertTrue(Dijkstra.findShortestPath(graph, "A", "Z").isEmpty());
        assertTrue(Dijkstra.findShortestPath(graph, "Z", "A").isEmpty());
    }

    @Test
    void unknownVertexThrows() {
        Graph<String> graph = lectureGraph();

        assertThrows(IllegalArgumentException.class, () -> Dijkstra.findShortestPath(graph, "A", "Q"));
        assertThrows(IllegalArgumentException.class, () -> Dijkstra.findShortestPath(graph, "Q", "A"));
        assertThrows(IllegalArgumentException.class, () -> Dijkstra.findShortestPath(graph, null, "A"));
    }

    @Test
    void zeroWeightEdgesAreHandled() {
        Graph<String> graph = new Graph<>();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addEdge("A", "B", 0, false);
        graph.addEdge("B", "C", 0, false);

        Route route = Dijkstra.findShortestPath(graph, "A", "C");

        assertEquals("A,B,C", text(route.getBuildingIds()));
        assertEquals(0, route.getTotalDistance(), DELTA);
    }

    @Test
    void equalCostRoutesGiveOneOfThem() {
        // A-B-D and A-C-D both cost 2, so either answer is correct.
        Graph<String> graph = new Graph<>();
        for (String v : new String[] {"A", "B", "C", "D"}) {
            graph.addVertex(v);
        }
        graph.addEdge("A", "B", 1, true);
        graph.addEdge("A", "C", 1, true);
        graph.addEdge("B", "D", 1, true);
        graph.addEdge("C", "D", 1, true);

        Route route = Dijkstra.findShortestPath(graph, "A", "D");

        assertEquals(2, route.getTotalDistance(), DELTA);
        assertEquals(3, route.getBuildingIds().size());
    }

    @Test
    void doesNotChangeTheGraph() {
        Graph<String> graph = lectureGraph();
        int edgesBefore = graph.edgeCount();

        Dijkstra.findShortestPath(graph, "A", "E");

        assertEquals(edgesBefore, graph.edgeCount());
        assertEquals(5, graph.vertexCount());
    }

    @Test
    void longChainOfBuildings() {
        Graph<String> graph = new Graph<>();
        for (int i = 0; i < 2000; i++) {
            graph.addVertex("V" + i);
        }
        for (int i = 0; i < 1999; i++) {
            graph.addEdge("V" + i, "V" + (i + 1), 2, true);
        }

        Route route = Dijkstra.findShortestPath(graph, "V0", "V1999");

        assertEquals(2000, route.getBuildingIds().size());
        assertEquals(3998, route.getTotalDistance(), DELTA);
    }

    /**
     * Cross-check against an independent method (Floyd-Warshall on a plain array) for every
     * pair of vertices in a random graph. Weights are whole numbers, so sums are exact.
     */
    @Test
    void agreesWithFloydWarshallOnARandomGraph() {
        int n = 25;
        Random random = new Random(7);
        double inf = Double.POSITIVE_INFINITY;
        double[][] best = new double[n][n];
        Graph<String> graph = new Graph<>();
        for (int i = 0; i < n; i++) {
            graph.addVertex("V" + i);
            for (int j = 0; j < n; j++) {
                best[i][j] = (i == j) ? 0 : inf;
            }
        }
        for (int e = 0; e < 70; e++) {
            int a = random.nextInt(n);
            int b = random.nextInt(n);
            int w = 1 + random.nextInt(20);
            if (a != b && !graph.hasEdge("V" + a, "V" + b)) {
                graph.addEdge("V" + a, "V" + b, w, false);   // one-way, so some pairs are unreachable
                best[a][b] = w;
            }
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (best[i][k] + best[k][j] < best[i][j]) {
                        best[i][j] = best[i][k] + best[k][j];
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Route route = Dijkstra.findShortestPath(graph, "V" + i, "V" + j);
                if (best[i][j] == inf) {
                    assertTrue(route.isEmpty(), "V" + i + " to V" + j + " should be unreachable");
                } else {
                    assertEquals(best[i][j], route.getTotalDistance(), DELTA, "V" + i + " to V" + j);
                    assertEquals("V" + i, route.getBuildingIds().get(0));
                    assertEquals("V" + j, route.getBuildingIds().get(route.getBuildingIds().size() - 1));
                }
            }
        }
    }
}
