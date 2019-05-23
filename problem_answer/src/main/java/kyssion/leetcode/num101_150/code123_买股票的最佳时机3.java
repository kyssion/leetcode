package kyssion.leetcode.num101_150;

public class code123_买股票的最佳时机3 {
    public int maxProfit(int[] prices) {
        return getMaxProfile(prices, 0, prices.length - 1);
    }

    public static int getMaxProfile(int[] prices, int begain_index, int end_index) {
        int min_price = prices[begain_index];
        int max_profile = Integer.MIN_VALUE;
        for (int i = begain_index; i <= end_index; i++) {
            min_price = Math.min(min_price, prices[i]);
            max_profile = Math.max(max_profile, prices[i] - min_price);
        }
        return max_profile;
    }
}
