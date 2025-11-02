package graph.topo;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class TopoTest {

    @Test
    void testTopoOrder() {
        Map<Integer, List<Integer>> dag = new HashMap<>();
        dag.put(0, List.of(1));
        dag.put(1, List.of(2));
        dag.put(2, List.of());
        dag.put(3, List.of(1, 2));

        TopologicalSort topo = new TopologicalSort();
        List<Integer> order = topo.sort(dag);

        int idx0 = order.indexOf(0);
        int idx1 = order.indexOf(1);
        int idx2 = order.indexOf(2);
        assertTrue(idx0 < idx1 && idx1 < idx2, "Топологический порядок должен сохранять зависимости 0→1→2");
    }
}
