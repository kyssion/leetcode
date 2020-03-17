package leetcode.num151_200;

import leetcode.util.TreeNode;

public class code156_上下反转二叉树 {
    public TreeNode upsideDownBinaryTree(TreeNode root) {
        if(root==null){
            return  null;
        }
        return createNewTree(root.left,root.right);
    }

    private TreeNode createNewTree(TreeNode root, TreeNode right) {
        TreeNode nowRight= root.right;
        if(right!=null) {
            root.right = createNewTree(right, right.right);
        }
        if(root.left==null){
            return root;
        }else{
            return createNewTree(root.left,nowRight);
        }
    }
}
