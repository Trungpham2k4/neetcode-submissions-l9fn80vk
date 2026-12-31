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

    private int value;

    private void inOrder(TreeNode node, int[] k){
        if(node != null){
            inOrder(node.left, k);
            if(k[0] == 1){
                k[0]--;
                value = node.val;
                return;
            }
            k[0]--;
            inOrder(node.right, k);
        }
    }

    public int kthSmallest(TreeNode root, int k) {
        int[] ref = new int[1];
        ref[0] = k;
        inOrder(root, ref);
        return value;
    }
}
