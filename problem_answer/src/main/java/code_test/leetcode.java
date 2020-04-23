package code_test;

import leetcode.util.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class leetcode {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        find(root,1);
        return ans;
    }

    private void find(TreeNode root, int i) {
        if(root==null){
            return;
        }
        find(root.left,i+1);
        find(root.right,i+1);

    }
}
