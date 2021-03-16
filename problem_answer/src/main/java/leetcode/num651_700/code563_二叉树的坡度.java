package leetcode.num651_700;

import leetcode.util.TreeNode;

public class code563_二叉树的坡度 {
    int all = 0;
    public int findTilt(TreeNode root) {
       all = 0;

        getSum(root);
       return all;
    }

    private int getSum(TreeNode root) {
        if(root == null){
            return 0;
        }

        int allLeft = getSum(root.left);
        int allRight = getSum(root.right);
        all+= Math.abs(allLeft-allRight);
        return allLeft+root.val+allRight;
    }
}
