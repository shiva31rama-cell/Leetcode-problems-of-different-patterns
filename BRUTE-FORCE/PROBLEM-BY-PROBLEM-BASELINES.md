# Problem-by-Problem Brute-Force Index

Every link below opens a problem-specific baseline and dry-run. These are intentionally simple starting points; compare them with the optimized implementation in the normal problem folder.

## Core track

01. [Two Sum](../problems/01-hashing/001-two-sum/brute-force/README.md) — Hash map / complement
02. [Two Sum II](../problems/02-two-pointers/001-two-sum-ii/brute-force/README.md) — Two pointers
03. [3Sum](../problems/02-two-pointers/002-3sum/brute-force/README.md) — Three loops / enumeration
04. [Longest Substring Without Repeating Characters](../problems/03-sliding-window/001-longest-substring-without-repeating-characters/brute-force/README.md) — Substring enumeration
05. [Minimum Size Subarray Sum](../problems/03-sliding-window/002-minimum-size-subarray-sum/brute-force/README.md) — Subarray enumeration
06. [Subarray Sum Equals K](../problems/04-prefix-sum/001-subarray-sum-equals-k/brute-force/README.md) — Subarray enumeration
07. [Binary Search](../problems/05-binary-search/001-binary-search/brute-force/README.md) — Linear scan
08. [Search in Rotated Sorted Array](../problems/05-binary-search/002-search-in-rotated-sorted-array/brute-force/README.md) — Linear scan
09. [Valid Parentheses](../problems/06-stack/001-valid-parentheses/brute-force/README.md) — Repeated cancellation
10. [Min Stack](../problems/06-stack/002-min-stack/brute-force/README.md) — Plain stack + scan
11. [Daily Temperatures](../problems/07-monotonic-stack/001-daily-temperatures/brute-force/README.md) — Forward scan per index
12. [Next Greater Element](../problems/07-monotonic-stack/002-next-greater-element/brute-force/README.md) — Forward scan
13. [Linked List Cycle](../problems/08-linked-list/001-linked-list-cycle/brute-force/README.md) — Visited-node set
14. [Reverse Linked List](../problems/08-linked-list/002-reverse-linked-list/brute-force/README.md) — Auxiliary collection
15. [Binary Tree Level Order Traversal](../problems/09-trees/001-binary-tree-level-order-traversal/brute-force/README.md) — Repeated depth traversal
16. [Maximum Depth of Binary Tree](../problems/09-trees/002-maximum-depth-of-binary-tree/brute-force/README.md) — Recursive height
17. [Number of Islands](../problems/10-graphs/001-number-of-islands/brute-force/README.md) — Grid scan + flood fill
18. [Number of Provinces](../problems/10-graphs/002-number-of-provinces/brute-force/README.md) — DFS on adjacency matrix
19. [Kth Largest Element in an Array](../problems/11-heap/001-kth-largest-element/brute-force/README.md) — Full sorting
20. [Top K Frequent Elements](../problems/11-heaps/002-top-k-frequent-elements/brute-force/README.md) — Frequency map + full sort
21. [Jump Game](../problems/12-greedy/001-jump-game/brute-force/README.md) — Exhaustive recursive search
22. [Assign Cookies](../problems/12-greedy/002-assign-cookies/brute-force/README.md) — Backtracking over assignments
23. [Subsets](../problems/13-backtracking/001-subsets/brute-force/README.md) — Bitmask enumeration
24. [Permutations](../problems/13-backtracking/002-permutations/brute-force/README.md) — Enumerate all permutations
25. [House Robber](../problems/14-dynamic-programming/001-house-robber/brute-force/README.md) — Recursive choose/skip
26. [Coin Change](../problems/14-dynamic-programming/002-coin-change/brute-force/README.md) — Recursive coin choices
27. [Implement Trie](../problems/15-trie/001-implement-trie/brute-force/README.md) — List of inserted words
28. [Word Search II / Trie + DFS](../problems/15-trie/002-word-search-trie/brute-force/README.md) — Search each word independently
29. [Single Number](../problems/16-bit-manipulation/001-single-number/brute-force/README.md) — Count every candidate
30. [Counting Bits](../problems/16-bit-manipulation/002-counting-bits/brute-force/README.md) — Count bits independently
31. [Merge Intervals](../problems/17-intervals/001-merge-intervals/brute-force/README.md) — Repeated pairwise merging
32. [Number of Connected Components](../problems/18-union-find/001-number-of-connected-components/brute-force/README.md) — DFS/BFS traversal
33. [Course Schedule](../problems/19-topological-sort/001-course-schedule/brute-force/README.md) — Enumerate possible course orders
34. [Rotting Oranges](../problems/20-multi-source-bfs/001-rotting-oranges/brute-force/README.md) — Minute-by-minute full-grid simulation
35. [Network Delay Time](../problems/21-shortest-path/001-network-delay-time/brute-force/README.md) — Repeated edge relaxation
36. [Longest Increasing Subsequence](../problems/22-subsequence-dp/001-longest-increasing-subsequence/brute-force/README.md) — Enumerate subsequences
37. [Unique Paths](../problems/23-grid-dp/001-unique-paths/brute-force/README.md) — Recursive path enumeration
38. [Partition Equal Subset Sum](../problems/24-knapsack-dp/001-partition-equal-subset-sum/brute-force/README.md) — Enumerate subsets
39. [Min Cost to Connect Points](../problems/25-mst/001-min-cost-connect-points/brute-force/README.md) — Simple O(n²) Prim baseline
40. [Range Sum Query - Mutable](../problems/27-segment-tree/001-range-sum-query-mutable/brute-force/README.md) — Array update + scan query
41. [Lazy Segment Tree — Range Add + Range Sum](../problems/27-segment-tree/002-lazy-propagation-range-sum/brute-force/README.md) — Update every array element
42. [Segment Tree — Range Min/Max](../problems/27-segment-tree/003-range-min-max-query/brute-force/README.md) — Scan each requested range
43. [Fenwick Tree — Range Sum](../problems/28-fenwick-tree/001-range-sum-query-fenwick/brute-force/README.md) — Scan range directly
44. [Inversion Count + Coordinate Compression](../problems/28-fenwick-tree/002-inversion-count-coordinate-compression/brute-force/README.md) — Compare all index pairs
45. [Two-Dimensional Fenwick Tree](../problems/28-fenwick-tree/003-2d-fenwick/brute-force/README.md) — Scan every cell in query rectangle
46. [Design Add and Search Words](../problems/29-advanced-trie/001-design-add-search-words/brute-force/README.md) — List scan with wildcard matcher
47. [Maximum XOR Pair](../problems/29-advanced-trie/002-maximum-xor-pair/brute-force/README.md) — Check all pairs
48. [Trie Prefix Frequency + Deletion](../problems/29-advanced-trie/003-prefix-frequency-deletion/brute-force/README.md) — Dictionary/list scan
49. [Floyd-Warshall — All-Pairs Shortest Path](../problems/30-floyd-warshall/001-all-pairs-shortest-path/brute-force/README.md) — Run Bellman-Ford from every source
50. [Floyd-Warshall Path Reconstruction + Negative Cycles](../problems/30-floyd-warshall/002-path-reconstruction-negative-cycles/brute-force/README.md) — Repeated single-source relaxation
51. [Cheapest Flights Within K Stops](../problems/31-bellman-ford/001-cheapest-flights-k-stops/brute-force/README.md) — Enumerate every path with a stop limit
52. [Bellman-Ford Negative Cycle Variants](../problems/31-bellman-ford/002-negative-cycle-variants/brute-force/README.md) — Enumerate simple cycles
53. [Merge K Sorted Lists](../problems/32-k-way-merge/001-merge-k-sorted-lists/brute-force/README.md) — Concatenate and sort
54. [Smallest Range Covering K Lists](../problems/32-k-way-merge/002-smallest-range-k-lists/brute-force/README.md) — Enumerate one element from each list
55. [Quickselect — Kth Largest](../problems/33-quickselect/001-kth-largest-element/brute-force/README.md) — Full sort
56. [Three-Way Quickselect](../problems/33-quickselect/003-three-way-partition/brute-force/README.md) — Full sort
57. [Non-overlapping Intervals](../problems/34-interval-scheduling/001-non-overlapping-intervals/brute-force/README.md) — Enumerate all subsets
58. [Weighted Interval Scheduling](../problems/34-interval-scheduling/002-weighted-interval-scheduling/brute-force/README.md) — Enumerate all subsets
59. [Meeting Rooms II](../problems/34-interval-scheduling/003-meeting-rooms-ii/brute-force/README.md) — Count overlaps at candidate start times
60. [Edit Distance](../problems/35-string-dp/001-edit-distance/brute-force/README.md) — Recursive operation branching
61. [Longest Common Subsequence](../problems/35-string-dp/002-longest-common-subsequence/brute-force/README.md) — Recursive include/skip
62. [Longest Palindromic Subsequence](../problems/35-string-dp/003-longest-palindromic-subsequence/brute-force/README.md) — Recursive endpoint choices
63. [Distinct Subsequences](../problems/35-string-dp/004-distinct-subsequences/brute-force/README.md) — Recursive take/skip
64. [Interleaving String](../problems/35-string-dp/005-interleaving-string/brute-force/README.md) — Recursive branch exploration
65. [Numbers With Repeated Digits](../problems/36-digit-dp/001-numbers-with-repeated-digits/brute-force/README.md) — Enumerate integers
66. [Digit Restrictions + Modulo DP](../problems/36-digit-dp/003-digit-restrictions-and-modulo/brute-force/README.md) — Enumerate all candidates
67. [Partition to K Equal Sum Subsets](../problems/37-bitmask-dp/001-partition-to-k-equal-sum-subsets/brute-force/README.md) — Backtracking assignment
68. [Traveling Salesperson Problem](../problems/37-bitmask-dp/002-traveling-salesperson/brute-force/README.md) — Enumerate city permutations
69. [Assignment Problem](../problems/37-bitmask-dp/003-assignment-problem/brute-force/README.md) — Enumerate worker/job permutations
70. [Critical Connections / Bridges](../problems/38-advanced-graph-combinations/001-critical-connections/brute-force/README.md) — Remove one edge at a time
71. [Strongly Connected Components](../problems/38-advanced-graph-combinations/002-strongly-connected-components/brute-force/README.md) — Reachability from every vertex
72. [0-1 BFS](../problems/38-advanced-graph-combinations/003-zero-one-bfs/brute-force/README.md) — Dijkstra with a priority queue
73. [Articulation Points](../problems/38-advanced-graph-combinations/004-articulation-points/brute-force/README.md) — Remove one vertex at a time
74. [DAG Shortest / Longest Paths](../problems/38-advanced-graph-combinations/005-dag-shortest-longest-path/brute-force/README.md) — Repeated edge relaxation
75. [Dijkstra + State Expansion](../problems/38-advanced-graph-combinations/006-dijkstra-state-expansion/brute-force/README.md) — Search the expanded state graph without priority ordering

## Per-problem walkthrough standard

Each walkthrough contains:
- brute-force / direct baseline idea;
- a concrete input and a step-by-step dry run;
- language-neutral pseudocode;
- time and extra-space complexity;
- link to the optimized README and source.

For advanced general DSA modules, the input conventions differ between platforms. The walkthrough describes the algorithmic baseline rather than inventing a LeetCode function signature.

076. [Valid Anagram](../problems/01-hashing/002-valid-anagram/brute-force/README.md) — character sorting baseline
077. [Group Anagrams](../problems/01-hashing/003-group-anagrams/brute-force/README.md) — pairwise sorted-key comparison
078. [Longest Consecutive Sequence](../problems/01-hashing/004-longest-consecutive-sequence/brute-force/README.md) — repeated linear search
