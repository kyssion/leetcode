package kyssion.leetcode.num300_350;

import java.util.Arrays;

public class code322_零钱兑换 {

    public static void main(String[] args) {
        System.out.println(new code322_零钱兑换().coinChange(
                new int[]{
                        2
                }, 3
        ));
    }

    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int a = 1; a <= amount; a++) {
            int min = Integer.MAX_VALUE;
            for (int b = 0; b < coins.length; b++) {
                if (a - coins[b] >= 0&&dp[a-coins[b]]!=Integer.MAX_VALUE) {
                    min = Math.min(dp[a - coins[b]] + 1, min);
                }
            }
            dp[a] = min;
        }
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }
}
