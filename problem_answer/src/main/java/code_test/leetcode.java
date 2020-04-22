package code_test;

import leetcode.util.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class leetcode {

    public static void main(String[] args) {
        List<String> ans = new leetcode().generateParenthesis(3);
        System.out.println();
    }

    public List<String> generateParenthesis(int n) {
        char[] item = new char[n*2];
        List<String> ans = new ArrayList<>();
        generateParenthesis(n,n,0,item,ans);
        return ans;
    }

    private void generateParenthesis(int left, int right ,int index,char[] item, List<String> ans) {
        if(left==0&&right==0){
            ans.add(new String(item));
            return;
        }
        if(left>0){
            item[index] = '(';
            generateParenthesis(left-1,right,index+1,item,ans);
        }

        if(left<right){
            item[index]= ')';
            generateParenthesis(left,right-1,index+1,item,ans);
        }
    }
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        find(root,0,ans);
        return ans;
    }

    private void find(TreeNode root, int i, List<Integer> ans) {
        if(root==null){
            return;
        }
        if(i>=ans.size()){
            ans.add(root.val);
        }
        find(root.right,i+1,ans);
        find(root.left,i+1,ans);
    }
}
