package kyssion.leetcode.num300_350;

public class code309_最佳买卖股票时机含冷冻期 {
    /**
     * x 第几次 y 第几天 z = 1 买入赚的钱 =2 卖出赚得钱 =3 持有
     * dp[x][y][1]=Max(dp[x-1][y][1],MAX(dp[x][y-2][3]-d[y])
     * dp[x][y][2]=Max(dp[x-1][y][2],dp[x][y-1][3]+d[y])
     * dp[x][y][3] = Max(dp[x-1][y][3],dp[x][y-1][3])
     * @param prices
     * @return
     */
    public int maxProfit(int[] prices) {
        return 1;
    }
}
