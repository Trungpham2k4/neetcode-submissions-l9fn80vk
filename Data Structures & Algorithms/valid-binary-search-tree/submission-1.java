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

    private List<Integer> list = new ArrayList<>();
    private boolean valid = true;
    public void traverse(TreeNode node){
        if(!valid) return;
        if(node != null){
            traverse(node.left);
            if(!list.isEmpty()){
                if(node.val <= list.getLast()){
                    valid = false;
                    return;
                }
            }
            list.add(node.val);
            traverse(node.right);
        }
    }

    public boolean isValidBST(TreeNode root) {
        traverse(root);
        return valid;
    }
}
