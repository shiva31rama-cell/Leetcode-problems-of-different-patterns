# Brute Force First — Separate Learning Branch

This branch is intentionally separate from `main`. It gives you a place to attempt the direct solution, trace it manually, understand its cost, and only then compare it with the optimized implementation.

## Branch workflow

```text
main
 ├── optimized Java/Python solutions
 ├── problem explanations
 └── tests and visualizations

brute-force-and-dry-runs
 ├── brute-force/java/BruteForceCore.java
 ├── brute-force/python/brute_force_core.py
 ├── dry-runs/CORE-DRY-RUNS.md
 ├── dry-runs/ADVANCED-DRY-RUNS.md
 └── BRUTE-FORCE-AND-DRY-RUNS.md
```

## How to study a problem

1. Read only the problem statement and constraints.
2. Write the direct/brute-force idea in plain English.
3. Predict its time and auxiliary-space complexity.
4. Dry-run it in the table format: `step | current state | action | result`.
5. Implement the baseline from a blank editor. Do not copy the reference file.
6. Test one normal case, one boundary case and one failure/edge case.
7. Open the optimized solution on `main`.
8. Compare the exact repeated work removed by the optimization.
9. Re-implement the optimized version without looking.
10. Re-solve after 1, 3 and 7 days.

## Core problem implementations

The Java and Python baseline packs contain 39 named methods/classes for the core problems. They are consolidated into one readable file per language so that the baseline code can be compiled and searched without maintaining dozens of tiny files.

- [Java baselines](brute-force/java/BruteForceCore.java)
- [Python baselines](brute-force/python/brute_force_core.py)
- [Core dry runs](dry-runs/CORE-DRY-RUNS.md)
- [Advanced-family dry runs](dry-runs/ADVANCED-DRY-RUNS.md)

The packs intentionally use descriptive names such as `two_sum` and `twoSum`, not the LeetCode method names everywhere. They are practice references; use the original problem module when submitting to LeetCode.

## Core coverage — all 39 foundational modules

| # | Problem | Baseline idea | Baseline cost / learning note |
|---:|---|---|---|
| 1 | Two Sum | Check every pair | O(n²) time, O(1) extra space |
| 2 | Two Sum II | Check every pair even though the array is sorted | O(n²), ignores the sorted property |
| 3 | 3Sum | Enumerate all triplets and deduplicate | O(n³) plus result storage |
| 4 | Longest Substring Without Repeating Characters | Start at each index and extend with a set | O(n²) time, O(min(n, alphabet)) space |
| 5 | Minimum Size Subarray Sum | Enumerate start/end ranges and calculate sums | O(n²); assumes positive values for early break |
| 6 | Subarray Sum Equals K | Recompute every subarray sum | O(n²), handles negative values |
| 7 | Binary Search | Linear scan | O(n) |
| 8 | Search in Rotated Sorted Array | Linear scan | O(n) |
| 9 | Valid Parentheses | Repeatedly remove adjacent matching pairs | O(n²) worst case |
| 10 | Min Stack | Store values in a list and scan on getMin | push/pop O(1), getMin O(n) |
| 11 | Daily Temperatures | Look ahead for every day | O(n²) |
| 12 | Next Greater Element I | Find each value, then scan to its right | O(n*m) worst case |
| 13 | Linked List Cycle | Keep a set of visited node references | O(n) time, O(n) extra space |
| 14 | Reverse Linked List | Store node references and rewrite values | O(n) time, O(n) extra space; optimized version rewires pointers |
| 15 | Binary Tree Level Order Traversal | Revisit the tree separately for each depth | O(n*h) time, O(h) recursion stack plus output |
| 16 | Maximum Depth of Binary Tree | Straight recursive height definition | O(n); already asymptotically optimal |
| 17 | Number of Islands | Flood-fill every unseen land component | O(rows*cols); traversal is already asymptotically optimal |
| 18 | Number of Provinces | DFS over the adjacency matrix | O(n²); matrix scan is the relevant input cost |
| 19 | Kth Largest Element | Sort the complete array | O(n log n) |
| 20 | Top K Frequent Elements | Count frequencies and sort all distinct values | O(n + u log u), where u is the distinct count |
| 21 | Jump Game | Recursively try every reachable next index | Exponential worst case |
| 22 | Assign Cookies | Backtrack over possible child/cookie assignments | Exponential in the number of children/cookies |
| 23 | Subsets | Enumerate all bitmasks | O(n*2^n); output-size lower bound is already exponential |
| 24 | Permutations | Enumerate all possible orders | O(n*n!); output-size lower bound is factorial |
| 25 | House Robber | Recompute take/skip recursion | O(2^n) worst case |
| 26 | Coin Change | Try every coin recursively without memoization | Exponential in the amount/coin choices |
| 27 | Implement Trie | Store complete words and scan for prefix matches | O(W*L) prefix scan, where W is words and L is max length |
| 28 | Word Search II | Run independent board DFS for each word | O(W*R*C*4^L) upper-bound style estimate |
| 29 | Single Number | Count each value by rescanning the whole array | O(n²) |
| 30 | Counting Bits | Count bits independently for each integer | O(n log n) |
| 31 | Merge Intervals | Repeatedly compare all pairs and merge overlaps | O(n²) pair checks, plus final sort |
| 32 | Number of Connected Components | DFS from each unvisited node | O(V+E) with adjacency lists; already optimal |
| 33 | Course Schedule | DFS cycle detection | O(V+E); valid linear-time baseline |
| 34 | Rotting Oranges | Simulate minute-by-minute and rescan the grid | O(T*R*C), T is elapsed minutes |
| 35 | Network Delay Time | Bellman-Ford edge relaxation | O(V*E) |
| 36 | Longest Increasing Subsequence | Enumerate subsequences and check each | O(2^n*n) |
| 37 | Unique Paths | Plain recursive down/right branching | Exponential |
| 38 | Partition Equal Subset Sum | Recursively include or skip each value | O(2^n) |
| 39 | Min Cost to Connect All Points | Dense-graph Prim with a simple array scan | O(n²); already appropriate for a complete graph |

**Important distinction:** not every algorithm has a useful asymptotically slower brute-force version. Flood fill, DFS, and dense-graph Prim can already be the right baseline for their input representation. The pack labels these cases honestly instead of inventing an inferior algorithm just to call it brute force.

## Advanced coverage — all 36 advanced modules

The following are the direct baseline ideas to derive before studying the optimized structure. Some are custom DSA exercises rather than exact LeetCode problem clones.

| # | Advanced problem | Direct baseline to understand first | Optimized technique to compare |
|---:|---|---|---|
| 40 | Segment Tree — Range Sum Query Mutable | Scan the requested range on every query; update the backing array directly | Segment Tree |
| 41 | Lazy Segment Tree — Range Add + Range Sum | Apply each range update to every affected element and scan for sums | Lazy propagation |
| 42 | Segment Tree — Range Min/Max | Scan every requested range | Segment Tree |
| 43 | Fenwick Tree — Range Sum | Recompute prefix sums from the array | Fenwick Tree |
| 44 | Inversion Count + Coordinate Compression | Check every pair i<j | Merge-count / Fenwick |
| 45 | 2D Fenwick Tree | Scan every cell in the rectangle | 2D Fenwick Tree |
| 46 | Design Add and Search Words | Scan stored words and compare characters with wildcard matching | Trie + DFS |
| 47 | Maximum XOR Pair | Try all pairs | Binary Trie |
| 48 | Trie Prefix Frequency + Deletion | Scan all stored words and update matching counts | Trie with pass/end counts |
| 49 | Floyd-Warshall — All Pairs Shortest Path | Run a single-source shortest-path method from every vertex | Floyd-Warshall |
| 50 | Floyd-Warshall — Path Reconstruction / Negative Cycles | Repeated source searches plus an additional relaxation check | Distance + next/parent matrices |
| 51 | Cheapest Flights Within K Stops | Enumerate paths with at most K+1 edges | Bounded Bellman-Ford / DP |
| 52 | Bellman-Ford Negative Cycle Variants | Enumerate/relax paths repeatedly; inspect an additional relaxation pass | Bellman-Ford invariants |
| 53 | Merge K Sorted Lists | Repeatedly scan all K current list heads for the smallest | Min-heap / divide and conquer |
| 54 | Smallest Range Covering K Lists | Enumerate candidate range boundaries and verify every list | Heap + current minimum/maximum |
| 55 | Kth Largest via Quickselect | Sort the full array | Quickselect |
| 56 | Three-Way Partition | Fully sort the array | Dutch National Flag partition |
| 57 | Non-overlapping Intervals | Enumerate subsets of intervals and test compatibility | Greedy interval scheduling |
| 58 | Weighted Interval Scheduling | Enumerate subsets and sum compatible weights | DP + binary search |
| 59 | Meeting Rooms II | Compare overlap counts for candidate time points | Sweep line / min-heap |
| 60 | Edit Distance | Recurse through insert/delete/replace choices | 2D DP |
| 61 | Longest Common Subsequence | Recurse on matching and skipping characters | 2D DP |
| 62 | Longest Palindromic Subsequence | Enumerate subsequences and test whether each is a palindrome | Interval DP |
| 63 | Distinct Subsequences | Enumerate include/skip choices and count matching sequences | 2D DP |
| 64 | Interleaving String | Recursively choose the next character from either source string | 2D DP |
| 65 | Numbers With Repeated Digits | Inspect each integer up to N and check its digits | Digit DP / combinatorics |
| 66 | Digit Restrictions + Modulo State | Enumerate valid numbers up to the bound | Digit DP with tight/modulo state |
| 67 | Partition to K Equal Sum Subsets | Backtrack over bucket assignments | Bitmask DP / pruning |
| 68 | Traveling Salesperson Problem | Enumerate all city permutations | Bitmask DP |
| 69 | Assignment Problem | Enumerate every task/person assignment | Bitmask DP |
| 70 | Critical Connections | Remove each edge and recompute connected components | Tarjan bridge algorithm |
| 71 | Strongly Connected Components | Run reachability searches from every vertex and compare mutual reachability | Tarjan / Kosaraju |
| 72 | 0-1 BFS | Use a general Dijkstra priority queue for 0/1 weights | Deque-based 0-1 BFS |
| 73 | Articulation Points | Remove each vertex and count the resulting components | Tarjan low-link |
| 74 | DAG Shortest / Longest Paths | Repeated relaxation or enumerate paths | Topological-order DP |
| 75 | Dijkstra + State Expansion | Build the expanded state graph explicitly, then run general Dijkstra | State-aware shortest-path pruning |

## Dry-run format

For every problem, create a small trace:

| Step | Current state | Action | Why is it valid? | Next state |
|---:|---|---|---|---|

Do not write only the final output. The important part is explaining why the state changes.

## What a successful interview attempt looks like

You should be able to explain, without opening the optimized code:
- Why the baseline is correct.
- What makes it slow.
- Which repeated work the optimization removes.
- Which invariant/state is maintained.
- Why the optimized approach remains correct.
- Time and auxiliary-space complexity.
- One edge case that could break an incomplete implementation.
