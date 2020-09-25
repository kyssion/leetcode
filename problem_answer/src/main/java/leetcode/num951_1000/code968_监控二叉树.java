package leetcode.num951_1000;

import leetcode.util.TreeNode;

public class code968_监控二叉树 {
    class MyTree {
        int hasT = 0;
        int noT = 0;
        int noJ = 0;
        MyTree left;
        MyTree right;
    }


    public int minCameraCover(TreeNode root) {
        MyTree myRoot = copy(root);
        ans(myRoot);
        return Math.min(myRoot.hasT, myRoot.noT);
    }

    private void ans(MyTree myRoot) {
        if (myRoot == null) {
            return;
        }

        if (myRoot.left == null && myRoot.right == null) {
            myRoot.hasT = 1;
            myRoot.noT = 0;
            myRoot.noJ = 0;
            return;
        }
        ans(myRoot.left);
        ans(myRoot.right);

        if (myRoot.left == null) {
            myRoot.hasT = 1 + Math.min(Math.min(myRoot.right.hasT, myRoot.noT), myRoot.right.noJ);
            myRoot.noT = myRoot.right.hasT;
            myRoot.noJ = myRoot.noT;
        } else if (myRoot.right == null) {
            myRoot.hasT = 1 + Math.min(Math.min(myRoot.left.hasT, myRoot.noT), myRoot.left.noJ);
            myRoot.noT = myRoot.left.hasT;
            myRoot.noJ = myRoot.left.noT;
        } else {
            myRoot.hasT = 1 + Math.min(Math.min(myRoot.left.hasT, myRoot.left.noT), myRoot.left.noJ) + Math.min(Math.min(myRoot.right.hasT, myRoot.right.noT), myRoot.left.noJ);
            myRoot.noT = Math.min(Math.min(myRoot.left.hasT + myRoot.right.noT, myRoot.left.noT + myRoot.right.hasT), myRoot.left.hasT + myRoot.left.noT);
            myRoot.noJ = myRoot.left.noT+myRoot.right.noT;
        }
    }

    private MyTree copy(TreeNode root) {
        if (root == null) {
            return null;
        }
        MyTree myTree = new MyTree();
        myTree.left = copy(root.left);
        myTree.right = copy(root.right);
        return myTree;
    }
}
