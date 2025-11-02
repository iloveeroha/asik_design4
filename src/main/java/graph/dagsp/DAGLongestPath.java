package graph.dagsp;

import java.util.*;

public class DAGLongestPath {

    public Map<Integer, Integer> longestPath(Map<Integer, List<int[]>> graph, int source, List<Integer> topoOrder) {
        Map<Integer, Integer> dist = new HashMap<>();
        for (int v : graph.keySet()) dist.put(v, Integer.MIN_VALUE);
        dist.put(source, 0);

        for (int u : topoOrder) {
            if (dist.get(u) != Integer.MIN_VALUE) {
                for (int[] edge : graph.getOrDefault(u, List.of())) {
                    int v = edge[0], w = edge[1];
                    if (dist.get(v) < dist.get(u) + w) {
                        dist.put(v, dist.get(u) + w);
                    }
                }
            }
        }
        return dist;
    }
}
