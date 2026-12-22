# Course Architecture

## Purpose

This repository is a structured DSA course for placement preparation. It teaches reusable problem-solving techniques rather than disconnected solutions. Java and Python share the algorithmic curriculum but have independent language tracks.

## Module map

| Module | Name | Prerequisites | Exit capability |
|---|---|---|---|
| 0 | Learning setup and complexity | None | Read constraints, estimate Big-O, use a repeatable solving workflow |
| 1 | Programming-language foundations | Basic computer use | Write correct functions, loops, arrays/lists, strings and simple recursion |
| 2 | Collections and DSA syntax | Module 1 | Select the right collection and use it idiomatically |
| 3 | Core data structures and patterns | Modules 1–2 | Recognize and implement foundational interview patterns |
| 4 | Trees and graphs | Modules 1–3 | Traverse, model connectivity, order dependencies and find paths |
| 5 | Recursion, backtracking and DP | Modules 1–3 | Model branching choices and state transitions |
| 6 | Advanced structures and algorithms | Modules 1–5 | Use advanced query structures and graph/DP families |
| 7 | Mixed interview practice | Modules 1–6 | Solve unfamiliar problems and explain trade-offs under time limits |

## Module 0 — Setup and problem-solving method

- Understand input size and constraints.
- Identify whether the answer needs existence, count, minimum/maximum, a path, or all combinations.
- Learn Big-O time and auxiliary-space analysis.
- Use the workflow: statement → brute force → bottleneck → optimized pattern → invariant/state → implementation → tests → complexity → explanation.

## Module 1 — Programming foundations

The Java and Python courses cover language syntax independently. The minimum exit test is to write a function, iterate an array/list, process a string, use conditions, handle boundary input, and explain a simple recursive call.

## Module 2 — Collections and syntax

Learn operation costs and usage trade-offs for maps, sets, dynamic arrays/lists, stacks, queues/deques, heaps/priority queues, sorting and binary-search utilities. Select a collection based on the operations required.

## Module 3 — Core patterns

Hashing, frequency maps, two pointers, sliding windows, prefix sums, difference arrays, binary search, fast/slow pointers, stacks, monotonic stacks, heaps, intervals, greedy and backtracking foundations.

## Module 4 — Trees and graphs

Tree DFS/BFS, BST, graph representations, grid traversal, connected components, multi-source BFS, Union-Find, topological sorting, shortest paths and minimum spanning trees.

## Module 5 — Recursion, backtracking and dynamic programming

Recursion trees, subsets, permutations, combinations, pruning, memoization, tabulation, 1D DP, grid DP, knapsack, subsequence DP, interval DP, state-machine DP, tree DP and bitmask DP.

## Module 6 — Advanced DSA

Fenwick trees, segment trees, lazy propagation, advanced tries, Floyd-Warshall, Bellman-Ford, Dijkstra variations, SCC, articulation points, bridges, 0-1 BFS, K-way merge, Quickselect, digit DP and advanced combinations.

## Module 7 — Interview simulation

- Mixed-topic problem classification
- 30–45 minute timed problem solving
- Verbal explanation before coding
- Complexity and correctness explanation
- Edge-case design
- Follow-up optimization
- Post-session error log and spaced revision

## Separate language tracks

- `courses/java/`: Java syntax, collections, implementation templates and Java-specific pitfalls.
- `courses/python/`: Python syntax, built-ins, collections, implementation templates and Python-specific pitfalls.

Do not copy code mechanically from one language to another. Preserve the algorithmic invariant but use language-native idioms.

## Problem-module contract

Preferred structure:

```text
problem/
├── README.md
├── java/Solution.java
├── python/solution.py
└── tests/test_cases.md
```

Legacy files may use class/file names required by a platform (such as `NumArray.java`) or descriptive names (such as `MinStack.java`). Such exceptions should be explicit in the problem README and validated by CI.

## Mastery policy

A module is complete for the learner only after:
1. Solving a basic example without copying.
2. Explaining recognition clues.
3. Deriving the optimized method and invariant/state.
4. Implementing in the active language.
5. Testing boundary and adversarial cases.
6. Stating complexity.
7. Solving a changed variation.
8. Explaining the approach aloud.


## Implemented Module 1 and Module 2 lessons

The hands-on Java and Python materials live under `courses/<language>/modules/`:

- Module 1: foundations lessons, runnable examples and independent exercises.
- Module 2: collection-selection lessons, runnable examples and collection-focused exercises.

Navigation: [Courses index](courses/README.md), [Java Module 1](courses/java/modules/01-programming-foundations/README.md), [Java Module 2](courses/java/modules/02-collections-and-dsa-tools/README.md), [Python Module 1](courses/python/modules/01-programming-foundations/README.md), [Python Module 2](courses/python/modules/02-collections-and-dsa-tools/README.md).
