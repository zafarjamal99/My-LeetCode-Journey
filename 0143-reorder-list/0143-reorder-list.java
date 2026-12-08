
class Solution {
    public void reorderList(ListNode head) {

        if (head == null || head.next == null)
            return;

        ListNode current1 = head, fast = head, slow = head, current = head;

        // Find middle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        ListNode current2 = slow.next;
        slow.next = null;

        ListNode prev = null;

        while (current2 != null) {
            ListNode next = current2.next;
            current2.next = prev;
            prev = current2;
            current2 = next;
        }

        current2 = prev;

        // Merge
        while (current1 != null && current2 != null) {
            current1 = current;

            ListNode next1 = current1.next;
            ListNode next2 = current2.next;

            current1.next = current2;
            current2.next = next1;

            current = next1;
            current1 = next1;
            current2 = next2;
        }
    }
}
