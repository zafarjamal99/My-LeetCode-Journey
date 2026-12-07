/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode current1=list1,current2=list2,head,current3;
        if (current1 == null) return current2;
        if (current2 == null) return current1;
        if (current1.val<=current2.val)
        {
            head=current1;
            current1=current1.next;
        }
        else
        {
            head=current2;
            current2=current2.next;
        }
        current3=head;
        while (current1!=null && current2!=null)
        {
            if (current1.val<=current2.val)
            {
                current3.next=current1;
                current1=current1.next;
                current3 = current3.next;
            }
            else
            {
                current3.next=current2;
                current2=current2.next;
                current3 = current3.next;
            }
        }
        while (current1!=null)
        {
            current3.next=current1;
            current1=current1.next;
            current3 = current3.next;
        }
        while (current2!=null)
        {
            current3.next=current2;
            current2=current2.next; 
            current3 = current3.next;
        }
        return head;
    }
}