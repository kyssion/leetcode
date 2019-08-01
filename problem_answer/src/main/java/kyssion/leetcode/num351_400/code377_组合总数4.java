package kyssion.leetcode.num351_400;

public class code377_组合总数4 {

    /**
     * 简单完全背包...
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(new code377_组合总数4().combinationSum4(
                new int[]{
                        1, 2, 3
                }, 4
        ));
    }

    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int a = 1; a <= target; a++) {
            int item = 0;
            for (int b = 0; b < nums.length; b++) {
                if (a - nums[b] >= 0) {
                    item += dp[a - nums[b]];
                }
            }
            dp[a] = item;
        }
        return dp[target];
    }
}
