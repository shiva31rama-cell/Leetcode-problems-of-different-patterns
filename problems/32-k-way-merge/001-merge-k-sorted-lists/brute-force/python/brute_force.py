class ListNode:
    def __init__(self, value: int = 0):
        self.val = value
        self.next = None

def brute_force(lists: list[ListNode | None]) -> ListNode | None:
    values: list[int] = []

    for head in lists:
        current = head
        while current is not None:
            values.append(current.val)
            current = current.next

    dummy = ListNode()
    tail = dummy
    for value in sorted(values):
        tail.next = ListNode(value)
        tail = tail.next

    return dummy.next

