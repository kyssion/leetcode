package leetcode.num501_550;

import leetcode.util.TreeNode;

/**
 * 简单递归
 */
public class code543_二叉树的直径 {
    class Solution {
        int max;
        public int diameterOfBinaryTree(TreeNode root) {
            max=0;
            ans(root);
            return max;
        }

        private int ans(TreeNode root) {
            if(root==null){
                return 0;
            }
            int leftMax = ans(root.left);
            int rightMax = ans(root.right);
            max = Math.max(leftMax+rightMax,max);
            return Math.max(leftMax,rightMax);
        }
    }
}
