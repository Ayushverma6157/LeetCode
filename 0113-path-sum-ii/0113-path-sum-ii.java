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
    List<List<Integer>> ans=new ArrayList<>();
    public void solve(TreeNode root, int target, ArrayList<Integer> curr){
        if(root.left==null && root.right==null){
            if(target-root.val==0){
                curr.add(root.val);
                ans.add(new ArrayList<>(curr));
                curr.remove(curr.size()-1);
                return ;
            }
            return ;
        }
        curr.add(root.val);
        if(root.left!=null) solve(root.left,target-root.val,curr);
        if(root.right!=null) solve(root.right,target-root.val,curr);
        curr.remove(curr.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if(root==null) return ans;
        solve(root,targetSum,new ArrayList<>());
        return ans;
    }
}