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
    public ListNode deleteDuplicates(ListNode head) {
        List<ListNode> al=new ArrayList<>();
        ListNode cur=head;
        while(cur!=null){
            ListNode t=cur;
            ListNode i=head;
            int c=0;
            while(i!=null){
                if(cur.val==i.val){
                    c++;
                }    
                i=i.next;
            }
            if(c==1){
                al.add(cur);
            }
            cur=cur.next;
        }
        if(al.isEmpty()){
            return null;
        }
        ListNode anshead=al.get(0);
        ListNode ans=anshead;
        for(int i=1;i<al.size();i++){
            ans.next=al.get(i);
            ans=ans.next;
        }
        ans.next=null;
        return anshead;
    }
}