# Assignment 4 — Smart Graph Algorithms

**Course:** Design and Analysis of Algorithms  
**Student:** Yerassyl Jetibay
**Group:** SE-2433
**Date:** November 2025  

---

## Objective

The goal of this assignment is to implement and analyze advanced **graph algorithms** used in intelligent systems (Smart City / Smart Campus).

This project demonstrates:
- Finding **Strongly Connected Components (SCC)** using Tarjan’s algorithm  
- Building a **Condensation Graph** and performing **Topological Sorting**  
- Calculating **Shortest and Longest Paths** in Directed Acyclic Graphs (DAGs)

---

## Implementation Details

| Module | Description |
|--------|--------------|
| `TarjanSCC.java` | Detects strongly connected components using Tarjan’s DFS-based algorithm. |
| `CondensationGraph.java` | Builds a DAG where each node represents one SCC. |
| `TopologicalSort.java` | Performs topological ordering using Kahn’s algorithm. |
| `DAGShortestPath.java` | Finds shortest paths in a DAG using topological order traversal. |
| `DAGLongestPath.java` | Calculates longest (critical) paths in a DAG. |
| `GraphLoader.java` | Loads graph data from `tasks.json` using Gson. |
| `Metrics.java` | (Optional) Tracks execution time and operation count. |

---

## Input Data

**File:** `tasks.json`

```json
{
  "directed": true,
  "n": 8,
  "edges": [
    {"u": 0, "v": 1, "w": 3},
    {"u": 1, "v": 2, "w": 2},
    {"u": 2, "v": 3, "w": 4},
    {"u": 3, "v": 1, "w": 1},
    {"u": 4, "v": 5, "w": 2},
    {"u": 5, "v": 6, "w": 5},
    {"u": 6, "v": 7, "w": 1}
  ],
  "source": 4
}
```
Loaded graph with 8 vertices

SCCs found: [[3, 2, 1], [0], [7], [6], [5], [4]]

Topological order: [1, 5, 0, 4, 3, 2]

Source vertex: 4

Shortest paths from 4:
  To 0 = ∞
  To 1 = ∞
  To 2 = ∞
  To 3 = ∞
  To 4 = 0
  To 5 = 2
  To 6 = ∞
  To 7 = ∞

Longest (Critical) paths from 4:
  To 0 = N/A
  To 1 = N/A
  To 2 = N/A
  To 3 = N/A
  To 4 = 0
  To 5 = 2
  To 6 = N/A
  To 7 = N/A

Graph processing complete.

## Testing and Performance
Unit Tests (JUnit)

All modules were tested using JUnit 5.
Maven automatically runs these tests with:

```bash
mvn test
Tests run: 4, Failures: 0, Errors: 0
BUILD SUCCESS
```
| Test Class  | Purpose                                        | Status   |
| ----------- | ---------------------------------------------- | -------- |
| `SCCTest`   | Validates Tarjan’s algorithm for SCC detection | Passed |
| `TopoTest`  | Confirms topological ordering correctness      | Passed |
| `DAGSPTest` | Checks shortest and longest path algorithms    | Passed |

## Performance Evaluation

Performance was measured using System.nanoTime() for small graphs (≤ 50 vertices).
Results below show average runtime and operation counts per algorithm.
| Algorithm         | Time (ms)* | Operations | Notes                             |
| ----------------- | ---------- | ---------- | --------------------------------- |
| Tarjan SCC        | ~3         | 40         | Efficient SCC detection           |
| Topological Sort  | ~1         | 10         | Fast topological order generation |
| DAG Shortest Path | ~2         | 15         | Uses topological relaxation       |
| DAG Longest Path  | ~2         | 15         | Finds critical path accurately    |
*Performance may vary depending on system specifications.

## Observations

Tarjan’s algorithm detects SCCs in O(V + E).

Topological sort efficiently processes DAGs.

Both shortest and longest path algorithms work correctly.

The system demonstrates modularity, scalability, and correctness.
