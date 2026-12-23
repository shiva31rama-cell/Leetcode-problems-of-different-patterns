import java.util.Arrays;
import java.util.List;

public class BruteForceSmokeTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        check(Arrays.equals(BruteForceCore.twoSum(new int[]{2, 7, 11}, 9), new int[]{0, 1}), "twoSum");
        check(Arrays.equals(BruteForceCore.twoSumSorted(new int[]{2, 7, 11}, 9), new int[]{1, 2}), "twoSumSorted");
        check(BruteForceCore.threeSum(new int[]{-1, 0, 1, 2, -1, -4}).size() == 2, "threeSum");
        check(BruteForceCore.lengthOfLongestSubstring("pwwkew") == 3, "longestSubstring");
        check(BruteForceCore.minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3}) == 2, "minSubArrayLen");
        check(BruteForceCore.subarraySum(new int[]{1, 1, 1}, 2) == 2, "subarraySum");
        check(BruteForceCore.binarySearchLinear(new int[]{1, 3, 5}, 3) == 1, "binarySearchLinear");
        check(BruteForceCore.searchRotatedLinear(new int[]{4, 5, 6, 0, 1}, 0) == 3, "searchRotatedLinear");
        check(BruteForceCore.isValidByCancellation("([])"), "validParentheses");
        check(!BruteForceCore.isValidByCancellation("([)]"), "invalidParentheses");

        BruteForceCore.MinStackNaive stack = new BruteForceCore.MinStackNaive();
        stack.push(-2); stack.push(0); stack.push(-3);
        check(stack.getMin() == -3, "minStack initial minimum");
        stack.pop();
        check(stack.top() == 0 && stack.getMin() == -2, "minStack restored minimum");

        check(Arrays.equals(BruteForceCore.dailyTemperatures(
            new int[]{73, 74, 75, 71, 69, 72, 76, 73}),
            new int[]{1, 1, 4, 2, 1, 1, 0, 0}), "dailyTemperatures");
        check(Arrays.equals(BruteForceCore.nextGreaterElement(
            new int[]{4, 1, 2}, new int[]{1, 3, 4, 2}),
            new int[]{-1, 3, -1}), "nextGreaterElement");

        BruteForceCore.ListNode a = new BruteForceCore.ListNode(3);
        BruteForceCore.ListNode b = new BruteForceCore.ListNode(2);
        BruteForceCore.ListNode c = new BruteForceCore.ListNode(0);
        a.next = b; b.next = c; c.next = b;
        check(BruteForceCore.hasCycle(a), "hasCycle");

        BruteForceCore.ListNode list = new BruteForceCore.ListNode(1,
            new BruteForceCore.ListNode(2, new BruteForceCore.ListNode(3)));
        BruteForceCore.reverseListByValues(list);
        check(list.val == 3 && list.next.val == 2 && list.next.next.val == 1, "reverseListByValues");

        BruteForceCore.TreeNode root = new BruteForceCore.TreeNode(3,
            new BruteForceCore.TreeNode(9),
            new BruteForceCore.TreeNode(20, new BruteForceCore.TreeNode(15), new BruteForceCore.TreeNode(7)));
        check(BruteForceCore.levelOrderByDepth(root).equals(
            Arrays.asList(Arrays.asList(3), Arrays.asList(9, 20), Arrays.asList(15, 7))), "levelOrder");
        check(BruteForceCore.maxDepth(root) == 3, "maxDepth");
        check(BruteForceCore.numIslands(new char[][]{
            "11110".toCharArray(), "11010".toCharArray(), "11000".toCharArray(), "00000".toCharArray()
        }) == 1, "numIslands");
        check(BruteForceCore.findCircleNum(new int[][]{{1,1,0},{1,1,0},{0,0,1}}) == 2, "findCircleNum");
        check(BruteForceCore.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2) == 5, "findKthLargest");
        check(BruteForceCore.topKFrequent(new int[]{1,1,1,2,2,3}, 2).length == 2, "topKFrequent");
        check(BruteForceCore.canJump(new int[]{2, 3, 1, 1, 4}), "canJump");
        check(BruteForceCore.findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}) == 1, "assignCookies");
        check(BruteForceCore.subsets(new int[]{1, 2, 3}).size() == 8, "subsets");
        check(BruteForceCore.permute(new int[]{1, 2, 3}).size() == 6, "permutations");
        check(BruteForceCore.rob(new int[]{2, 7, 9, 3, 1}) == 12, "houseRobber");
        check(BruteForceCore.coinChange(new int[]{1, 2, 5}, 11) == 3, "coinChange");

        BruteForceCore.TrieNaive trie = new BruteForceCore.TrieNaive();
        trie.insert("apple");
        check(trie.search("apple") && !trie.search("app") && trie.startsWith("app"), "trie");
        char[][] board = {
            "oaan".toCharArray(), "etae".toCharArray(),
            "ihkr".toCharArray(), "iflv".toCharArray()
        };
        List<String> words = BruteForceCore.findWords(board, new String[]{"oath", "pea", "eat", "rain"});
        check(words.contains("oath") && words.contains("eat") && words.size() == 2, "wordSearchII");
        check(BruteForceCore.singleNumber(new int[]{4, 1, 2, 1, 2}) == 4, "singleNumber");
        check(Arrays.equals(BruteForceCore.countBits(5), new int[]{0, 1, 1, 2, 1, 2}), "countBits");
        check(BruteForceCore.mergeIntervals(new int[][]{{1,3},{2,6},{8,10},{15,18}}).length == 3, "mergeIntervals");
        check(BruteForceCore.countComponents(5, new int[][]{{0,1},{1,2},{3,4}}) == 2, "countComponents");
        check(BruteForceCore.canFinish(2, new int[][]{{1,0}}), "courseSchedule");
        check(!BruteForceCore.canFinish(2, new int[][]{{1,0},{0,1}}), "courseScheduleCycle");
        check(BruteForceCore.orangesRotting(new int[][]{{2,1,1},{1,1,0},{0,1,1}}) == 4, "orangesRotting");
        check(BruteForceCore.networkDelayTime(new int[][]{{2,1,1},{2,3,1},{3,4,1}}, 4, 2) == 2, "networkDelayTime");
        check(BruteForceCore.lengthOfLIS(new int[]{10,9,2,5,3,7,101,18}) == 4, "LIS");
        check(BruteForceCore.uniquePaths(3, 7) == 28, "uniquePaths");
        check(BruteForceCore.canPartition(new int[]{1,5,11,5}), "canPartition");
        check(BruteForceCore.minCostConnectPoints(new int[][]{{0,0},{2,2},{3,10},{5,2},{7,0}}) == 20, "MST");

        System.out.println("BruteForceCore Java smoke tests passed.");
    }
}
