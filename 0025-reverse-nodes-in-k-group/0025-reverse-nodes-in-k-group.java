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
    ListNode retreive(ListNode head, int k) {
        int c = 1;
        ListNode t = head;
        while(t != null) {
            if(c == k) return t;
            c++;
            t = t.next;
        }
        return null;
    }
    ListNode rev(ListNode head) {
        ListNode p = null; 
        ListNode f = null; 
        ListNode t = head;
        while(t != null) {
            f = t.next;
            t.next = p;
            p = t;
            t = f;
        } 
        return p;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode prevNode = null, nextNode = null;
        while(temp != null) {
            ListNode kthNode = retreive(temp,k);
            if(kthNode == null) {
                if(prevNode != null) {
                    prevNode.next = temp;
                }
                break;
            }
            nextNode = kthNode.next;
            kthNode.next = null;
            ListNode newHead = rev(temp);
            if(head == temp) {
                head = kthNode;
            } else {
                prevNode.next = kthNode;
            }
            prevNode = temp;
            temp = nextNode;
        }
        return head;
    }
}