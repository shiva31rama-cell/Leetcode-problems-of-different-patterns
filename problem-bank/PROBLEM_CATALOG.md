# Curated Problem Catalog

This is the inventory of problem modules in the repository, not a claim that every item has been independently solved by the learner.

## Foundational and core problems

| # | Problem | Main pattern | Difficulty | Repository path |
|---:|---|---|---|---|
| 1 | Two Sum | Hash map / complement | Easy | `problems/01-hashing/001-two-sum/` |
| 2 | Valid Anagram | Frequency counting | Easy | `problems/01-hashing/002-valid-anagram/` |
| 3 | Group Anagrams | Canonical key + hashing | Medium | `problems/01-hashing/003-group-anagrams/` |
| 4 | Longest Consecutive Sequence | Hash set / sequence boundaries | Medium | `problems/01-hashing/004-longest-consecutive-sequence/` |
| 5 | Two Sum II | Two pointers | Medium | `problems/02-two-pointers/001-two-sum-ii/` |
| 6 | 3Sum | Sorting + two pointers | Medium | `problems/02-two-pointers/002-3sum/` |
| 7 | Longest Substring Without Repeating Characters | Sliding window + set/map | Medium | `problems/03-sliding-window/001-longest-substring-without-repeating-characters/` |
| 8 | Minimum Size Subarray Sum | Variable sliding window | Medium | `problems/03-sliding-window/002-minimum-size-subarray-sum/` |
| 9 | Subarray Sum Equals K | Prefix sum + hash map | Medium | `problems/04-prefix-sum/001-subarray-sum-equals-k/` |
| 10 | Binary Search | Binary search | Easy | `problems/05-binary-search/001-binary-search/` |
| 11 | Search in Rotated Sorted Array | Modified binary search | Medium | `problems/05-binary-search/002-search-in-rotated-sorted-array/` |
| 12 | Valid Parentheses | Stack | Easy | `problems/06-stack/001-valid-parentheses/` |
| 13 | Min Stack | Stack + auxiliary minimum state | Medium | `problems/06-stack/002-min-stack/` |
| 14 | Daily Temperatures | Monotonic stack | Medium | `problems/07-monotonic-stack/001-daily-temperatures/` |
| 15 | Next Greater Element | Monotonic stack | Easy/Medium | `problems/07-monotonic-stack/002-next-greater-element/` |
| 16 | Linked List Cycle | Fast and slow pointers | Easy | `problems/08-linked-list/001-linked-list-cycle/` |
| 17 | Reverse Linked List | Pointer reversal | Easy | `problems/08-linked-list/002-reverse-linked-list/` |
| 18 | Binary Tree Level Order Traversal | Tree BFS | Medium | `problems/09-trees/001-binary-tree-level-order-traversal/` |
| 19 | Maximum Depth of Binary Tree | Tree DFS | Easy | `problems/09-trees/002-maximum-depth-of-binary-tree/` |
| 20 | Number of Islands | Grid DFS/BFS | Medium | `problems/10-graphs/001-number-of-islands/` |
| 21 | Number of Provinces | Graph traversal / DSU | Medium | `problems/10-graphs/002-number-of-provinces/` |
| 22 | Kth Largest Element | Heap / selection | Medium | `problems/11-heap/001-kth-largest-element/` |
| 23 | Top K Frequent Elements | Frequency + heap | Medium | `problems/11-heaps/002-top-k-frequent-elements/` |
| 24 | Jump Game | Greedy | Medium | `problems/12-greedy/001-jump-game/` |
| 25 | Assign Cookies | Greedy + two pointers | Easy | `problems/12-greedy/002-assign-cookies/` |
| 26 | Subsets | Backtracking | Medium | `problems/13-backtracking/001-subsets/` |
| 27 | Permutations | Backtracking | Medium | `problems/13-backtracking/002-permutations/` |
| 28 | House Robber | 1D DP | Medium | `problems/14-dynamic-programming/001-house-robber/` |
| 29 | Coin Change | Unbounded knapsack DP | Medium | `problems/14-dynamic-programming/002-coin-change/` |
| 30 | Implement Trie | Trie | Medium | `problems/15-trie/001-implement-trie/` |
| 31 | Word Search II / Trie + DFS | Trie + backtracking | Hard | `problems/15-trie/002-word-search-trie/` |
| 32 | Single Number | XOR | Easy | `problems/16-bit-manipulation/001-single-number/` |
| 33 | Counting Bits | Bit DP | Easy | `problems/16-bit-manipulation/002-counting-bits/` |
| 34 | Merge Intervals | Sorting + intervals | Medium | `problems/17-intervals/001-merge-intervals/` |
| 35 | Number of Connected Components | Union-Find / graph | Medium | `problems/18-union-find/001-number-of-connected-components/` |
| 36 | Course Schedule | Topological sort | Medium | `problems/19-topological-sort/001-course-schedule/` |
| 37 | Rotting Oranges | Multi-source BFS | Medium | `problems/20-multi-source-bfs/001-rotting-oranges/` |
| 38 | Network Delay Time | Dijkstra | Medium | `problems/21-shortest-path/001-network-delay-time/` |
| 39 | Longest Increasing Subsequence | Subsequence DP | Medium | `problems/22-subsequence-dp/001-longest-increasing-subsequence/` |
| 40 | Unique Paths | Grid DP | Medium | `problems/23-grid-dp/001-unique-paths/` |
| 41 | Partition Equal Subset Sum | 0/1 Knapsack | Medium | `problems/24-knapsack-dp/001-partition-equal-subset-sum/` |
| 42 | Min Cost to Connect Points | Minimum spanning tree | Medium | `problems/25-mst/001-min-cost-connect-points/` |

## Advanced families

- `27-segment-tree`: range sum, lazy propagation, min/max queries
- `28-fenwick-tree`: prefix/range sums, inversion count, 2D Fenwick tree
- `29-advanced-trie`: wildcard search, maximum XOR, prefix counts and deletion
- `30-floyd-warshall`: all-pairs shortest paths and path reconstruction / negative cycles
- `31-bellman-ford`: constrained flights and negative-cycle variants
- `32-k-way-merge`: merge K lists and smallest covering range
- `33-quickselect`: kth selection and three-way partition
- `34-interval-scheduling`: non-overlap, weighted scheduling and meeting rooms
- `35-string-dp`: edit distance, LCS, palindromic subsequence, distinct subsequences, interleaving
- `36-digit-dp`: repeated digits and restricted modulo state
- `37-bitmask-dp`: partition-to-K, TSP and assignment DP
- `38-advanced-graph-combinations`: bridges, SCC, 0-1 BFS, articulation points, DAG paths and Dijkstra state expansion

See [Advanced Families Solution Map](ADVANCED-FAMILIES-SOLUTION-MAP.md) for individual paths and implementation status.

## Status definitions

- **Present:** a problem directory or solution file exists.
- **Documented:** README explains the pattern and approach.
- **Test-documented:** dedicated test cases are present.
- **CI-checked:** the current workflow checks relevant structure or syntax.
- **Learner-mastered:** the learner has independently solved, explained and varied the problem. Track this only in `progress/LEARNING_TRACKER.md`.

These statuses are not interchangeable.
