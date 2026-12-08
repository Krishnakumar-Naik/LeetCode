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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        List<Integer> al=new ArrayList<>();
        while(list1!=null && list2!=null){
            if(list1.val<list2.val){
                al.add(list1.val);
                list1=list1.next;
            }else{
                al.add(list2.val);
                list2=list2.next;
            }
        }
        while(list1!=null){
            al.add(list1.val);
            list1=list1.next;
        }
        while(list2!=null){
            al.add(list2.val);
            list2=list2.next;
        }
        ListNode head=null;
        ListNode cur=null;
        for(int i=0;i<al.size();i++){
            if(head==null){
                head=new ListNode(al.get(i));
                cur=head;
            }else{
            cur.next=new ListNode(al.get(i));
            cur=cur.next; 
            }
        }
        return head;
    }
}