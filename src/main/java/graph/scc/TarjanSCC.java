package graph.scc;

import java.util.*;

public class TarjanSCC {
    private Map<Integer, List<Integer>> adj;
    private int time;
    private int[] low, disc;
    private boolean[] stackMember;
    private Deque<Integer> stack;
    private List<List<Integer>> result;

    public List<List<Integer>> findSCCs(Map<Integer, List<Integer>> graph) {
        adj = graph;
        int n = adj.size();
        time = 0;
        low = new int[n];
        disc = new int[n];
        stackMember = new boolean[n];
        stack = new ArrayDeque<>();
        result = new ArrayList<>();

        Arrays.fill(disc, -1);

        for (int v : adj.keySet()) {
            if (disc[v] == -1)
                dfs(v);
        }
        return result;
    }

    private void dfs(int u) {
        disc[u] = low[u] = ++time;
        stack.push(u);
        stackMember[u] = true;

        for (int v : adj.get(u)) {
            if (disc[v] == -1) {
                dfs(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (stackMember[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (low[u] == disc[u]) {
            List<Integer> scc = new ArrayList<>();
            int w;
            do {
                w = stack.pop();
                stackMember[w] = false;
                scc.add(w);
            } while (w != u);
            result.add(scc);
        }
    }
}
