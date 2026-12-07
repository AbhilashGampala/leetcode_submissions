/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if(head==null) return null;
        Node curr=head;
        while(curr!=null){
            if(curr.child!=null){
                Node temp=curr.next;
                curr.next=flatten(curr.child);
                curr.child.prev=curr;
                curr.child=null;
                Node last=curr;
                while(last.next!=null){
                    last=last.next;
                }
                if(temp!=null){
                    last.next=temp;
                    temp.prev=last;
                }
            }
            curr=curr.next;
        }
        return head;
    }
}