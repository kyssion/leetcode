package code_test;


import leetcode.util.TreeNode;

import java.util.ArrayList;
import java.util.List;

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

    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ansList = new ArrayList<>();
        if(nums.length==0){
            return ansList;
        }
        if(nums.length==1){
            ansList.add(nums[0]);
            return ansList;
        }
        int[] ans = new int[2];
        int[] speed = new int[2];
        for (int a=0;a<nums.length;a++){
            if(speed[0]==0){
                ans[0] = nums[a];
                speed[0] = 2;
                continue;
            }
            if(ans[0]!=nums[a]){
                speed[0]--;
            }else{
                speed[0]+=2;
            }
        }
        return ansList;
    }

    public static void main(String[] args) {
        System.out.println(new leetcode().numWays(3,2));
    }

    // p = (k-1)*before + (k-1)* before 的before;
    public int numWays(int n, int k) {
        if (n == 0 || k == 0) {
            return 0;
        }
        if (n == 1) {
            return k;
        }
        if (n == 2) {
            return k * k;
        }
        int pre = k;
        int cur = k * k;
        for (int i = 2; i < n; i++) {
            int next = pre * (k - 1) + cur * (k - 1);
            pre = cur;
            cur = next;
        }
        return cur;
    }
}
