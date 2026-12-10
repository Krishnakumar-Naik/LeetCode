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
    public boolean isPalindrome(ListNode head) {
        
        ListNode ch=head;
        ArrayList<Integer> al=new ArrayList<>();
        
        while(ch!=null){
            al.add(ch.val);
            ch=ch.next;
        }
        ListNode cur=head;
        ListNode prev=null;
        while(cur!=null){
            ListNode next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;
        }
        ListNode t1=prev;
        int i=0;
        while(t1!=null){
            if(t1.val!=al.get(i)){
                return false;
            }i++;
            t1=t1.next;
        }
        
        return true;
    }
}