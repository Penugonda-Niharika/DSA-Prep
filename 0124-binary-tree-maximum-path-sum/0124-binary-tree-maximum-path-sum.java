class Solution {
    int max = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        if (root == null) return 0;

        maxGain(root);

        return max;
    }

    public int maxGain(TreeNode root) {
        if (root == null) return 0;

        int l = Math.max(0, maxGain(root.left));
        int r = Math.max(0, maxGain(root.right));

        max = Math.max(max, root.val + l + r);

        return root.val + Math.max(l, r);
    }
}