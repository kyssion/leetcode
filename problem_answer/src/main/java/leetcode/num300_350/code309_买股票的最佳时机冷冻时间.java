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
     *  一开始想到了三种状态买入,卖出, 冷冻
     *  但是实际上是两种状态 ,持有和 不持有
     *
     *  想错了
     *
     * @param prices
     * @return
     */
    public int maxProfit2(int[] prices) {
        if(prices.length==0){
            return 0;
        }
        int[] hold = new int[prices.length];
        int[] noHold= new int[prices.length];
        for(int a=1;a<prices.length;a++){
            hold[a] = prices[a]>prices[a-1]?hold[a-1]+prices[a]-prices[a-1]:
                    Math.max(hold[a-1]-prices[a]+prices[a-1],noHold[a-1]);
            if(prices[a]>prices[a-1]){
                hold[a] = Math.max(hold[a-1]+prices[a]-prices[a-1],noHold[a-1]);
            }else{
                hold[a] = Math.max(hold[a-1]-prices[a-1]+prices[a],noHold[a-1]);
            }

            noHold[a] = Math.max(hold[a-1],noHold[a-1]);
        }
        return Math.max(hold[prices.length-1],noHold[prices.length-1]);
    }
}
