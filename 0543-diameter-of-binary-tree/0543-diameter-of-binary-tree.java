/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int ans = -1;
     int ht(TreeNode root) {
        if(root == null) return 0;
        int left = ht(root.left);
        int right = ht(root.right);
        return 1+Math.max(left, right);
    }
    void max(TreeNode root) {
        if(root == null) return;
        int l = ht(root.left);
        int r = ht(root.right);
        ans = Math.max(ans, l+r);
        max(root.left);
        max(root.right);
    }
    public int diameterOfBinaryTree(TreeNode root) {
       
        max(root);
        return ans;
    }
}