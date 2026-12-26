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
    public int maxDepth(TreeNode root) {
        if (root == null)
            return 0;

        int leftDepth = calcDepth(root.left, 0);
        int rightDepth = calcDepth(root.right, 0);

        return Math.max(leftDepth, rightDepth) + 1;
    }

    private int calcDepth(TreeNode root, int currDepth) {
        if (root == null)
            return currDepth;

        return Math.max(calcDepth(root.left, currDepth) + 1, calcDepth(root.right, currDepth) + 1);
    }
}
