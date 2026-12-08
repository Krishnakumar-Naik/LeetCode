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
    public ListNode middleNode(ListNode head) {
        ListNode cur=head;
        int l=0;
        while(cur!=null){
            l++;
            cur=cur.next;
        }
        int mid=l/2;
        cur=head;
        while(mid!=0){
            cur=cur.next;mid--;
        }
        return cur;
    }
}