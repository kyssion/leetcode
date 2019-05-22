package kyssion.leetcode.num101_150;

import kyssion.leetcode.util.Node;

public class code116_填充每个节点的下一个右侧节点指针 {

    public Node connect(Node root) {
        if (root == null) {
            return root;
        }
        ans(root);
        return root;
    }

    private void ans(Node root) {
        if (root == null || root.left == null) {
            return;
        }
        ans(root.left);
        ans(root.right);
        createLeftAndRight(root.left, root.right);
    }

    private void createLeftAndRight(Node left, Node right) {
        if (left == null) {
            return;
        }

        left.next = left.next == null ? right : left.next;

        if (left.right != null) {
            if (right.left != null) {
                createLeftAndRight(left.right, right.left);
            } else if (right.right != null) {
                createLeftAndRight(left.right, right.right);
            }
        }

        if (left.left != null) {
            if (right.left != null) {
                createLeftAndRight(left.left, right.left);
            } else if (right.right != null) {
                createLeftAndRight(left.left, right.right);
            }
        }
    }
}
