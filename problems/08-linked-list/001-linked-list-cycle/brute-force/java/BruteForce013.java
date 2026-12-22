import java.util.*;

class BruteForce013 {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int value) { val = value; }
    }

    public boolean hasCycle(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        ListNode current = head;

        while (current != null) {
            if (visited.contains(current)) {
                return true;
            }
            visited.add(current);
            current = current.next;
        }
        return false;
    }
}
