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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Deque<TreeNode> q=new ArrayDeque<>();
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        q.offer(root);
        while(!q.isEmpty()){
            int len=q.size();
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<len;i++){
                TreeNode f=q.poll();
                temp.add(f.val);
                if(f.left!=null){
                    q.offer(f.left);
                }
                if(f.right!=null){
                    q.offer(f.right);
                }
            }
            if(ans.size()%2!=0){
                Collections.reverse(temp);
                ans.add(temp);
            }else{
                ans.add(temp);
            }
        }
        return ans;
    }
}