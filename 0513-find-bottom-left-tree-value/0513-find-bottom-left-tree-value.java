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
    public int findBottomLeftValue(TreeNode root) {
        Deque<TreeNode> q=new ArrayDeque<>();
        if(root == null){
            return -1;
        }
        int left=root.val;
        q.offer(root);
        while(!q.isEmpty()){
            int len=q.size();
            for(int i=0;i<len;i++){
                TreeNode f=q.poll();
                if(i==0){
                    left=f.val;
                }
                if(f.left!=null){
                    q.offer(f.left);
                }
                if(f.right!=null){
                    q.offer(f.right);
                }
            }
        }
        return left;
    }
}