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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode i = l1;
        ListNode j = l2;
        int sum = 0, c = 0;
        ListNode dn = new ListNode(-1);
        ListNode d = dn;
        while(i != null && j != null) {
            int d1 = i.val;
            int d2 = j.val;
            sum = d1+d2+c;
            c = sum/10;
            ListNode node = new ListNode(sum%10);
            d.next = node;
            node.next = null;
            d = node;
            i = i.next;
            j = j.next;
        }
        while(i != null) {
            int di = i.val;
            sum = di+c;
            c = sum/10;
            ListNode node = new ListNode(sum%10);
            d.next = node;
            node.next = null;
            d = node;
            i = i.next;
        }
        while(j != null) {
            int di = j.val;
            sum = di+c;
            c = sum/10;
            ListNode node = new ListNode(sum%10);
            d.next = node;
            node.next = null;
            d = node;
            j = j.next;
        }
        if(c != 0) {
            ListNode node = new ListNode(c);
            d.next = node;
            node.next = null;
            d = node;
        }
        return dn.next;
    }
}