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
    public ListNode reverseList(ListNode head) {
        List<Integer> al=new ArrayList<>();
        ListNode cur=head;
        while(cur!=null){
            al.add(cur.val);
            cur=cur.next;
        }
        Collections.reverse(al);
        ListNode cur1=head;
        for(int i=0;i<al.size();i++){
            cur1.val=al.get(i);
            cur1=cur1.next;
        }
        
        return head;
    }
}