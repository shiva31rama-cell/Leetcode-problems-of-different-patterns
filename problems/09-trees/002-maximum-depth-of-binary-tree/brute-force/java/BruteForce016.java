class BruteForce016 {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int value) { val = value; }
    }

    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = maxDepth(root.left);
        int rightHeight = maxDepth(root.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
