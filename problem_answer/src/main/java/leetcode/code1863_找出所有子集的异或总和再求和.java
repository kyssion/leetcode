package leetcode;

import java.util.ArrayList;
import java.util.List;

public class code1863_找出所有子集的异或总和再求和 {
    long speedssss=0;
    public static void main(String[] args) {
        int[] q = new int[30];
        for (int a=0;a<30;a++){
            q[a]=a;
        }
        var itemV1 =  new code1863_找出所有子集的异或总和再求和();
        System.out.println(itemV1.subsetXORSum(q));
        System.out.println(itemV1.speedssss);
        var itemV3 =  new code1863_找出所有子集的异或总和再求和();
        System.out.println(itemV3.subsetXORSumV3(q));
        System.out.println(itemV3.speedssss);
    }


    int ans = 0;
    int n;

    public int subsetXORSumV3(int[] nums) {
        n = nums.length;
        dfs(0, 0, nums);
        return ans;
    }
    // todo 递归求值其实可以这么实现 .
    void dfs(int val, int idx, int[] nums) {
        speedssss++;
        if (idx == n) {
            ans += val;
            return;
        }
        // choose
        dfs(val ^ nums[idx], idx + 1, nums);
        // skip
        dfs(val, idx + 1, nums);
    }

    public int subsetXORSumV2(int[] nums) {
        int or = 0;
        for (int x : nums) {
            or |= x;
        }
        return or << (nums.length - 1);
    }

    public int subsetXORSum(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            ans += nums[i] + findItem(nums[i], nums, i+1);
        }
        return ans;
    }

    private int findItem(int before , int[] nums, int i) {
        speedssss++;
        int ans = 0;
        while(i<nums.length){
            int newBefore = before^nums[i];
            ans += newBefore+findItem(newBefore, nums, i+1);
            i++;
        }
        return ans;
    }
}

class Solution {



}
