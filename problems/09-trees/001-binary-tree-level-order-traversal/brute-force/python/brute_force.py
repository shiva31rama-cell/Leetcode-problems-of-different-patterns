class TreeNode:
    def __init__(self, value: int = 0):
        self.val = value
        self.left = None
        self.right = None

def brute_force(root: TreeNode | None) -> list[list[int]]:
    def height(node: TreeNode | None) -> int:
        if node is None:
            return 0
        return 1 + max(height(node.left), height(node.right))

    def collect(node: TreeNode | None, depth: int, level: list[int]) -> None:
        if node is None:
            return
        if depth == 0:
            level.append(node.val)
            return
        collect(node.left, depth - 1, level)
        collect(node.right, depth - 1, level)

    result: list[list[int]] = []
    for depth in range(height(root)):
        level: list[int] = []
        collect(root, depth, level)
        result.append(level)

    return result

