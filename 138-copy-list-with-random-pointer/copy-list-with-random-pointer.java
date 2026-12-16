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
        if( head == null){
            return head;
        }
        Node temp = head;
        // clone nodes bna rhe hai 
        while( temp != null){
            Node clone = new Node( temp.val);
            clone.next = temp.next;
            temp.next = clone;
            temp = clone.next;
        }
 //      copy random pointers: 
        temp = head;
        while( temp != null){
            // new node ka random = old node ke random ka next hai
            Node oldnode = temp;
            Node newnode = temp.next;
            if( oldnode.random != null){
                newnode.random = oldnode.random.next; 
            }
            temp = newnode.next;
        }

        // detach krdo
    temp = head;
    Node anslist = head.next;
    while( temp != null){
        Node oldnode = temp;
        Node clone = temp.next;
        oldnode.next = clone.next;
        if( clone.next != null){
            clone.next = clone.next.next;
        }
        temp = temp.next;
    }
        return anslist;
    }
}