package leetcode.num1400_1500;

import leetcode.util.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class code1448_统计而茶树中好节点的数据 {

    // 使用队列记录最大值
    public int goodNodes(TreeNode root) {
        Stack<Integer> maxBefore = new Stack<>();
        return getAnsV2(root, Integer.MIN_VALUE);
    }

    // todo 有更加简单的方法， 这里递归的时候堆栈其实已经记录了对应的数据
    private int getAnsV2(TreeNode root , int maxBefore){
        if(root== null){
            return 0;
        }
        int ans = 0;
        if (root.val>=maxBefore){
            ans++;
            maxBefore = root.val;
        }
        return  ans + getAnsV2(root.left, maxBefore)+getAnsV2(root.right, maxBefore);
    }

    private int getAns(TreeNode root, Stack<Integer> maxBefore) {
        if (root==null){
            return 0;
        }
        int ans = 0;
        int maxNow = root.val;
        if (maxBefore.isEmpty()){
            ans =1;
        }else{
            if(maxBefore.peek()>root.val){
                maxNow = maxBefore.peek();
            }else{
                ans = 1;
            }
        }
        maxBefore.push(maxNow);
        ans = ans + getAns(root.left,maxBefore)+getAns(root.right,maxBefore);
        maxBefore.pop();
        return ans;
    }
}
