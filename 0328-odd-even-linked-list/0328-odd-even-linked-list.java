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
    public ListNode oddEvenList(ListNode head) {
        // List<ListNode> al=new ArrayList<>();
        // List<ListNode> bl=new ArrayList<>();
        // int c=0;
        // ListNode cur=head;
        // while(cur!=null){
        //     if(c%2==0){
        //         al.add(cur);
        //     }else{
        //         bl.add(cur);
        //     }
        //     cur=cur.next;
        //     c++;
        // }
        // if(c==0){
        //     return head;
        // }
        // cur=head;
        // for(int i=0;i<al.size();i++){
        //     cur=al.get(i);
        //     cur=cur.next;
        // }
        // for(int i=0;i<bl.size();i++){
        //     cur=bl.get(i);
        //     cur=cur.next;
        // }
        // return head;


        ListNode even=head;
        if(head==null || head.next==null){
            return head;
        }
        ListNode odd=head.next;
        ListNode oddhead=head.next;
        while(odd!=null && odd.next!=null){
            even.next=odd.next;
            even=even.next;
            odd.next=even.next;
            odd=odd.next;
        }
        even.next=oddhead;
        return head;

    }
}