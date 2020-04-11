package leetcode.num251_300;

public class code256_粉刷房子 {
    public int minCost(int[][] costs) {
        int[] dp = new int[3];
        for(int a=0;a<3;a++){
            for (int b=0;b<3;b++){
                if(a==0){
                    dp[b] = costs[a][b];
                }else{
                    if(b==0){

                    }
                }
            }
        }

        int max = 0;
        for (int a=0;a<3;a++){
            max = Math.max(dp[a],max);
        }
        return max;
    }
}
