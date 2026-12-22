# Pattern Modules and Placement Roadmap

Follow the sequence; do not jump straight into advanced algorithms before the foundations are reliable.

## Module 0 — Foundations and Big-O
**Topics:** input constraints, time complexity, auxiliary space, arrays, strings, loops, functions, recursion basics.

**Exit check:** Explain why a double loop is O(n²), why a single scan is O(n), and why sorting commonly costs O(n log n).

## Module 1 — Arrays, Strings and Hashing
**Patterns:** frequency counting, map/set lookup, complement search, basic sorting.

**Repository problems:** Two Sum. Practice extensions: Valid Anagram, Group Anagrams, Longest Consecutive Sequence.

**Recognition:** duplicates, frequency, grouping, complements and membership checks.

**Exit check:** Implement a frequency map and solve Two Sum without using the same array element twice.

## Module 2 — Two Pointers, Sliding Window and Prefix Sums
**Patterns:** opposite-direction pointers, fast/slow pointers, fixed and variable windows, prefix frequencies.

**Repository problems:** Two Sum II, 3Sum, Longest Substring Without Repeating Characters, Minimum Size Subarray Sum, Subarray Sum Equals K.

**Important constraint:** the standard shrinking-window solution to Minimum Size Subarray Sum assumes positive values. For arbitrary negative values, use a different technique.

**Exit check:** Explain when a sliding window is valid and why prefix sum + frequency map handles negative values.

## Module 3 — Searching, Sorting, Stacks and Heaps
**Patterns:** binary search, modified binary search, stack, monotonic stack, top-K heap, intervals and selection.

**Repository problems:** Binary Search, Search in Rotated Sorted Array, Valid Parentheses, Min Stack, Daily Temperatures, Next Greater Element, Kth Largest, Top K Frequent, Merge Intervals.

**Exit check:** Maintain a search interval correctly; explain what an unresolved stack element represents; compare heap selection with sorting.

## Module 4 — Linked Lists, Trees and Graph Traversal
**Patterns:** pointer manipulation, tree DFS/BFS, graph DFS/BFS, grid traversal, multi-source BFS.

**Repository problems:** Linked List Cycle, Reverse Linked List, Level Order Traversal, Maximum Depth, Number of Islands, Number of Provinces, Rotting Oranges.

**Exit check:** Choose between DFS and BFS based on the requirement and explain visited-state handling.

## Module 5 — Graph Optimization and Greedy
**Patterns:** Union-Find, topological sorting, Dijkstra, Bellman-Ford, Floyd-Warshall, MST and greedy proofs.

**Repository problems:** Connected Components, Course Schedule, Network Delay Time, Cheapest Flights K Stops, Min Cost to Connect Points, advanced shortest-path and graph-combination modules.

**Exit check:** Explain algorithm choice from edge weights, negative edges, dependency constraints and connectivity.

## Module 6 — Recursion, Backtracking and Dynamic Programming
**Patterns:** choose/explore/undo, pruning, memoization, tabulation, 1D/grid/knapsack/subsequence/string/interval/digit/bitmask DP.

**Repository problems:** Subsets, Permutations, House Robber, Coin Change, LIS, Unique Paths, Partition Equal Subset Sum and advanced DP families.

**Exit check:** Define state, base case, transition, iteration order and complexity for a DP problem.

## Module 7 — Advanced Data Structures
**Patterns:** Segment Tree, lazy propagation, Fenwick Tree, advanced Trie, K-way Merge and Quickselect.

**Repository problems:** directories under `problems/27-*` through `problems/33-*`.

**Exit check:** Explain which operation each structure accelerates and what invariant it maintains.

## Module 8 — Timed Placement Practice
For each 30–45 minute session:
1. Clarify constraints and assumptions.
2. Explain brute force.
3. Choose and defend a pattern.
4. Write a dry run.
5. Implement.
6. Test edge cases.
7. Explain correctness and complexity.
8. Record mistakes and revisit after 1, 3 and 7 days.

Complete Modules 0–3 before advanced structures. Advanced topics do not replace reliable fundamentals.
