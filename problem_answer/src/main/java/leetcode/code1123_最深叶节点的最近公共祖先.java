package leetcode;

import leetcode.util.TreeNode;

public class code1123_最深叶节点的最近公共祖先 {

    public static void main(String[] args) {
        TreeNode root = TreeNode.create(new int[]{3,5,1,6,2,0,8,-1,-1,7,4});
        System.out.println(new code1123_最深叶节点的最近公共祖先().lcaDeepestLeaves(root));
    }

    // todo 深度搜索不一定需要两个擦书
    class Ans {
        public int deep;
        public TreeNode r;
    }

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        if(root == null){
            return null;
        }
        return findDeepstleaves(root,1).r;
    }


    public Ans findDeepstleaves(TreeNode root, int beforeDeep){
        if(root == null){
            return null;
        }
        Ans ansLeft = findDeepstleaves(root.left,beforeDeep+1);
        Ans ansRight = findDeepstleaves(root.right,beforeDeep+1);
        if(ansLeft == null || ansRight == null){
            if(ansLeft != null){
                return ansLeft;
            }
            if(ansRight != null){
                return ansRight;
            }
            Ans ans = new Ans();
            ans.deep =beforeDeep;
            ans.r = root;
            return ans;
        } else if(ansLeft.deep>ansRight.deep){
            return ansLeft;
        }else if(ansLeft.deep<ansRight.deep){
            return ansRight;
        }else{
            Ans ans = new Ans();
            ans.deep = ansLeft.deep;
            ans.r = root;
            return ans;
        }
    }
}
