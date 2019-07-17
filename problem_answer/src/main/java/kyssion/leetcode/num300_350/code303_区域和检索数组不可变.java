package kyssion.leetcode.num300_350;

public class code303_区域和检索数组不可变 {
    class NumArray {
        int[] dp;
        int[] nums;
        public NumArray(int[] nums) {
            dp = new int[nums.length];
            this.nums = nums;
            for (int a=0;a<nums.length;a++){
                dp[a] = a==0?nums[0]:nums[a]+dp[a-1];
            }
        }

        public int sumRange(int i, int j) {
            return dp[j]+dp[i]-nums[i];
        }
    }
}
