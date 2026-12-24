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
        ListNode prev=null;
        ListNode next;
        while(cur!=null){
            next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;
        }
        return prev;
    }
    public ListNode reverseBetween(ListNode head, int left, int r) {
        ListNode prev=null;
        ListNode next=null;
        ListNode temp=head;
        ListNode leftnode=head;
        int l=1;
        while(temp!=null){
            if(l+1==left) {
                prev=temp;
                leftnode=temp.next;
            }
            if(l==r){
                next=temp.next;
                temp.next=null;
            }
            temp=temp.next;
            l++;
        }

        ListNode reversednode=reverse(leftnode);
        ListNode tail=reversednode;
        while(tail.next!=null) tail=tail.next;
        if(prev!=null){
            prev.next=reversednode;
        }
        if(prev==null) {
            head=reversednode;
        }

        if(next!=null) tail.next=next;
        return head;
    }
}