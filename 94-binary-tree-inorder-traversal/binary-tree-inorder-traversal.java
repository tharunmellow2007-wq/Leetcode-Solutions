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
    public List<Integer> list=new ArrayList<>();
    public List<Integer> inorderTraversal(TreeNode root) {
        ret(root);
        return list;
    }
    public void ret(TreeNode temp){
        if(temp==null){
            return;
        }
        ret(temp.left);
        list.add(temp.val);
        ret(temp.right);
    }
}