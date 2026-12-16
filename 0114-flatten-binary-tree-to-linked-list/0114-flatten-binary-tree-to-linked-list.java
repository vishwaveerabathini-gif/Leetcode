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
    public void traverse(TreeNode temp,ArrayList<TreeNode> arr){
        if(temp==null){
            return;
        }
        TreeNode s=temp;
        arr.add(s);
        traverse(temp.left,arr);
        traverse(temp.right,arr);
    }
    public void flatten(TreeNode root) {
        ArrayList<TreeNode> arr=new ArrayList<>();
        TreeNode temp=root;
        traverse(temp,arr);
        temp=root;
        for(int i=1;i<arr.size();i++){
            temp.right=arr.get(i);
            temp.left=null;
            temp=temp.right;
        }
        return ;
    }
}