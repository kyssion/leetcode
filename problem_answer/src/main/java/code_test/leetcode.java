package code_test;


import leetcode.util.TreeNode;

public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().maxProfit(
                new int[]{
                        6,1,3,2,4,7
                }
        ));
    }

    public int maxProfit(int[] prices) {
        int max = 0;
        int before = 0;
        boolean isZ = false;
        for (int a = 1; a < prices.length; a++) {
            if (prices[a] >= prices[a - 1]) {
                int up = prices[a]-prices[a-1];
                if (!isZ) {
                    before += prices[a] - prices[a - 1];
                }else {
                    int beforeUp = prices[a-2]-(a>=3?prices[a-3]:prices[a-2]);
                    if(beforeUp<=up){
                        isZ = false;
                        before = before-(Math.max(beforeUp, 0))+up;
                    }
                }
            }else{
                isZ = true;
            }
        }
        return before;
    }
}
