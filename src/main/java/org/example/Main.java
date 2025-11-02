package org.example;

import utils.*;
import graph.scc.*;
import graph.topo.*;
import graph.dagsp.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Graph graph = GraphLoader.loadFromJson("src/main/resources/data/tasks.json");
        System.out.println("Loaded graph with " + graph.size() + " vertices");
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int u : graph.getAdj().keySet()) {
            adj.put(u, new ArrayList<>());
            for (Edge e : graph.getAdj().get(u))
                adj.get(u).add(e.to);
        }

        TarjanSCC tarjan = new TarjanSCC();
        List<List<Integer>> sccs = tarjan.findSCCs(adj);
        System.out.println("SCCs found: " + sccs);

        Map<Integer, List<Integer>> dag = CondensationGraph.buildCondensedGraph(sccs, adj);
        TopologicalSort topo = new TopologicalSort();
        List<Integer> topoOrder = topo.sort(dag);
        System.out.println("Topological order: " + topoOrder);

        Map<Integer, List<int[]>> weightedGraph = new HashMap<>();
        for (int u : graph.getAdj().keySet()) {
            weightedGraph.put(u, new ArrayList<>());
            for (Edge e : graph.getAdj().get(u))
                weightedGraph.get(u).add(new int[]{e.to, e.weight});
        }

        int source = 4;
        System.out.println("\nSource vertex: " + source);

        DAGShortestPath sp = new DAGShortestPath();
        Map<Integer, Integer> shortest = sp.shortestPath(weightedGraph, source, topoOrder);
        System.out.println("Shortest paths from " + source + ":");
        for (var v : shortest.entrySet()) {
            System.out.println("  To " + v.getKey() + " = " + (v.getValue() == Integer.MAX_VALUE ? "∞" : v.getValue()));
        }

        DAGLongestPath lp = new DAGLongestPath();
        Map<Integer, Integer> longest = lp.longestPath(weightedGraph, source, topoOrder);
        System.out.println("\nLongest (Critical) paths from " + source + ":");
        for (var v : longest.entrySet()) {
            System.out.println("  To " + v.getKey() + " = " + (v.getValue() == Integer.MIN_VALUE ? "N/A" : v.getValue()));
        }

        System.out.println("\n Graph processing complete.");
    }
}

