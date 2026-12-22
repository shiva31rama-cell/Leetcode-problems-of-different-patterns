class TreeNode:
    def __init__(self, value: int = 0):
        self.val = value
        self.left = None
        self.right = None

def brute_force(root: TreeNode | None) -> int:
    if root is None:
        return 0
    left_height = brute_force(root.left)
    right_height = brute_force(root.right)
    return 1 + max(left_height, right_height)

