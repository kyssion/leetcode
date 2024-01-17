package leetcode.num1500_1600;

public class code1599_经营摩天轮的最大利润 {
    public int minOperationsMaxProfit(int[] customers, int boardingCost, int runningCost) {
        int beforeUser = 0; // 剩下的游客
        int maxProfix = 0;// 最大利润
        int beforeProfix = 0;
        for (int a=0;a<customers.length;a++){
            int reNumNow = 1;int userNow = beforeUser+customers[a];
            if(userNow>4){
                reNumNow = (beforeUser+customers[a])/4;
                beforeUser = (beforeUser+customers[a])%4;
                userNow = 4;
            }else{
                beforeUser = 0;
            }
            beforeProfix = userNow * boardingCost - runningCost*reNumNow;
            maxProfix = Math.max(beforeProfix, maxProfix);
        }
        return maxProfix<=0? -1: maxProfix;
    }
}
