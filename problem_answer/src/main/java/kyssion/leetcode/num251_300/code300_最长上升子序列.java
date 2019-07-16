package kyssion.leetcode.num251_300;

public class code300_最长上升子序列 {
    public static void main(String[] args) {
        System.out.println(new code300_最长上升子序列()
                .lengthOfLIS(
                        new int[]{
                                10, 9, 2, 5, 3, 7, 101, 18
                        }
                ));
    }

    /**
     * O(n^2)复杂度
     * @param nums
     * @return
     */
    public int lengthOfLIS(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int[] dp = new int[nums.length];
        dp[0] = 1;
        for (int a = 1; a < nums.length; a++) {
            dp[a]=1;
            for (int b = a; b >= 0; b--) {
                if (nums[b] < nums[a]) {
                    dp[a] = Math.max(dp[b] + 1,dp[a]);
                }
            }

        }
        int max = 0;
        for (int a = 0; a < dp.length; a++) {
            max = Math.max(dp[a], max);
        }
        return max;
    }
}
