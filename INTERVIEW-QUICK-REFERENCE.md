# DSA Interview Quick Reference

## Standard response template

**Clarify:** Input constraints, duplicates, ordering, negative values, empty input and whether a solution is guaranteed.

**Brute force:** State the direct method and complexity.

**Optimization:** Identify repeated work and the pattern that removes it.

**Invariant / state:** State what remains true after every iteration or what each DP state means.

**Dry run:** Track pointers, map, stack, queue, heap or DP entries.

**Correctness:** Explain why the algorithm finds a valid result and does not miss a better one.

**Complexity:** Include preprocessing, sorting, recursion stack and auxiliary memory.

## Pattern triggers (not automatic rules)

| Problem shape | Check these patterns |
|---|---|
| Pair / duplicate / count / complement | Hash map, set, sorting + pointers |
| Sorted pair / triplet | Two pointers |
| Contiguous range | Sliding window, prefix sum, monotonic deque |
| Range queries with updates | Fenwick tree, segment tree |
| Ordered answer space | Binary search on answer |
| Next greater/smaller | Monotonic stack |
| Top K / repeated min/max | Heap, Quickselect |
| Level or minimum unweighted steps | BFS |
| Weighted shortest path | Dijkstra / Bellman-Ford / 0-1 BFS / DAG relaxation |
| Dependencies | Topological sorting |
| Connectivity and merges | DFS/BFS or DSU |
| Enumerate valid choices | Backtracking |
| Optimal overlapping subproblems | Dynamic programming |
| Prefix lookups / words | Trie |

## Complexity reminders

- Hash map/set operations: average O(1); worst-case behaviour can differ.
- Sorting: typically O(n log n).
- Binary search: O(log n) on an ordered search space.
- Heap push/pop: O(log n).
- BFS/DFS: O(V+E) for adjacency-list graphs.
- Dijkstra with binary heap: commonly O((V+E) log V).
- Fenwick tree / segment tree point or range operations: commonly O(log n).
- Backtracking: depends on the search tree; output can be exponential.
- DP: number of states × transitions per state.

## Common mistakes

- Coding before clarifying constraints.
- Assuming every sliding-window sum works with negative values.
- Forgetting duplicates and boundary cases.
- Confusing a subsequence with a contiguous subarray.
- Marking graph nodes visited at the wrong time.
- Using Dijkstra with negative-weight edges.
- Ignoring auxiliary space.
- Claiming a greedy approach without explaining why the choice is safe.
- Claiming code is tested because it compiles.
