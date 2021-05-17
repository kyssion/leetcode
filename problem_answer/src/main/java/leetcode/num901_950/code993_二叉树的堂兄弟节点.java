package leetcode.num901_950;

import leetcode.util.TreeNode;

public class code993_二叉树的堂兄弟节点 {


    public static void main(String[] args) {
        TreeNode treeNode = TreeNode.create(new int[]{1,2,3,-1,4});
        System.out.println(new code993_二叉树的堂兄弟节点().isCousins(treeNode,2,3));
    }

    int xLength;
    int yLength;

    /**
     * 截支优化 - 注意特性节点的问题
     * @param root
     * @param x
     * @param y
     * @return
     */
    public boolean isCousins(TreeNode root, int x , int y){
        xLength = -1;
        yLength = -1;
        findLength(root, x , y,0);
        return xLength!=-1&&yLength!=-1&&xLength==yLength;
    }

    public boolean  findLength(TreeNode root, int x, int y,int length) {
        if(root==null){
            return false;
        }
        if (x==root.val){
            xLength = length;
            return true;
        }
        if (y==root.val){
            yLength = length;
            return true;
        }
        if (findLength(root.left,x,y, length+1)){
            return false;
        }
        findLength(root.right, x, y, length + 1);
        return false;
    }
}
