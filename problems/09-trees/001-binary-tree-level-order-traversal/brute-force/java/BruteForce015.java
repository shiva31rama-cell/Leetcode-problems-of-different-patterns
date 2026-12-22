import java.util.*;

class BruteForce015 {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int value) { val = value; }
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        int height = height(root);

        for (int depth = 0; depth < height; depth++) {
            List<Integer> level = new ArrayList<>();
            collectAtDepth(root, depth, level);
            result.add(level);
        }
        return result;
    }

    private int height(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    private void collectAtDepth(TreeNode node, int depth, List<Integer> level) {
        if (node == null) return;
        if (depth == 0) {
            level.add(node.val);
            return;
        }
        collectAtDepth(node.left, depth - 1, level);
        collectAtDepth(node.right, depth - 1, level);
    }
}
