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
    public boolean hasCycle(ListNode head) {
        List<ListNode> al=new ArrayList<>();
        ListNode cur=head;
        while(cur!=null){
            if(al.contains(cur)){
                return true;
            }
            al.add(cur);
            cur=cur.next;
        }
        return false;
    }
}