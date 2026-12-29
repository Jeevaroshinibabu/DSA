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
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return build(nums,0,nums.length-1);
    }

    TreeNode build(int[] nums,int l,int r){
        if(l>r){
            return null;
        }

        int in=-1,m=Integer.MIN_VALUE;
        for(int i=l;i<=r;i++){
            if(m<nums[i]){
                in=i;
                m=nums[i];
            }
        }

        TreeNode root=new TreeNode(m);
        root.left=build(nums,l,in-1);
        root.right=build(nums,in+1,r);

        return root;
    }
}