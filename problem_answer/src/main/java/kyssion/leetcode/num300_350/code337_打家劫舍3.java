package kyssion.leetcode.num300_350;

import kyssion.leetcode.util.TreeNode;

public class code337_打家劫舍3 {

    public static void main(String[] args) {
//        TreeNode treeNode= TreeNode.create(
//                new int[]{
//                        3,2,3,-1,3,-1,1,-1,-1,4,3,-1,-1,3,1
//                }
//        );
        TreeNode treeNode2= TreeNode.create(
                new int[]{
                        4,1,-1,2,-1,3
                }
        );
//        System.out.println(new code337_打家劫舍3().rob(treeNode));
        System.out.println(new code337_打家劫舍3().rob(treeNode2));
    }

    public int rob(TreeNode root) {
        int[] res = ans(root);
        return Math.max(res[0], res[1]);
    }

    /**
     * 0 表示包含该节点最大获取值
     * 1 表示不包含盖节点的最大获取值
     *
     * @param node
     * @return
     */
    private int[] ans(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }
        int[] left = ans(node.left);
        int[] right = ans(node.right);
        int[] res = new int[2];
        res[0] = Math.max(left[0],left[1]) + Math.max(right[0],right[1]);
        res[1] = node.val + left[0] + right[0];
        return res;
    }
}
