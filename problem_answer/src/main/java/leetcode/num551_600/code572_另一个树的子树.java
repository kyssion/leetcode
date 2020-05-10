package leetcode.num551_600;

import leetcode.util.TreeNode;

public class code572_另一个树的子树 {
    public boolean isSubtree(TreeNode s, TreeNode t) {
        if(isSame(s,t)){
            return true;
        }else{
            return s != null && (isSubtree(s.left, t) || isSubtree(s.right, t));
        }
    }

    private boolean isSame(TreeNode s, TreeNode t) {
        if(s==null){
            return t==null;
        }
        if(t==null){
            return false;
        }
        if(s.val!=t.val){
            return false;
        }
        return isSame(s.left,t.left)&&isSame(s.right,t.right);
    }
}
