# City Transportation Network Optimization (Minimum Spanning Tree)
## Project Overview
This project implements Prim’s and Kruskal’s algorithms in Java to solve the city transportation network optimization problem. The objective is to find a Minimum Spanning Tree (MST) that connects all districts with minimal road construction cost.

## Structure
Edge.java — Represents an edge in the graph.

MSTResult.java — Stores algorithm output: MST edges, total cost, operations count, execution time.

PrimAlgorithm.java — Prim’s algorithm implementation.

KruskalAlgorithm.java — Kruskal’s algorithm implementation.

Main.java — Loads input data, runs algorithms, writes results.

## How to Run
Place Edge.java, MSTResult.java, PrimAlgorithm.java, KruskalAlgorithm.java, and Main.java into the MSTass3 directory.

Put your input.json into this same directory.

Open your terminal or PowerShell and move to the parent directory of MSTass3 (for example, src).

## Compile and run:

Compile: javac MSTass3/*.java

Run: java MSTass3.Main

The output.json file will be created in the MSTass3 directory with algorithm results.

Input/Output Format
Input is defined in input.json and can describe multiple graphs. 
## Notes
Code is fully object-oriented and modular.

Results provide full transparency into performance and correctness.

The project is robust for empty or malformed inputs.