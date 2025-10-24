# MST Algorithm Efficiency Analysis for City Transportation Optimization

## 1. Introduction

This repository contains the Java implementation and efficiency analysis of two classical graph algorithms—**Prim's Algorithm** and **Kruskal's Algorithm**—used to find the Minimum Spanning Tree (MST). The project's context is the optimization of a city's transportation network, where the goal is to find the lowest-cost set of connections that links all locations (nodes).

The primary objective is to compare the performance of both algorithms based on empirical data (execution time and operation count) generated from the implemented code.

---

## 2. Project Structure and Implementation Details

The project uses **Java** and **Maven** to manage the **Jackson Databind** dependency, which is used for reading input data from `ass_3_input.json` and generating the results file, `ass_3_output_generated.json`.

| File | Purpose |
| :--- | :--- |
| `pom.xml` | Maven configuration, including the Jackson dependency. |
| `ass_3_input.json` | Input file containing graph data (nodes and weighted edges). |
| `DSU.java` | Implements the **Disjoint Set Union (DSU)** data structure, essential for Kruskal's algorithm. |
| `MSTAlgorithms.java` | Contains the core implementation of `kruskalMST` and `primMST`. |
| `Main.java` | Entry point for reading, processing, and outputting JSON data. |

---

## 3. Experimental Results Summary

The algorithms were tested on two distinct, sparse graphs. Both algorithms correctly found the MST, yielding identical minimum total costs (16 and 6), thus validating their correctness.

### Test Graph Characteristics

| Graph ID | Vertices (N) | Edges (M) | Total Cost |
| :--- | :--- | :--- | :--- |
| **1** | 5 | 7 | 16 |
| **2** | 4 | 5 | 6 |

### Comparative Performance Metrics

| Metric | Prim's (Graph 1) | Kruskal's (Graph 1) | Prim's (Graph 2) | Kruskal's (Graph 2) |
| :--- | :--- | :--- | :--- | :--- |
| **Operations Count** | **42** | 37 | 29 | 31 |
| **Execution Time (ms)** | 1.52 | **1.28** | **0.87** | 0.92 |

---

## 4. Performance Analysis

### 4.1. Efficiency Comparison

The experimental data shows interesting differences in performance:

* **Graph 1 (5V, 7E):** **Kruskal's Algorithm** was faster and required fewer operations (1.28 ms and 37 operations) than Prim's (1.52 ms and 42 operations). This indicates that the DSU operations were highly efficient in this specific case.
* **Graph 2 (4V, 5E):** **Prim's Algorithm** was slightly faster (0.87 ms) and more efficient (29 operations) than Kruskal's (0.92 ms and 31 operations).

### 4.2. Theoretical Consistency

Both algorithms have a similar theoretical complexity for sparse graphs: $O(E \log V)$ or $O(E \log E)$. The empirical results show that neither is a definitive winner across all cases, confirming that the actual performance depends on the implementation's constant factors and the specific structure of the input graph.

## 5. Conclusion and Recommendation

### Recommendation

For transportation network optimization, which inherently deals with **sparse graphs**, both algorithms are strong candidates.

* Given the mixed results, the choice depends on prioritizing time vs. operations.
* **Kruskal's Algorithm** performed marginally better in the larger graph, making it a strong, efficient choice due to its simplicity and robust use of the DSU structure for connectivity checks.