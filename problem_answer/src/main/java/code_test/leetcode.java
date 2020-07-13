package code_test;



public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().maxProfit(
                new int[]{
                        6,1,6,4,3,0,2
                }
        ));
    }

    public int maxProfit(int[] prices) {
        if (prices.length == 0) {
            return 0;
        }
        int[] dp = new int[prices.length];
        for (int a = 1; a < prices.length; a++) {
            dp[a] = dp[a-1];
            for (int b = a-1; b >= 0; b--) {
                if(prices[b]<prices[a]){
                    int before = b<2?0:dp[b-2];
                    dp[a] = Math.max(dp[a],before+prices[a]-prices[b]);
                }
            }
        }
        return dp[prices.length-1];
    }
}
