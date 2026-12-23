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
    public int height(TreeNode root){
        if(root==null) return 0;
        int lefth = height(root.left);
        int righth = height(root.right);
        return Math.max(lefth,righth)+1;
    }
    public int diameter(TreeNode root){
        if(root==null) return 0;
        int left = diameter(root.left);
        int lheight = height(root.left);
        int right = diameter(root.right);
        int rheight = height(root.right);
        int max = lheight+rheight+1;
        return Math.max(max,Math.max(left,right));
    }
    public int diameterOfBinaryTree(TreeNode root) {
       return diameter(root)-1;
    }
}