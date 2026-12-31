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
    public int maxLevelSum(TreeNode root) {
        Deque<TreeNode> q=new ArrayDeque<>();
        if(root==null){
            return 0;
        }
        q.offer(root);
        int ans=0;int c=0;int mx=Integer.MIN_VALUE;
        while(!q.isEmpty()){
            int len=q.size();
            c++;int sum=0;
            for(int i=0;i<len;i++){
                TreeNode f=q.poll();
                sum+=f.val;
                if(f.left!=null){
                    q.offer(f.left);
                }
                if(f.right!=null){
                    q.offer(f.right);
                }
            }
            if(sum>mx){
                mx=sum;
                ans=c;
            }
        }
        return ans;
    }
}