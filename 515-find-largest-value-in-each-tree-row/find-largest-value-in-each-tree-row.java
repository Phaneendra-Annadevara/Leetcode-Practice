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
        Queue<TreeNode> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();
        if(root==null) return ans;
        if(root!=null){
            q.add(root);
        }
        int res = root.val;
        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> part = new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode curr = q.poll();
                part.add(curr.val);
                Collections.sort(part);
                res = part.get(part.size()-1);
                if(curr.right!=null){
                    q.add(curr.right);
                }
                if(curr.left!=null){
                    q.add(curr.left);
                }
            }
            ans.add(res);
        }
        return ans;
    }
}