package kyssion.leetcode.num401_450;

import kyssion.leetcode.util.TreeNode;

public class code403_左子叶之和 {
    public int sumOfLeftLeaves(TreeNode root) {
        if(root==null){
            return 0;
        }
        return ans(root.left,true)+ans(root.right,false);
    }
    public int ans(TreeNode item, boolean isLeft){
        if(item ==null){
            return 0;
        }
        int left = ans(item.left,true);
        int right= ans(item.right,false);
        return (item.left==null&&item.right==null&&isLeft?item.val:left)+right;
    }

    public int sumOfLeftLeaves2(TreeNode root) {
        if (root == null) return 0;
        int sum = 0;
        if (root.left != null && root.left.left == null && root.left.right == null) {
            sum += root.left.val;
        }
        return sum + sumOfLeftLeaves2(root.left) + sumOfLeftLeaves2(root.right);
    }
}
