/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public void solve(Node root){
        if(root==null) return ;
        Queue<Node> q=new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();
            List<Integer> curr=new ArrayList<>();
            for(int i=0;i<size;i++){
                Node temp=q.poll();
                curr.add(temp.val);
                for(Node x:temp.children){
                    q.offer(x);
                }
            }
            ans.add(curr);
        }
    }
    public List<List<Integer>> levelOrder(Node root) {
        solve(root);
        return ans;
    }
}