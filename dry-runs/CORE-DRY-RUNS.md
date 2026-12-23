# Core Problems — Dry Runs

These are short traces for the baseline implementations in this branch. Recreate the trace yourself before looking at the source code.

| # | Problem | Sample input | Trace / decision points | Expected output |
|---:|---|---|---|---|
| 1 | Two Sum | nums=[2,7,11,15], target=9 | Pair (2,7) → 2+7=9; stop at the first matching pair | [0,1] |
| 2 | Two Sum II | numbers=[2,7,11,15], target=9 | i=0,j=1 → 2+7=9; return one-based positions | [1,2] |
| 3 | 3Sum | nums=[-1,0,1,2,-1,-4] | Enumerate triplets; matching normalized triplets are (-1,-1,2) and (-1,0,1); set removes duplicate generation | [[-1,-1,2],[-1,0,1]] |
| 4 | Longest Substring Without Repeating Characters | s="pwwkew" | start 0: "pw" then repeated w; start 2: "wke" then repeated w; longest length is 3 | 3 |
| 5 | Minimum Size Subarray Sum | target=7, nums=[2,3,1,2,4,3] | Best ranges found by each start include [1,2,4] length 3 and [4,3] length 2 | 2 |
| 6 | Subarray Sum Equals K | nums=[1,1,1], k=2 | Valid ranges: indices 0..1 and 1..2; count both | 2 |
| 7 | Binary Search | nums=[1,3,5,7], target=5 | Linear baseline checks 1, then 3, then 5 at index 2 | 2 |
| 8 | Search in Rotated Sorted Array | nums=[4,5,6,7,0,1,2], target=0 | Linear scan reaches 0 at index 4 | 4 |
| 9 | Valid Parentheses | s="([])" | Cancel inner [] → "()"; cancel () → empty string | true |
| 10 | Min Stack | push(-2), push(0), push(-3), getMin(), pop(), top(), getMin() | Stack [-2,0,-3] min=-3; pop -3; remaining top=0 and min=-2 | -3, 0, -2 |
| 11 | Daily Temperatures | [73,74,75,71,69,72,76,73] | For each day, scan right until a warmer value; first answer 1, third answer 4, last two answers 0 | [1,1,4,2,1,1,0,0] |
| 12 | Next Greater Element I | nums1=[4,1,2], nums2=[1,3,4,2] | 4 has no greater value to its right; 1→3; 2 has none | [-1,3,-1] |
| 13 | Linked List Cycle | 3→2→0→-4→(back to node 2) | Visited nodes are remembered; reaching node 2 a second time proves a cycle | true |
| 14 | Reverse Linked List | 1→2→3 | Save node references; swap endpoint values: [1,2,3] → [3,2,1] | 3→2→1 |
| 15 | Binary Tree Level Order Traversal | root=[3,9,20,null,null,15,7] | Depth 0: [3]; depth 1: [9,20]; depth 2: [15,7] | [[3],[9,20],[15,7]] |
| 16 | Maximum Depth of Binary Tree | Same tree as #15 | Height(root)=1+max(height(left)=1,height(right)=2)=3 | 3 |
| 17 | Number of Islands | grid=["11110","11010","11000","00000"] | First land cell flood-fills all connected 1-cells; no unseen land component remains | 1 |
| 18 | Number of Provinces | [[1,1,0],[1,1,0],[0,0,1]] | DFS from city 0 visits 0 and 1; city 2 is a second component | 2 |
| 19 | Kth Largest Element | nums=[3,2,1,5,6,4], k=2 | Sort ascending → [1,2,3,4,5,6]; second from end is 5 | 5 |
| 20 | Top K Frequent Elements | nums=[1,1,1,2,2,3], k=2 | Frequencies: 1→3, 2→2, 3→1; choose two highest counts | [1,2] |
| 21 | Jump Game | nums=[2,3,1,1,4] | From index 0 try index 1; from index 1 try index 4; end is reachable | true |
| 22 | Assign Cookies | greed=[1,2,3], cookies=[1,1] | Try all assignments; only two cookies exist and each can satisfy at most one child; maximum satisfied count is 1 | 1 |
| 23 | Subsets | nums=[1,2] | Masks 00,01,10,11 select [],[1],[2],[1,2] | [[],[1],[2],[1,2]] |
| 24 | Permutations | nums=[1,2,3] | Branch over each unused value; total complete paths = 3×2×1 | 6 permutations |
| 25 | House Robber | nums=[2,7,9,3,1] | Recursion compares take/skip choices; best is 2+9+1 | 12 |
| 26 | Coin Change | coins=[1,2,5], amount=11 | Recursive options include 5+5+1; no solution uses fewer than 3 coins | 3 |
| 27 | Implement Trie | insert("apple"); search("apple"); search("app"); startsWith("app") | Word-list baseline stores "apple"; exact match true, exact "app" false, prefix "app" true | true, false, true |
| 28 | Word Search II | board rows=["oaan","etae","ihkr","iflv"], words=["oath","pea","eat","rain"] | Independently DFS each word; paths exist for "oath" and "eat" | ["oath","eat"] |
| 29 | Single Number | nums=[4,1,2,1,2] | Counts by full rescans: 4→1, 1→2, 2→2 | 4 |
| 30 | Counting Bits | n=5 | Count set bits for 0,1,2,3,4,5 → 0,1,1,2,1,2 | [0,1,1,2,1,2] |
| 31 | Merge Intervals | [[1,3],[2,6],[8,10],[15,18]] | [1,3] overlaps [2,6] → [1,6]; remaining intervals do not overlap | [[1,6],[8,10],[15,18]] |
| 32 | Number of Connected Components | n=5, edges=[[0,1],[1,2],[3,4]] | DFS from 0 visits {0,1,2}; DFS from 3 visits {3,4} | 2 |
| 33 | Course Schedule | numCourses=2, prereq=[[1,0]] | Edge 0→1; DFS visits 0 then 1 with no back-edge to an active node | true |
| 34 | Rotting Oranges | [[2,1,1],[1,1,0],[0,1,1]] | Minute-by-minute frontier spreads through fresh oranges; the last reachable orange changes after minute 4 | 4 |
| 35 | Network Delay Time | times=[[2,1,1],[2,3,1],[3,4,1]], n=4, source=2 | Bellman-Ford distances: d(2)=0,d(1)=1,d(3)=1,d(4)=2; maximum is 2 | 2 |
| 36 | Longest Increasing Subsequence | [10,9,2,5,3,7,101,18] | Enumerate subsequences; one longest valid sequence is [2,3,7,101] | 4 |
| 37 | Unique Paths | m=3,n=7 | Recursive branches count all down/right paths to the bottom-right cell | 28 |
| 38 | Partition Equal Subset Sum | [1,5,11,5] | Total=22, target=11; subset [11] reaches target; remaining [1,5,5] also totals 11 | true |
| 39 | Min Cost to Connect All Points | [[0,0],[2,2],[3,10],[5,2],[7,0]] | Prim's selected edge weights can be 4, 3, 4 and 9; total cost is 20 | 20 |

## How to extend a dry run

For each problem, add a second trace where the direct approach fails or reaches a boundary:
- no answer;
- empty or smallest input;
- duplicate values;
- negative values;
- all values equal;
- disconnected graph;
- cycle present;
- impossible target.

Write down exactly where the current state changes. That is the part you need to understand to implement without looking.
