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
    public List<Integer> largestValues(TreeNode root) {
        Deque<TreeNode> q=new ArrayDeque<>();
        List<Integer> ans=new ArrayList<>();

        if(root==null){
            return ans;
        }
        q.offer(root);

        while(!q.isEmpty()){
            int len=q.size();
            int mx=Integer.MIN_VALUE;
            for(int i=0;i<len;i++){
                TreeNode f=q.poll();
                mx=Math.max(mx,f.val);
                if(f.left!=null){
                    q.offer(f.left);
                }
                if(f.right!=null){
                    q.offer(f.right);
                }
            }
            ans.add(mx);
        }
        return ans;
    }
}