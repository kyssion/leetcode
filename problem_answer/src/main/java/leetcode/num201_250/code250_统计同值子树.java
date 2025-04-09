package leetcode.num201_250;

import leetcode.util.TreeNode;

import java.util.HashSet;
import java.util.Set;

public class code250_统计同值子树 {

    public static void main(String[] args) {
        System.out.println(new code250_统计同值子树().countUnivalSubtrees(TreeNode.create(new int[]{5,1,5,5,5,-1,5})));
    }

    int ans = 0;
    public int countUnivalSubtrees(TreeNode root) {
        ans = 0;
        GetAns(root);
        return ans;
    }

    private boolean GetAns(TreeNode root) {
        if(root==null){
            return true;
        }
        boolean left = GetAns(root.left);
        boolean right = GetAns(root.right);
        if (left && right && (root.left == null || root.left.val == root.val )&& (root.right == null || root.right.val == root.val)) {
            ans++;
            return true;
        }
        return false;
    }


}
