class ListNode:
    def __init__(self, value: int = 0):
        self.val = value
        self.next = None

def brute_force(head: ListNode | None) -> bool:
    visited: set[ListNode] = set()
    current = head

    while current is not None:
        if current in visited:
            return True
        visited.add(current)
        current = current.next

    return False

