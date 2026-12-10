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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode cur=head;
        int l=0;
        while(cur!=null){
            cur=cur.next;
            l++;
        }
        if(l==n){
            return head.next;
        }
        l=l-n;
        cur=head;
        ListNode pre=null;
        for(int i=1;i<l;i++){
            cur=cur.next;
        }
        cur.next=cur.next.next;
        return head;
        

    }
}