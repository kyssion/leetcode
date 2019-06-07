package kyssion.leetcode.num51_100;

import kyssion.leetcode.util.ListNode;
import kyssion.leetcode.util.TreeNode;

import java.util.List;

public class code99_恢复二叉搜索树 {
    int index = 0;

    public void recoverTree(TreeNode root) {
        index = 0;
        TreeNode[] item = new TreeNode[2];
        boolean[] isLeft = new boolean[2];
        ans(root, null, item, isLeft);
        if (index != 2) {
            return;
        }
        if (isLeft[0]) {
            if (isLeft[1]) {
                exchange(new TreeNode[]{item[0].left, item[1].left});
            } else {
                exchange(new TreeNode[]{item[0].left, item[1].right});
            }
        } else {
            if (isLeft[1]) {
                exchange(new TreeNode[]{item[0].right, item[1].left});
            } else {
                exchange(new TreeNode[]{item[0].right, item[1].right});
            }
        }

    }

    private void exchange(TreeNode[] item) {
        TreeNode treeNode = item[0];
        item[0] = item[1];
        item[1] = treeNode;

        treeNode = item[0].left;
        item[0].left = item[1].left;
        item[1].left = treeNode;

        treeNode = item[0].right;
        item[0].right = item[1].right;
        item[1].right = treeNode;
    }

    private void ans(TreeNode root, TreeNode o, TreeNode[] item, boolean[] isLeft) {
        if (root == null) {
            return;
        }
        ans(root.left, root, item, isLeft);
        ans(root.right, root, item, isLeft);
        if (index == 2) {
            return;
        }
        if (!isTrue(root)) {
            item[index] = o;
            index++;
        }
    }


    private boolean isTrue(TreeNode root) {
        if (root == null) {
            return true;
        }
        if (root.right != null && root.right.val < root.val) {
            return false;
        }

        if (root.left != null && root.left.val > root.val) {
            return false;
        }
        return true;
    }
}
