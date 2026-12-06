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
        Node t = head;
        while(t != null) {
            Node node = new Node(t.val);
            node.next = t.next;
            t.next = node;
            t = node.next;
        }
        t = head;
        while(t != null) {
            if(t.random != null) {
                t.next.random = t.random.next;
            }
            t = t.next.next;
        }
        t = head;
        Node dummy = new Node(-1);
        Node d = dummy;
        while(t != null) {
            Node copy = t.next;
            t.next = copy.next;
            d.next = copy;
            d = copy;
            t = t.next;
        }
        return dummy.next;
    }
}