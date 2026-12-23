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
    int ans=0;
    public void solve(TreeNode root, int cn){
        if(root.left==null && root.right==null){
            cn=(cn*10)+root.val;
            ans+=cn;
            return ;
        }
        if(root.left!=null) solve(root.left,cn*10+root.val);
        if(root.right!=null) solve(root.right,cn*10+root.val);
        return ;
    }
    public int sumNumbers(TreeNode root) {
        solve(root,0);
        return ans;
    }
}