package graph.topo;

import java.util.*;

public class TopologicalSort {

    public List<Integer> sort(Map<Integer, List<Integer>> graph) {
        Map<Integer, Integer> indegree = new HashMap<>();
        for (int v : graph.keySet()) indegree.put(v, 0);
        for (List<Integer> edges : graph.values()) {
            for (int v : edges) indegree.put(v, indegree.get(v) + 1);
        }

        Queue<Integer> q = new LinkedList<>();
        for (int v : indegree.keySet())
            if (indegree.get(v) == 0) q.add(v);

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : graph.get(u)) {
                indegree.put(v, indegree.get(v) - 1);
                if (indegree.get(v) == 0)
                    q.add(v);
            }
        }
        return order;
    }
}
