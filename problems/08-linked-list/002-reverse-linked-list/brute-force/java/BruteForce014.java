import java.util.*;

class BruteForce014 {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int value) { val = value; }
    }

    public ListNode reverseList(ListNode head) {
        List<ListNode> nodes = new ArrayList<>();
        ListNode current = head;

        while (current != null) {
            nodes.add(current);
            current = current.next;
        }

        if (nodes.isEmpty()) {
            return null;
        }

        for (int index = nodes.size() - 1; index > 0; index--) {
            nodes.get(index).next = nodes.get(index - 1);
        }
        nodes.get(0).next = null;

        return nodes.get(nodes.size() - 1);
    }
}
