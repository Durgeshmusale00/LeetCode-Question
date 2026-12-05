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
    class Answer{
            boolean flag = true;
        }

        public boolean isBalanced(TreeNode root) {
            if(root == null) return true;
            Answer ans = new Answer();
            helper(root, ans);
            return ans.flag;
        }

    public int helper(TreeNode root, Answer ans){
        //base case 
        if(!ans.flag) return -1;
        if(root == null) return -1;

        int left = helper(root.left, ans);
        int right = helper(root.right, ans);

        if(Math.abs(right-left) > 1) ans.flag = false;

        return Math.max(left, right) + 1;
    }
}