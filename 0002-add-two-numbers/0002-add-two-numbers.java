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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode current1=l1,current2=l2;
        ListNode head = new ListNode();
        ListNode current3=head;
        int carry=0;
        while (current1!=null || current2!=null)
        {
            int sum=carry;
            if (current1!=null)
            {
                sum+=current1.val;
                current1=current1.next;
            }
            if (current2!=null)
            {
                sum+=current2.val;
                current2=current2.next;
            }
            carry=sum/10;
            ListNode newnode=new ListNode(sum%10);
            current3.next=newnode;
            current3=current3.next;
        }
        if (carry!=0)
        {
            ListNode newnode=new ListNode(carry);
            current3.next=newnode;
            current3=current3.next;  
        }
        return head.next;
    }
}