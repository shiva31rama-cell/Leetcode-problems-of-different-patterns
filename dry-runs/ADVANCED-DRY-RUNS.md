# Advanced DSA Families — Dry Runs

Advanced problems are not all suited to one universal brute-force routine. For each item, the trace shows the baseline or core state that the optimized structure must preserve.

| # | Family / problem | Small example | State trace / expected result |
|---:|---|---|---|
| 40 | Segment Tree — Range Sum Query Mutable | nums=[1,3,5,7], sumRange(1,3) | Direct scan reads 3+5+7=15. After update(1,2), the array is [1,2,5,7] and the same scan returns 14. |
| 41 | Lazy Segment Tree — Range Add + Range Sum | [1,2,3,4], add 2 to [1,3] | Direct baseline updates indices 1,2,3 → [1,4,5,6]; range sum [1,3] = 15. Lazy propagation stores the pending update instead of touching every descendant immediately. |
| 42 | Segment Tree — Range Min/Max | [4,1,7,3], query [1,3] | Scan values 1,7,3 → minimum=1, maximum=7. |
| 43 | Fenwick Tree — Range Sum | [2,4,1,7], prefixSum(2) | Direct scan 2+4+1=7. A Fenwick tree reuses partial prefix totals. |
| 44 | Inversion Count | [5,2,6,1] | Compare pairs i<j: (5,2),(5,1),(2,1),(6,1) are inversions; total=4. |
| 45 | 2D Fenwick Tree | matrix=[[1,2],[3,4]], sumRegion(0,0,1,1) | Direct scan all four cells: 1+2+3+4=10. |
| 46 | Design Add and Search Words | insert("bad"), insert("dad"), search(".ad") | Wildcard at position 0 tries b and d; both complete paths match, so true. |
| 47 | Maximum XOR Pair | nums=[3,10,5,25,2,8] | Pair scan finds 5 XOR 25 = 28, the maximum pair XOR. |
| 48 | Trie Prefix Frequency + Deletion | insert("apple") twice; countPrefix("app"); erase("apple") | Prefix "app" initially occurs twice; after erasing one word, count is one. |
| 49 | Floyd-Warshall — All Pairs Shortest Path | edges 0→1=4, 1→2=3, 0→2=10 | Initially d[0][2]=10; via k=1, d[0][1]+d[1][2]=7, so update d[0][2]=7. |
| 50 | Floyd-Warshall — Path Reconstruction / Negative Cycles | 0→1=2, 1→2=3 | Distance 0→2 becomes 5 and next[0][2] records the first hop 1. A negative diagonal after closure signals a negative cycle. |
| 51 | Cheapest Flights Within K Stops | 0→1=100, 1→2=100, 0→2=500; K=1 | Allowed paths use at most 2 edges. Cheapest path is 0→1→2 with total 200, not direct 500. |
| 52 | Bellman-Ford Negative Cycle | 0→1=1, 1→2=-2, 2→0=-2 | After V-1 relaxation passes, another pass can still improve a distance; that proves a reachable negative cycle. |
| 53 | Merge K Sorted Lists | [1,4,7], [2,5], [3,6] | Repeated scan of list heads selects 1,2,3,4,5,6,7. Merged list is 1→2→3→4→5→6→7. |
| 54 | Smallest Range Covering K Lists | [4,10,15,24,26], [0,9,12,20], [5,18,22,30] | One best covering range is [20,24]: it contains 24 from list 1, 20 from list 2, and 22 from list 3. |
| 55 | Quickselect — Kth Largest | [3,2,1,5,6,4], k=2 | Full-sort baseline gives [1,2,3,4,5,6]; second largest=5. Quickselect partitions only until the target rank is isolated. |
| 56 | Three-Way Partition | [2,0,2,1,1,0] | Fully sorted baseline → [0,0,1,1,2,2]. Three-way partition groups values less than, equal to, and greater than the pivot. |
| 57 | Non-overlapping Intervals | [1,2], [2,3], [3,4], [1,3] | Maximum compatible set is [1,2],[2,3],[3,4]; remove [1,3], so removals=1. |
| 58 | Weighted Interval Scheduling | A=(1,3,5), B=(2,5,6), C=(4,6,5) | A and C do not overlap; total weight 10. B alone has weight 6. Best compatible weight=10. |
| 59 | Meeting Rooms II | [0,30], [5,10], [15,20] | At time 5 two meetings overlap; at time 15 the second ends and the third begins. Maximum simultaneous rooms=2. |
| 60 | Edit Distance | "horse" → "ros" | One optimal sequence: horse→rorse (replace h→r) → rose (delete h? trace via DP) → ros; the minimum edit distance is 3. |
| 61 | Longest Common Subsequence | "abcde", "ace" | Matching characters a, c, e appear in order in both strings; LCS length=3. |
| 62 | Longest Palindromic Subsequence | "bbbab" | One longest palindromic subsequence is "bbbb"; length=4. |
| 63 | Distinct Subsequences | source="rabbbit", target="rabbit" | Three different choices of which 'b' characters to keep produce "rabbit"; answer=3. |
| 64 | Interleaving String | s1="aabcc", s2="dbbca", s3="aadbbcbcac" | Choose characters from s1/s2 in order to form s3; DP finds a valid path, so true. |
| 65 | Numbers With Repeated Digits | N=20 | Integers 1..20 with a repeated digit: 11 only; count=1. |
| 66 | Digit Restrictions + Modulo State | Count numbers 0..25 whose digit sum is divisible by 3 | Enumerate as a baseline: valid values include 0,3,6,9,12,15,18,21,24; count=9 (including 0). |
| 67 | Partition to K Equal Sum Subsets | [4,3,2,3,5,2,1], k=4 | Total=20, target bucket sum=5. One partition: [5], [1,4], [2,3], [2,3]; true. |
| 68 | Traveling Salesperson | 4-city symmetric matrix with edge costs 10,15,20 / 35,25 / 30 | Try tours; 0→1→3→2→0 costs 10+25+30+15=80, the minimum. |
| 69 | Assignment Problem | [[9,2,7],[6,4,3],[5,8,1]] | Assign row 0→col1 (2), row 1→col0 (6), row 2→col2 (1); total=9. |
| 70 | Critical Connections | triangle 0-1-2-0 plus edge 1-3 | Remove edge 1-3 and node 3 disconnects; remove any triangle edge and its endpoints remain connected by the other two edges. Bridge=[1,3]. |
| 71 | Strongly Connected Components | 0→1→2→0 and 2→3→4→3 | Mutual reachability gives SCCs {0,1,2} and {3,4}. |
| 72 | 0-1 BFS | 0→1 weight0, 0→2 weight1, 1→2 weight0, 2→3 weight1 | Shortest distances from 0: d(0)=0,d(1)=0,d(2)=0,d(3)=1. A deque pushes zero-weight relaxations to the front and one-weight relaxations to the back. |
| 73 | Articulation Points | 0-1-2 and 1-3 | Removing vertex 1 creates components {0}, {2}, {3}; vertex 1 is an articulation point. |
| 74 | DAG Shortest / Longest Paths | 0→1=2, 0→2=3, 1→3=4, 2→3=1 | Shortest 0→3 is min(2+4,3+1)=4; longest is 6. Topological order processes each edge once. |
| 75 | Dijkstra + State Expansion | States are (node, couponUsed); moving may consume a coupon for a free edge | Treat each pair as a distinct state. Reaching node 2 with coupon unused is not the same state as reaching node 2 after using it; distances must be tracked separately. |

## Note about the Edit Distance row

For `horse → ros`, the minimum distance is 3. One valid sequence is:
1. horse → rorse (replace h with r)
2. rorse → rose (delete r at the third position)
3. rose → ros (delete e)

The exact operation sequence can differ; the minimum count remains 3.

## Your own dry-run template

| Step | State before | Chosen action | State after | Reason |
|---:|---|---|---|---|
| 1 | | | | |
| 2 | | | | |
| 3 | | | | |

Add a trace to this file when you solve a new variation. Keep the example small enough to inspect by hand.
