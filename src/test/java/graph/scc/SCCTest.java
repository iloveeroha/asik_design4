package graph.scc;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class SCCTest {

    @Test
    void testSimpleSCC() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, List.of(1));
        graph.put(1, List.of(2));
        graph.put(2, List.of(0));
        graph.put(3, List.of());

        TarjanSCC scc = new TarjanSCC();
        List<List<Integer>> result = scc.findSCCs(graph);

        assertEquals(2, result.size());
        boolean hasCycle = result.stream().anyMatch(c -> c.containsAll(List.of(0, 1, 2)));
        assertTrue(hasCycle, "SCC [0,1,2] должна быть найдена");
    }
}
