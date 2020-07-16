package code_test;


import leetcode.util.TreeNode;

public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().maxProfit(
                new int[]{
                        6,1,3,2,4,7
                }
        ));
        System.out.println(new leetcode().maxProfit(
                new int[]{
                        1,2,3,0,2
                }
        ));

        System.out.println(new leetcode().maxProfit(
                new int[]{
                        6,1,6,4,3,0,2
                }
        ));
    }
    public int maxProfit(int[] prices) {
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
        public int maxProfit2(int[] prices) {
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
