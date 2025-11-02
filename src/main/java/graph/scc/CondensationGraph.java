package graph.scc;

import java.util.*;

public class CondensationGraph {
    public static Map<Integer, List<Integer>> buildCondensedGraph(List<List<Integer>> sccs, Map<Integer, List<Integer>> graph) {
        Map<Integer, Integer> comp = new HashMap<>();
        for (int i = 0; i < sccs.size(); i++) {
            for (int v : sccs.get(i)) comp.put(v, i);
        }

        Map<Integer, List<Integer>> dag = new HashMap<>();
        for (int i = 0; i < sccs.size(); i++) dag.put(i, new ArrayList<>());

        for (int u : graph.keySet()) {
            for (int v : graph.get(u)) {
                int cu = comp.get(u);
                int cv = comp.get(v);
                if (cu != cv && !dag.get(cu).contains(cv)) {
                    dag.get(cu).add(cv);
                }
            }
        }
        return dag;
    }
}
