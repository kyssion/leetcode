package leetcode.num501_550;

import leetcode.util.TreeNode;
import sun.reflect.generics.tree.Tree;

import java.util.*;

public class code538_二叉树转化为累加树 {
    public TreeNode convertBST(TreeNode root) {
        List<TreeNode> queue = new ArrayList<>();
        add(root,queue);
        Collections.sort(queue, Comparator.comparingInt(i -> i.val));
        for(int a=queue.size()-2;a>=0;a--){
            TreeNode now = queue.get(a);
            TreeNode before = queue.get(a+1);
            now.val = now.val+before.val;
        }
        return root;
    }

    private void add(TreeNode root, List<TreeNode> queue) {
        if(root==null){
            return  ;
        }
        queue.add(root);
        add(root.left,queue);
        add(root.right,queue);
    }

    int sum = 0;
    public TreeNode convertBST2(TreeNode root) {
        if (root != null) {
            convertBST2(root.right);
            sum += root.val;
            root.val = sum;
            convertBST2(root.left);
        }
        return root;
    }
}
