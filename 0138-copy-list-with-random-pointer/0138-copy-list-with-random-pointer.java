/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null) return null;
        Node temp=head;
        Node dummy=new Node(-1);
        Node tem=dummy;
        HashMap<Node,Node> map=new HashMap<>();
        while(temp!=null){
            Node cur=new Node(temp.val);
            tem.next=cur;
            tem=tem.next;
            map.put(temp,cur);
            temp=temp.next;
        }
        temp=head;
        tem=dummy.next;
        while(temp!=null){
            if(temp.random==null) tem.random=null;
            else{
                tem.random=map.get(temp.random);
            }
            temp=temp.next;
            tem=tem.next;
        }
        return dummy.next;
    }
}