package data.code2026;

import com.sun.source.tree.Tree;
import leetcode.util.TreeNode;

public class code1339_分裂二叉树的最大乘积 {
    public static void main(String[] args) {
//        System.out.println(new code1339_分裂二叉树的最大乘积().maxProduct(
//                TreeNode.create(
//                        new int[]{
//                                1,-1,2,-1,-1,3,4,-1,-1,-1,-1,-1,-1,5,6
//                        }
//                )
//        ));
    }
    class Solution {
        private int sum = 0;
        private int best = 0;

        public int maxProduct(TreeNode root) {
            dfs(root);
            dfs2(root);
            return (int)((long)best * (sum - best) % 1000000007);
        }

        private void dfs(TreeNode node) {
            if (node == null) {
                return;
            }
            sum += node.val;
            dfs(node.left);
            dfs(node.right);
        }

        private int dfs2(TreeNode node) {
            if (node == null) {
                return 0;
            }
            int cur = dfs2(node.left) + dfs2(node.right) + node.val;
            if (Math.abs(cur * 2 - sum) < Math.abs(best * 2 - sum)) {
                best = cur;
            }
            return cur;
        }
    }
    // v2 这题错了， 需要使用中值定理纺织溢出
    class SolutionV2 {
        private int sum = 0;
        private int best = 0;

        public int maxProduct(TreeNode root) {
            dfs(root);
            dfs2(root);
            return (int)(best % 1000000007);
        }

        private void dfs(TreeNode node) {
            if (node == null) {
                return;
            }
            sum += node.val;
            dfs(node.left);
            dfs(node.right);
        }

        private int dfs2(TreeNode node) {
            if (node == null) {
                return 0;
            }
            int cur = dfs2(node.left) + dfs2(node.right) + node.val;
//            if (Math.abs(cur * 2 - sum) < Math.abs(best * 2 - sum)) {
//                best = cur;
//            }
            int left = dfs2(node.left);
            int right = dfs2(node.right);
            best = (int)Math.max(best,(((long)left*(sum-left))% 1000000007));
            best = (int)Math.max(best,(((long)right*(sum-right))% 1000000007));
            return cur;
        }
    }
}
