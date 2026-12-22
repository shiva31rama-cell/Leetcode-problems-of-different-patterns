class ListNode:
    def __init__(self, value: int = 0):
        self.val = value
        self.next = None

def brute_force(head: ListNode | None) -> ListNode | None:
    nodes: list[ListNode] = []
    current = head

    while current is not None:
        nodes.append(current)
        current = current.next

    if not nodes:
        return None

    for index in range(len(nodes) - 1, 0, -1):
        nodes[index].next = nodes[index - 1]

    nodes[0].next = None
    return nodes[-1]

