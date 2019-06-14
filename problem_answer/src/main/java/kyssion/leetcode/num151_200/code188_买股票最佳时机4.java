package kyssion.leetcode.num151_200;

public class code188_买股票最佳时机4 {

    public static void main(String[] args) {
        System.out.println(new code188_买股票最佳时机4().maxProfit(
                5, new int[]{
                        3, 2, 6, 5, 0, 3
                }
        ));
    }

    public int maxProfit(int k, int[] prices) {
        if (prices.length == 0) {
            return 0;
        }
        int n = prices.length;
        int[][] g = new int[n][k+1];
        int[][] l = new int[n][k+1];
        for (int i = 1; i < prices.length; ++i) {
            int diff = prices[i] - prices[i - 1];
            for (int j = 1; j <= k; ++j) {
                l[i][j] = Math.max(g[i - 1][j - 1] +
                        Math.max(diff, 0), l[i - 1][j] + diff);
                g[i][j] = Math.max(l[i][j], g[i - 1][j]);
            }
        }
        return g[n - 1][k];
    }
}
