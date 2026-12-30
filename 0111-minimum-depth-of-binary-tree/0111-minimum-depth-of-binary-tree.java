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
    public int minDepth(TreeNode root) {
        Deque<TreeNode> q=new ArrayDeque<>();
        if(root==null){
            return 0;
        }
        q.offer(root);
        int c=0;
        while(!q.isEmpty()){
            int len=q.size();
            c++;
            for(int i=0;i<len;i++){
                TreeNode f=q.poll();
                if(f.left!=null){
                    q.offer(f.left);
                }
                if(f.right!=null){
                    q.offer(f.right);
                }
                if(f.left==null && f.right==null){
                    return c;
                }
            }
                
                
        }
        return c;
    }
}