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
    public List<Double> averageOfLevels(TreeNode root) {
        Deque<TreeNode> q=new ArrayDeque<>();
        List<Double> ans=new ArrayList<>();
        if(root == null){
            return ans;
        }
        q.offer(root);

        while(!q.isEmpty()){
            int len=q.size();
            double sum=0;
            for(int i=0;i<len;i++){
                TreeNode first=q.poll();
                sum+=first.val;
                if(first.left!=null){
                    q.offer(first.left);
                }
                if(first.right!=null){
                    q.offer(first.right);
                }
            }
            ans.add(sum/len);
        }
        return ans;
    }
}