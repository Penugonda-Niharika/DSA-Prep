/**
 * Definition for singly-linked list.
 * phttps://assets.leetcode.com/uploads/2021/02/19/rev1ex1.jpg$0ublic class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode temp = head;
        ListNode prev = null;
        while(temp != null) {
            ListNode f = temp.next;
            temp.next = prev;
            prev = temp;
            temp = f;
        }
        return prev;
    }
}