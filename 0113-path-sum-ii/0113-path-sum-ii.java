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
    public void sum(TreeNode root,int sum,List<Integer> list,List<List<Integer>> ans){
        if(root==null) return;
        list.add(root.val);
        if(root.val==sum && root.left==null && root.right==null){
            ans.add(new ArrayList<>(list));
        }
        sum(root.left,sum-root.val,list,ans);
        sum(root.right,sum-root.val,list,ans);
        list.remove(list.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        if(root==null) return ans;
        sum(root,targetSum,list,ans);
        return ans;
    }
}