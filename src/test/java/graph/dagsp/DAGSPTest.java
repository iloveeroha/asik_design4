package graph.dagsp;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class DAGSPTest {

    @Test
    void testShortestPath() {
        Map<Integer, List<int[]>> graph = new HashMap<>();
        graph.put(0, List.of(new int[]{1, 1}, new int[]{2, 4}));
        graph.put(1, List.of(new int[]{2, 2}));
        graph.put(2, List.of());

        List<Integer> topoOrder = List.of(0, 1, 2);
        DAGShortestPath sp = new DAGShortestPath();
        Map<Integer, Integer> dist = sp.shortestPath(graph, 0, topoOrder);

        assertEquals(0, dist.get(0));
        assertEquals(1, dist.get(1));
        assertEquals(3, dist.get(2));
    }

    @Test
    void testLongestPath() {
        Map<Integer, List<int[]>> graph = new HashMap<>();
        graph.put(0, List.of(new int[]{1, 1}, new int[]{2, 4}));
        graph.put(1, List.of(new int[]{2, 2}));
        graph.put(2, List.of());

        List<Integer> topoOrder = List.of(0, 1, 2);
        DAGLongestPath lp = new DAGLongestPath();
        Map<Integer, Integer> dist = lp.longestPath(graph, 0, topoOrder);

        assertEquals(0, dist.get(0));
        assertEquals(1, dist.get(1));
        assertEquals(4, dist.get(2));
    }
}
