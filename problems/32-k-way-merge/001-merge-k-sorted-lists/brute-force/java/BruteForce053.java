import java.util.*;

class BruteForce053 {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int value) { val = value; }
    }

    public ListNode mergeKLists(ListNode[] lists) {
        List<Integer> values = new ArrayList<>();
        for (ListNode head : lists) {
            ListNode current = head;
            while (current != null) {
                values.add(current.val);
                current = current.next;
            }
        }

        Collections.sort(values);
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }
}
