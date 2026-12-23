import java.util.*;

/**
 * Deliberately straightforward baseline implementations for the 39 core
 * repository problems. These methods are for learning and comparison, not
 * for performance. Most are slower than the optimal solutions.
 *
 * Compile: javac brute-force/java/BruteForceCore.java
 *
 * Linked-list and tree nodes are nested here so the file can compile alone.
 * When submitting to LeetCode, replace these node types with the judge's types.
 */
public class BruteForceCore {
    // 01. Two Sum — inspect every pair: O(n^2).
    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) return new int[]{i, j};
            }
        }
        return new int[0];
    }

    // 02. Two Sum II — brute-force pair scan; output is one-based.
    public static int[] twoSumSorted(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) return new int[]{i + 1, j + 1};
            }
        }
        return new int[0];
    }

    // 03. 3Sum — enumerate all triplets; normalize each result to avoid duplicates.
    public static List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> unique = new LinkedHashSet<>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> triplet = new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k]));
                        Collections.sort(triplet);
                        unique.add(triplet);
                    }
                }
            }
        }
        return new ArrayList<>(unique);
    }

    // 04. Longest Substring Without Repeating Characters — start a fresh set at each index.
    public static int lengthOfLongestSubstring(String text) {
        int best = 0;
        for (int start = 0; start < text.length(); start++) {
            Set<Character> seen = new HashSet<>();
            for (int end = start; end < text.length(); end++) {
                char current = text.charAt(end);
                if (!seen.add(current)) break;
                best = Math.max(best, end - start + 1);
            }
        }
        return best;
    }

    // 05. Minimum Size Subarray Sum — O(n^2), assumes positive array values as the standard problem does.
    public static int minSubArrayLen(int target, int[] nums) {
        int answer = Integer.MAX_VALUE;
        for (int start = 0; start < nums.length; start++) {
            int sum = 0;
            for (int end = start; end < nums.length; end++) {
                sum += nums[end];
                if (sum >= target) {
                    answer = Math.min(answer, end - start + 1);
                    break;
                }
            }
        }
        return answer == Integer.MAX_VALUE ? 0 : answer;
    }

    // 06. Subarray Sum Equals K — recompute each subarray sum.
    public static int subarraySum(int[] nums, int k) {
        int count = 0;
        for (int start = 0; start < nums.length; start++) {
            int sum = 0;
            for (int end = start; end < nums.length; end++) {
                sum += nums[end];
                if (sum == k) count++;
            }
        }
        return count;
    }

    // 07. Binary Search — linear scan baseline: O(n).
    public static int binarySearchLinear(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) if (nums[i] == target) return i;
        return -1;
    }

    // 08. Search in Rotated Sorted Array — linear scan baseline.
    public static int searchRotatedLinear(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) if (nums[i] == target) return i;
        return -1;
    }

    // 09. Valid Parentheses — repeatedly cancel adjacent matching pairs: O(n^2) worst case.
    public static boolean isValidByCancellation(String s) {
        String current = s;
        while (true) {
            String next = current.replace("()", "").replace("[]", "").replace("{}", "");
            if (next.equals(current)) return next.isEmpty();
            current = next;
        }
    }

    // 10. Min Stack — deliberately scan for the minimum: getMin is O(n).
    public static class MinStackNaive {
        private final List<Integer> values = new ArrayList<>();
        public void push(int value) { values.add(value); }
        public void pop() {
            if (values.isEmpty()) throw new NoSuchElementException("empty stack");
            values.remove(values.size() - 1);
        }
        public int top() {
            if (values.isEmpty()) throw new NoSuchElementException("empty stack");
            return values.get(values.size() - 1);
        }
        public int getMin() {
            if (values.isEmpty()) throw new NoSuchElementException("empty stack");
            int minimum = values.get(0);
            for (int value : values) minimum = Math.min(minimum, value);
            return minimum;
        }
    }

    // 11. Daily Temperatures — inspect every later day.
    public static int[] dailyTemperatures(int[] temperatures) {
        int[] answer = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            for (int j = i + 1; j < temperatures.length; j++) {
                if (temperatures[j] > temperatures[i]) {
                    answer[i] = j - i;
                    break;
                }
            }
        }
        return answer;
    }

    // 12. Next Greater Element I — scan to the right from each queried value.
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] answer = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            int position = -1;
            for (int j = 0; j < nums2.length; j++) {
                if (nums2[j] == nums1[i]) { position = j; break; }
            }
            answer[i] = -1;
            for (int j = position + 1; j < nums2.length; j++) {
                if (nums2[j] > nums1[i]) { answer[i] = nums2[j]; break; }
            }
        }
        return answer;
    }

    public static class ListNode {
        public int val;
        public ListNode next;
        public ListNode(int val) { this.val = val; }
        public ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // 13. Linked List Cycle — remember visited node references: O(n) extra space.
    public static boolean hasCycle(ListNode head) {
        Set<ListNode> seen = new HashSet<>();
        ListNode current = head;
        while (current != null) {
            if (!seen.add(current)) return true;
            current = current.next;
        }
        return false;
    }

    // 14. Reverse Linked List — store node references, then rewrite their values.
    // This is a learning baseline; the optimal interview answer rewires next pointers.
    public static ListNode reverseListByValues(ListNode head) {
        List<ListNode> nodes = new ArrayList<>();
        for (ListNode current = head; current != null; current = current.next) nodes.add(current);
        int left = 0, right = nodes.size() - 1;
        while (left < right) {
            int temp = nodes.get(left).val;
            nodes.get(left).val = nodes.get(right).val;
            nodes.get(right).val = temp;
            left++;
            right--;
        }
        return head;
    }

    public static class TreeNode {
        public int val;
        public TreeNode left, right;
        public TreeNode(int val) { this.val = val; }
        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    // 15. Level Order Traversal — revisit the tree once for each depth: O(n*h).
    public static List<List<Integer>> levelOrderByDepth(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        int height = treeHeight(root);
        for (int depth = 0; depth < height; depth++) {
            List<Integer> level = new ArrayList<>();
            collectAtDepth(root, depth, level);
            result.add(level);
        }
        return result;
    }
    private static int treeHeight(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(treeHeight(node.left), treeHeight(node.right));
    }
    private static void collectAtDepth(TreeNode node, int depth, List<Integer> level) {
        if (node == null) return;
        if (depth == 0) { level.add(node.val); return; }
        collectAtDepth(node.left, depth - 1, level);
        collectAtDepth(node.right, depth - 1, level);
    }

    // 16. Maximum Depth — straightforward recursive baseline; already O(n).
    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    // 17. Number of Islands — flood-fill each unseen land cell; O(rows*cols).
    public static int numIslands(char[][] grid) {
        if (grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length, islands = 0;
        boolean[][] visited = new boolean[rows][cols];
        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visited[r][c]) {
                    islands++;
                    Deque<int[]> stack = new ArrayDeque<>();
                    stack.push(new int[]{r,c});
                    visited[r][c] = true;
                    while (!stack.isEmpty()) {
                        int[] cell = stack.pop();
                        for (int[] d : directions) {
                            int nr = cell[0] + d[0], nc = cell[1] + d[1];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols &&
                                grid[nr][nc] == '1' && !visited[nr][nc]) {
                                visited[nr][nc] = true;
                                stack.push(new int[]{nr,nc});
                            }
                        }
                    }
                }
            }
        }
        return islands;
    }

    // 18. Number of Provinces — DFS each component in the adjacency matrix.
    public static int findCircleNum(int[][] isConnected) {
        int n = isConnected.length, components = 0;
        boolean[] visited = new boolean[n];
        for (int start = 0; start < n; start++) {
            if (visited[start]) continue;
            components++;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(start);
            visited[start] = true;
            while (!stack.isEmpty()) {
                int node = stack.pop();
                for (int next = 0; next < n; next++) {
                    if (isConnected[node][next] == 1 && !visited[next]) {
                        visited[next] = true;
                        stack.push(next);
                    }
                }
            }
        }
        return components;
    }

    // 19. Kth Largest — sort all values and index the result.
    public static int findKthLargest(int[] nums, int k) {
        int[] copy = nums.clone();
        Arrays.sort(copy);
        return copy[copy.length - k];
    }

    // 20. Top K Frequent — count, then sort every distinct value by frequency.
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int value : nums) frequency.put(value, frequency.getOrDefault(value, 0) + 1);
        List<Integer> values = new ArrayList<>(frequency.keySet());
        values.sort((a, b) -> Integer.compare(frequency.get(b), frequency.get(a)));
        int[] answer = new int[k];
        for (int i = 0; i < k; i++) answer[i] = values.get(i);
        return answer;
    }

    // 21. Jump Game — try every possible next jump recursively: exponential baseline.
    public static boolean canJump(int[] nums) { return canReach(nums, 0); }
    private static boolean canReach(int[] nums, int index) {
        if (index >= nums.length - 1) return true;
        int last = Math.min(nums.length - 1, index + nums[index]);
        for (int next = index + 1; next <= last; next++) if (canReach(nums, next)) return true;
        return false;
    }

    // 22. Assign Cookies — backtrack over child/cookie assignments to maximize satisfied children.
    public static int findContentChildren(int[] greed, int[] cookies) {
        return assignChildren(greed, cookies, 0, new boolean[cookies.length]);
    }
    private static int assignChildren(int[] greed, int[] cookies, int child, boolean[] used) {
        if (child == greed.length) return 0;
        int best = assignChildren(greed, cookies, child + 1, used); // leave this child unsatisfied
        for (int i = 0; i < cookies.length; i++) {
            if (!used[i] && cookies[i] >= greed[child]) {
                used[i] = true;
                best = Math.max(best, 1 + assignChildren(greed, cookies, child + 1, used));
                used[i] = false;
            }
        }
        return best;
    }

    // 23. Subsets — enumerate all bit masks: O(n*2^n).
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int total = 1 << nums.length;
        for (int mask = 0; mask < total; mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int bit = 0; bit < nums.length; bit++) {
                if ((mask & (1 << bit)) != 0) subset.add(nums[bit]);
            }
            result.add(subset);
        }
        return result;
    }

    // 24. Permutations — enumerate choices; output itself has n! entries.
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        permuteHelper(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }
    private static void permuteHelper(int[] nums, boolean[] used, List<Integer> path,
                                      List<List<Integer>> result) {
        if (path.size() == nums.length) { result.add(new ArrayList<>(path)); return; }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true; path.add(nums[i]);
            permuteHelper(nums, used, path, result);
            path.remove(path.size() - 1); used[i] = false;
        }
    }

    // 25. House Robber — compare robbing/skipping each house recursively.
    public static int rob(int[] nums) { return robFrom(nums, 0); }
    private static int robFrom(int[] nums, int index) {
        if (index >= nums.length) return 0;
        return Math.max(nums[index] + robFrom(nums, index + 2), robFrom(nums, index + 1));
    }

    // 26. Coin Change — try every coin recursively; exponential without memoization.
    public static int coinChange(int[] coins, int amount) {
        int answer = coinChangeFrom(coins, amount);
        return answer >= 1_000_000 ? -1 : answer;
    }
    private static int coinChangeFrom(int[] coins, int remaining) {
        if (remaining == 0) return 0;
        if (remaining < 0) return 1_000_000;
        int best = 1_000_000;
        for (int coin : coins) best = Math.min(best, 1 + coinChangeFrom(coins, remaining - coin));
        return best;
    }

    // 27. Trie — naive list of words; search/prefix checks scan stored strings.
    public static class TrieNaive {
        private final List<String> words = new ArrayList<>();
        public void insert(String word) { words.add(word); }
        public boolean search(String word) { return words.contains(word); }
        public boolean startsWith(String prefix) {
            for (String word : words) if (word.startsWith(prefix)) return true;
            return false;
        }
    }

    // 28. Word Search II — search the board independently for each word (no Trie sharing).
    public static List<String> findWords(char[][] board, String[] words) {
        List<String> found = new ArrayList<>();
        for (String word : words) if (existsOnBoard(board, word)) found.add(word);
        return found;
    }
    private static boolean existsOnBoard(char[][] board, String word) {
        if (word.isEmpty()) return true;
        boolean[][] used = new boolean[board.length][board[0].length];
        for (int r = 0; r < board.length; r++)
            for (int c = 0; c < board[0].length; c++)
                if (searchWord(board, word, 0, r, c, used)) return true;
        return false;
    }
    private static boolean searchWord(char[][] board, String word, int index, int r, int c,
                                       boolean[][] used) {
        if (index == word.length()) return true;
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length ||
            used[r][c] || board[r][c] != word.charAt(index)) return false;
        used[r][c] = true;
        boolean found = searchWord(board, word, index + 1, r + 1, c, used) ||
                        searchWord(board, word, index + 1, r - 1, c, used) ||
                        searchWord(board, word, index + 1, r, c + 1, used) ||
                        searchWord(board, word, index + 1, r, c - 1, used);
        used[r][c] = false;
        return found;
    }

    // 29. Single Number — count occurrences by scanning the complete array for every value.
    public static int singleNumber(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int value : nums) if (value == nums[i]) count++;
            if (count == 1) return nums[i];
        }
        return 0;
    }

    // 30. Counting Bits — calculate each number's bit count independently.
    public static int[] countBits(int n) {
        int[] result = new int[n + 1];
        for (int value = 0; value <= n; value++) result[value] = Integer.bitCount(value);
        return result;
    }

    // 31. Merge Intervals — repeatedly compare pairs and merge overlaps; O(n^2) baseline.
    public static int[][] mergeIntervals(int[][] intervals) {
        List<int[]> current = new ArrayList<>();
        for (int[] interval : intervals) current.add(interval.clone());
        boolean merged = true;
        while (merged) {
            merged = false;
            outer:
            for (int i = 0; i < current.size(); i++) {
                for (int j = i + 1; j < current.size(); j++) {
                    int[] a = current.get(i), b = current.get(j);
                    if (a[0] <= b[1] && b[0] <= a[1]) {
                        a[0] = Math.min(a[0], b[0]);
                        a[1] = Math.max(a[1], b[1]);
                        current.remove(j);
                        merged = true;
                        break outer;
                    }
                }
            }
        }
        current.sort(Comparator.comparingInt(a -> a[0]));
        return current.toArray(new int[0][]);
    }

    // 32. Number of Connected Components — DFS from each unvisited node.
    public static int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        boolean[] visited = new boolean[n];
        int components = 0;
        for (int start = 0; start < n; start++) {
            if (visited[start]) continue;
            components++;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(start); visited[start] = true;
            while (!stack.isEmpty()) {
                int node = stack.pop();
                for (int next : graph.get(node)) if (!visited[next]) {
                    visited[next] = true; stack.push(next);
                }
            }
        }
        return components;
    }

    // 33. Course Schedule — DFS cycle detection, a linear-time baseline for adjacency lists.
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] p : prerequisites) graph.get(p[1]).add(p[0]);
        int[] state = new int[numCourses]; // 0 unseen, 1 active, 2 complete
        for (int i = 0; i < numCourses; i++) if (hasCycle(i, graph, state)) return false;
        return true;
    }
    private static boolean hasCycle(int node, List<List<Integer>> graph, int[] state) {
        if (state[node] == 1) return true;
        if (state[node] == 2) return false;
        state[node] = 1;
        for (int next : graph.get(node)) if (hasCycle(next, graph, state)) return true;
        state[node] = 2;
        return false;
    }

    // 34. Rotting Oranges — simulate one minute at a time and rescan the grid.
    public static int orangesRotting(int[][] grid) {
        int rows = grid.length, cols = rows == 0 ? 0 : grid[0].length, minutes = 0;
        int fresh = 0;
        for (int[] row : grid) for (int cell : row) if (cell == 1) fresh++;
        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
        while (fresh > 0) {
            List<int[]> toRot = new ArrayList<>();
            for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) {
                if (grid[r][c] != 2) continue;
                for (int[] d : directions) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1)
                        toRot.add(new int[]{nr,nc});
                }
            }
            if (toRot.isEmpty()) return -1;
            for (int[] cell : toRot) if (grid[cell[0]][cell[1]] == 1) {
                grid[cell[0]][cell[1]] = 2; fresh--;
            }
            minutes++;
        }
        return minutes;
    }

    // 35. Network Delay Time — Bellman-Ford edge relaxation, O(V*E).
    public static int networkDelayTime(int[][] times, int n, int source) {
        int inf = 1_000_000_000;
        int[] distance = new int[n + 1];
        Arrays.fill(distance, inf);
        distance[source] = 0;
        for (int pass = 1; pass < n; pass++) {
            boolean changed = false;
            for (int[] edge : times) {
                int u = edge[0], v = edge[1], weight = edge[2];
                if (distance[u] != inf && distance[u] + weight < distance[v]) {
                    distance[v] = distance[u] + weight;
                    changed = true;
                }
            }
            if (!changed) break;
        }
        int answer = 0;
        for (int node = 1; node <= n; node++) {
            if (distance[node] == inf) return -1;
            answer = Math.max(answer, distance[node]);
        }
        return answer;
    }

    // 36. Longest Increasing Subsequence — enumerate all subsequences (small n only).
    public static int lengthOfLIS(int[] nums) {
        int best = 0;
        int total = 1 << nums.length;
        for (int mask = 0; mask < total; mask++) {
            int previous = Integer.MIN_VALUE, length = 0;
            boolean increasing = true;
            for (int i = 0; i < nums.length; i++) if ((mask & (1 << i)) != 0) {
                if (length > 0 && nums[i] <= previous) { increasing = false; break; }
                previous = nums[i]; length++;
            }
            if (increasing) best = Math.max(best, length);
        }
        return best;
    }

    // 37. Unique Paths — plain recursive branching; exponential baseline.
    public static int uniquePaths(int m, int n) {
        return pathsFrom(0, 0, m, n);
    }
    private static int pathsFrom(int row, int col, int m, int n) {
        if (row == m - 1 && col == n - 1) return 1;
        if (row >= m || col >= n) return 0;
        return pathsFrom(row + 1, col, m, n) + pathsFrom(row, col + 1, m, n);
    }

    // 38. Partition Equal Subset Sum — recursively choose or skip each item.
    public static boolean canPartition(int[] nums) {
        int sum = 0;
        for (int value : nums) sum += value;
        if (sum % 2 != 0) return false;
        return chooseSubset(nums, 0, sum / 2);
    }
    private static boolean chooseSubset(int[] nums, int index, int target) {
        if (target == 0) return true;
        if (index == nums.length || target < 0) return false;
        return chooseSubset(nums, index + 1, target - nums[index]) ||
               chooseSubset(nums, index + 1, target);
    }

    // 39. Min Cost to Connect Points — simple O(n^2) Prim baseline for a dense complete graph.
    // It is already asymptotically appropriate for this dense graph; do not invent a worse brute force.
    public static int minCostConnectPoints(int[][] points) {
        int n = points.length;
        if (n <= 1) return 0;
        boolean[] used = new boolean[n];
        int[] bestEdge = new int[n];
        Arrays.fill(bestEdge, Integer.MAX_VALUE);
        bestEdge[0] = 0;
        int totalCost = 0;
        for (int step = 0; step < n; step++) {
            int chosen = -1;
            for (int i = 0; i < n; i++)
                if (!used[i] && (chosen == -1 || bestEdge[i] < bestEdge[chosen])) chosen = i;
            used[chosen] = true;
            totalCost += bestEdge[chosen];
            for (int next = 0; next < n; next++) if (!used[next]) {
                int distance = Math.abs(points[chosen][0] - points[next][0]) +
                                Math.abs(points[chosen][1] - points[next][1]);
                bestEdge[next] = Math.min(bestEdge[next], distance);
            }
        }
        return totalCost;
    }
}
