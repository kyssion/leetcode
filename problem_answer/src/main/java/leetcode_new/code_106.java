package leetcode_new;

import leetcode.util.Node;
import leetcode.util.ShowUtil;
import leetcode.util.TreeNode;

public class code_106 {

    public static void main(String[] args) {
        TreeNode item = new code_106().buildTree(
                new int[]{9,3,15,20,7}, new int[]{9,15,7,20,3}
        );
        ShowUtil.showTreeNode(item);
    }

    int index = 0;
    // 方法1 从左往右递归
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int left = 0;
        int right = postorder.length-1;
        index = postorder.length-1;
        return buildTreeLow(left, right, inorder, postorder);
    }

    private TreeNode buildTreeLow(int left, int right, int[] inorder, int[] postorder) {
        if (left > right || index<0){
            return null;
        }
        TreeNode now = new TreeNode(postorder[index]);
        int next = right;
        for (int a=left;a<=right;a++){
            if (inorder[a]==postorder[index]){
                next = a;
                break;
            }
        }
        index --;
        now.right = buildTreeLow(next+1, right,inorder, postorder);
        now.left = buildTreeLow(left, next-1, inorder, postorder);
        return  now;
    }

    // 方法2 从右往左递归
    public TreeNode buildTreeV2(int[] inorder , int[] postorder){
        return null;
    }
}
