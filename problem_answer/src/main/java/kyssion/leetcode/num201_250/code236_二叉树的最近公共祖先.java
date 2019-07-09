package kyssion.leetcode.num201_250;

import kyssion.leetcode.util.TreeNode;

import java.util.Deque;
import java.util.LinkedList;

public class code236_二叉树的最近公共祖先 {
    Deque<TreeNode> ps;
    Deque<TreeNode> qs;
    boolean findp;
    boolean findq;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        ps = new LinkedList<>();
        qs = new LinkedList<>();
        findp = false;
        findq = false;
        ans(root, p, q);
        TreeNode parent = null;
        while (!ps.isEmpty() && !qs.isEmpty()) {
            if (ps.getFirst() == qs.getFirst()) {
                parent = ps.getFirst();
                ps.removeFirst();
                qs.removeFirst();
            } else {
                break;
            }
        }
        return parent;
    }

    private void ans(TreeNode root, TreeNode p, TreeNode q) {
        if (findp && findq || root == null) {
            return;
        }
        if (!findp) {
            ps.addLast(root);
        }
        if (!findq) {
            qs.addLast(root);
        }
        if (root == p) {
            findp = true;
        }
        if (root == q) {
            findq = true;
        }
        ans(root.left, p, q);
        ans(root.right, p, q);
    }
}
