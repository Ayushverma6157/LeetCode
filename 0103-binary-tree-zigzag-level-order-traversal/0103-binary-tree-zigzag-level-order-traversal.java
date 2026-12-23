class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public void solve(TreeNode root){
        if(root==null) return ;
        Queue<TreeNode> q=new ArrayDeque<>();
        q.offer(root);
        boolean kuch=true;
        while(!q.isEmpty()){
            int size=q.size();
            List<Integer> curr=new ArrayList<>();
            for(int i=1;i<=size;i++){
                TreeNode temp=q.poll();
                curr.add(temp.val);
                if(temp.left!=null) q.offer(temp.left);
                if(temp.right!=null) q.offer(temp.right);
            }
            if(!kuch) Collections.reverse(curr);
            kuch=!kuch;
            ans.add(curr);
        }
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        solve(root);
        return ans;
    }
}