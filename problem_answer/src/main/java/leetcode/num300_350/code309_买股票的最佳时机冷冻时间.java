package leetcode.num300_350;

//TODO
public class code309_买股票的最佳时机冷冻时间 {

    public static void main(String[] args) {
        System.out.println(new code309_买股票的最佳时机冷冻时间().maxProfit2(
                new int[]{
                        2, 3, 4, 5, 2, 2, 1, 2
                }
        ));
    }

    /**
     * 动态规划有点慢
     *
     * @param prices
     * @return
     */
    public int maxProfit(int[] prices) {
        int[] ans = new int[prices.length];
        int allMax = 0;
        for (int a = 1; a < prices.length; a++) {
            for (int b = 0; b < a; b++) {
                int before = b < 2 ? 0 : ans[b - 2];
                ans[a] = Math.max(prices[a] - prices[b] + before, ans[a]);
            }
            ans[a] = Math.max(allMax, ans[a]);
            allMax = Math.max(allMax, ans[a]);
        }
        return allMax;
    }

    public int maxProfit3(int[] prices) {
        if(prices.length==0){
            return 0;
        }
        int[] dp = new int[prices.length];
        for (int a = 1; a < prices.length; a++) {
            dp[a] = dp[a - 1];
            for (int b = a - 1; b >= 0; b--) {
                int before = b < 2 ? 0 : dp[b - 2];
                dp[a] = Math.max(dp[a], before + prices[a] - prices[b]);
            }
        }
        return dp[prices.length - 1];
    }

    /**
     * 贪心算法
     *
     * @param prices
     * @return
     */
    public int maxProfit2(int[] prices) {
        if (prices == null || prices.length < 2) return 0;
        int[] hold = new int[prices.length];
        int[] notHold = new int[prices.length];
        // 首先将前两个处理
        hold[0] = -prices[0];
        notHold[0] = 0;
        hold[1] = Math.max(hold[0], -prices[1]);
        notHold[1] = Math.max(notHold[0], hold[0] + prices[1]);

        for (int i = 2; i < prices.length; i++) {
            // hold[i-1] 之前买入未卖出，
            // notHold[i-2]-prices[i]：今天买入,今天买入意味着昨天是冷冻期，前天已经卖出，
            hold[i] = Math.max(hold[i - 1], notHold[i - 2] - prices[i]);
            // notHold[i-1] 之前未买入
            // hold[i-1] +prices[i] 今天卖出， 就用前一天持有时的利润+上今天价格
            notHold[i] = Math.max(notHold[i - 1], hold[i - 1] + prices[i]);
        }
        //其实最后只需要返回notHold[n]，因为如果最后一天仍然持有，就亏了，因为卖不出去了
        int n = prices.length - 1;
        return Math.max(hold[n], notHold[n]);
    }
}
