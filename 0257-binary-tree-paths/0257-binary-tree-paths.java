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
    public void paths(TreeNode root,List<String> ans,String str){
        if(root==null){
            return;
        }
        if(root.left==null && root.right==null) {
            str+=Integer.toString(root.val);
            ans.add(str);
            return;
        }
        str+=Integer.toString(root.val);
        str+="->";
        paths(root.left,ans,str);
        paths(root.right,ans,str);
    }
    public List<String> binaryTreePaths(TreeNode root) {
       List<String> ans = new ArrayList<>();
       if(root==null) return ans;
       paths(root,ans,"");
       return ans;
    }
}