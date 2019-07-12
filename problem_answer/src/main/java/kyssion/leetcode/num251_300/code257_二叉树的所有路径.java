package kyssion.leetcode.num251_300;

import kyssion.leetcode.util.TreeNode;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class code257_二叉树的所有路径 {

    public static void main(String[] args) {
        List<String> itt = new code257_二叉树的所有路径()
                .binaryTreePaths(TreeNode.create(
                        new int[]{
                                1, 2, 3, -1, 5
                        }
                ));
        System.out.println();
    }

    List<String> diss;
    Deque<Integer> deque;

    public List<String> binaryTreePaths(TreeNode root) {
        diss = new ArrayList<>();
        deque = new LinkedList<>();
        ans(root);
        return diss;
    }

    private void ans(TreeNode root) {
        if (root == null) {
            return;
        }
        deque.addLast(root.val);
        if (root.left == null && root.right == null) {
            StringBuilder st = new StringBuilder();
            List<Integer> list = new ArrayList<>(deque);
            for (int a = 0; a < list.size(); a++) {
                if (a == 0) {
                    st.append(list.get(a));
                } else {
                    st.append("->").append(list.get(a));
                }
            }
            diss.add(st.toString());
            deque.removeLast();
            return;
        }
        ans(root.left);
        ans(root.right);
        deque.removeLast();
    }
}
