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
    public ListNode swapPairs(ListNode head) {
        ListNode d=new ListNode();
        d.next=head;
        ListNode temp=d;
        while(temp.next!=null && temp.next.next!=null){
            ListNode prev=temp.next;
            ListNode cur=temp.next.next;

            prev.next=cur.next;
            cur.next=prev;
            temp.next=cur;

            temp=prev;

        }
        return d.next;
    }
}