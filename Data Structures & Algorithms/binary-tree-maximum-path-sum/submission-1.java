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

    private int maxSum = Integer.MIN_VALUE;

    public int traverse(TreeNode node){
        if(node != null){
            int maxLeft = Math.max(0,traverse(node.left));
            int maxRight = Math.max(0,traverse(node.right));
            maxSum = Math.max(maxSum, node.val + maxLeft + maxRight);
            return Math.max(node.val + maxLeft, node.val + maxRight);
        }
        return 0;
    }

    public int maxPathSum(TreeNode root) {
        traverse(root);
        return maxSum;
    }
}
