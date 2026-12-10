/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        // Set<ListNode> st=new HashSet<>();
        // ListNode cur=head;
        // while(cur!=null){
        //     if(st.contains(cur)){
        //         return cur;
        //     }
        //     st.add(cur);
        //     cur=cur.next;
        // }
        // return null;
        ListNode slow=head;
        ListNode fast=head;
        
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                ListNode p2=slow;
                ListNode p1=head;
        while(p1!=p2){
            p1=p1.next;
            p2=p2.next;

        }
        return p1;
            }
            
        }
        return null;
        
    }
}