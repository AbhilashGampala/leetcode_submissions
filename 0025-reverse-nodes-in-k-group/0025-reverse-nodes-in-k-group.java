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
    public ListNode reverse(ListNode head){
        if(head==null||head.next==null) return head;
        ListNode cur=head;
        ListNode next=head;
        ListNode prev=null;
        while(cur!=null){
            next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;
        }
        return prev;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode dummy = new ListNode();
        dummy.next = head;

        ListNode prevGroup=dummy;
        ListNode nextGroup;
        while(true){
            ListNode temp=prevGroup;
            for(int i=0;i<k&&temp!=null;i++){
                temp=temp.next;
            }
            if(temp==null) break;
            nextGroup=temp.next;
            temp.next=null;
            ListNode groupHead=prevGroup.next;
            prevGroup.next=reverse(groupHead);
            groupHead.next=nextGroup;
            prevGroup=groupHead;
        }
        return dummy.next;
        
    }
}