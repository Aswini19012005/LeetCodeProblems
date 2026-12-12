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
    public ListNode mergeTwoLists(ListNode x, ListNode y) {
        ListNode dummy=new ListNode(-1);
        ListNode k=dummy;

        while(x!=null && y!=null){
            if(x.val<y.val){
                k.next=x;
                x=x.next;
            }
            else{
                k.next=y;
                y=y.next;
            }
            k=k.next;
        }
        if(x==null)k.next=y;
        else k.next=x;

        return dummy.next;
    }
}