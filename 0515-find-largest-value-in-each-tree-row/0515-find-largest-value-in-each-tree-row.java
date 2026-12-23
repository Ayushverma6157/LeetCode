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
    List<Integer> ans=new ArrayList<>();
    public void solve(TreeNode root){
        if(root==null) return ;
        Queue<TreeNode> q=new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();
            int l=(q.peek()).val;
            List<Integer> curr=new ArrayList<>();
            for(int i=1;i<=size;i++){
                TreeNode temp=q.poll();
                l=Math.max(l,temp.val);
                if(temp.left!=null) q.offer(temp.left);
                if(temp.right!=null) q.offer(temp.right);
            }
            ans.add(l);
        }
    }
    public List<Integer> largestValues(TreeNode root) {
        solve(root);
        return ans;
    }
}