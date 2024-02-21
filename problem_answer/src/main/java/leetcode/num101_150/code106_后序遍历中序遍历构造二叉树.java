package leetcode.num101_150;

import leetcode.util.TreeNode;

public class code106_后序遍历中序遍历构造二叉树 {

    public static void main(String[] args) {
        TreeNode treeNode = new code106_后序遍历中序遍历构造二叉树().buildTree(
                new int[]{9,3,15,20,7},new int[]{9,15,7,20,3}
        );
        System.out.println();
    }

    private int ps =0;

    /**
     * 中序遍历 inorder = [9,3,15,20,7]
     * 后序遍历 postorder = [9,15,7,20,3]
     * @param inorder
     * @param postorder
     * @return
     */
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        ps = postorder.length-1;
        return ans(postorder,inorder,0,inorder.length-1);
    }

    private TreeNode ans(int[] postorder, int[] inorder, int start, int end) {
        if (ps<0||start<0||start>end){
            return null;
        }
        int index = start;
        for (int a=start;a<=end;a++){
            if(postorder[ps] == inorder[a]){
                index = a;
                break;
            }
        }
        TreeNode treeNode = new TreeNode(postorder[ps]);
        ps--;
        treeNode.right = ans(postorder,inorder,index+1,end);
        treeNode.left = ans(postorder,inorder,start,index-1);
        return treeNode;
    }


    // todo code 2907. 价格递增的最大利润三元组 I
    public int maxProfit(int[] prices, int[] profits) {
        for (int a=profits.length-1;a>=0;a--){
            int profitsNow = profits[a];
            for (int b=0;b<a;b++){
                if (prices[b]<=profits[b]&&profits[b]+prices[a]>profitsNow){
                    profitsNow = profits[b]+prices[a];
                }
            }
        }
        int max = 0;
        for (int a=profits.length-1;a>=0;a--){
            int profitsNow = profits[a];
            for (int b=0;b<a;b++){
                if (prices[b]<=profits[b]&&profits[b]+prices[a]>profitsNow){
                    profitsNow = profits[b]+prices[a];
                }
            }
            max = Math.max(profitsNow,max);
        }
        return max;
    }
}
