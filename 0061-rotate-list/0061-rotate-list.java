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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null) return head;
        ListNode tail = head;
        int len = 1;
        ListNode t = head;
        while (t.next != null) {
            len++;
            t = t.next;

        }
        k = k % len;
        if (k == 0 || head == null)
            return head;
        int pos = len - k;
        t = head;
        while (t != null && pos > 1) {
            t = t.next;
            pos--;
        }
        while (tail.next != null)
            tail = tail.next;
        tail.next = head;
        head = t.next;
        t.next = null;
        return head;
    }
}