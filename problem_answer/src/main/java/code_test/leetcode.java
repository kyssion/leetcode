package code_test;


import leetcode.util.TreeNode;

public class leetcode {
    int ans = -1;
    boolean findItem =false;
    public int findSucc(TreeNode root, int p) {
        findNext(root,p);
        return ans;
    }

    private void findNext(TreeNode root, int p) {
        if(root==null){
            return;
        }
        findNext(root.left,p);
        if(findItem&&ans==-1){
            ans = root.val;
            return;
        }
        if(root.val==p){
            findItem = true;
        }
        if(ans!=-1){
            return;
        }
        findNext(root.right,p);
    }
}
