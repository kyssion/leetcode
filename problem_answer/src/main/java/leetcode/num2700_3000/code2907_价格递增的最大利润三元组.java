package leetcode.num2700_3000;

public class code2907_价格递增的最大利润三元组 {

    public static void main(String[] args) {
        //
        System.out.println(new code2907_价格递增的最大利润三元组().maxProfit(
                new int[]{5,2,10,5,9},new int[]{50,6,25,1,35}
        ));
    }

    // todo code 2907. 价格递增的最大利润三元组 I
    public int maxProfit(int[] prices, int[] profits) {
        int speed = 1;
        int[] nowProfites = new int[profits.length];
        while(speed<=2){
            for (int a=profits.length-1;a>=0;a--){
                if (nowProfites[a]==-1){
                    continue;
                }
                boolean has = false;
                for (int b=speed;b<a;b++){
                    if (prices[a]>prices[b] && nowProfites[b]!=-1){
                        has = true;
                        nowProfites[a] = Math.max(nowProfites[a],nowProfites[b]==0?profits[a]+profits[b]:nowProfites[b]+profits[a]);
//                        nowProfites[a] = nowProfites[b]==0?profits[a]+profits[b]:nowProfites[b]+profits[a];

                    }
                }
                if (!has){
                    nowProfites[a] = -1;
                }
            }
            speed++;
        }
        int max = -1;
        for (int a=nowProfites.length-1;a>=0;a--){
            max = Math.max(nowProfites[a],max);
        }
        return max;
    }
}
