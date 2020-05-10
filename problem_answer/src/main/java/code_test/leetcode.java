package code_test;


import leetcode.util.TreeNode;

public class leetcode {
    public boolean isValidBST(TreeNode root) {
        if(root==null){
            return true;
        }
        return isValidBst(root.left,Integer.MIN_VALUE,root.val)&&isValidBst(root.right,root.val,Integer.MAX_VALUE)&&(root.left==null||root.left.val<root.val)&&
                (root.right==null||root.right.val>root.val);
    }
    public boolean isValidBst(TreeNode root,int min,int max){
        if(root==null){
            return true;
        }
        if(root.val<min|| root.val>max){
            return false;
        }
        return (root.left==null||root.left.val<root.val)&&
                (root.right==null||root.right.val>root.val)&&isValidBst(root.left,min,root.val)&&isValidBst(root.right,root.val,max);
    }
    public int mincostTickets(int[] days, int[] costs) {
        return 0;
    }
}
