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
    public boolean solve(TreeNode root, int target){
        if(root.left==null && root.right==null){
            if(target-root.val==0) return true;
            return false;
        }
        if(root.left==null) return solve(root.right,target-root.val);
        if(root.right==null) return solve(root.left,target-root.val);
        return solve(root.right,target-root.val) || solve(root.left,target-root.val);

    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null) return false;
        return solve(root,targetSum);
    }
}