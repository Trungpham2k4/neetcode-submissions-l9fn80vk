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

    private boolean isSubTree = false;

    public boolean isSameTree(TreeNode p, TreeNode q){
        if((p == null && q != null) || (p!= null && q == null)) return false;
        if(p == null && q == null) return true;
        if(p.val != q.val) return false;
        return isSameTree(p.left,q.left) && isSameTree(p.right, q.right);
    }

    public void findSubRoot(TreeNode node, TreeNode subRoot){
        if(isSubTree) return;
        if(node != null){
            if(node.val == subRoot.val){
                boolean sol = isSameTree(node, subRoot);
                if(sol){
                    isSubTree = true;
                    return;
                }
            }
            findSubRoot(node.left, subRoot);
            findSubRoot(node.right, subRoot);
        }
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        findSubRoot(root,subRoot);
        return isSubTree;
    }
}
