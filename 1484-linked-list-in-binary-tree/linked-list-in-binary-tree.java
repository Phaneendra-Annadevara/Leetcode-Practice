/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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
    public boolean isSubPath(ListNode head, TreeNode root) {
         List<Integer> list = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        if(root != null){
            stack.push(root);
        }
        while(!stack.isEmpty()){
            TreeNode curr = stack.pop();
            if(curr.val==head.val && check(head,curr)){
                return true;
            }
            if(curr.left!=null){
                stack.push(curr.left);
            } 
            if(curr.right!=null){
                stack.push(curr.right);
            }
        }
        return false;
    }

    public boolean check(ListNode head, TreeNode root){
        if(head==null) return true;
        if(root==null || head.val != root.val) return false;
        return check(head.next,root.left) || check(head.next,root.right);
    }
 
}