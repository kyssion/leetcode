package leetcode.num951_1000;

import java.util.Arrays;

/**
 * 背包问题 , 动态规划
 */
public class code983_最低票价 {

    public static void main(String[] args) {
        System.out.println(new code983_最低票价().mincostTickets(
                new int[] {
                        1,4,6,7,8,20
                }, new int[] {
                        15,7,2
                }
        ));
    }

    /**
     * 背包问题 , 动态规划写法1
     * @param days
     * @param costs
     * @return
     */
    public int mincostTickets(int[] days, int[] costs) {
        int[] dp = new int[366];
        int[] speed = new int[]{
                1,7,30
        };
        for(int a=0;a<days.length;a++){
            if(a>0){
                Arrays.fill(dp,days[a-1],days[a],dp[days[a-1]]);
            }
            for(int b=0;b<3;b++){
                int beforeDay = Math.max(days[a] - speed[b], 0);
                dp[days[a]] = dp[days[a]]!=0?Math.min(dp[days[a]],dp[beforeDay]+costs[b]):dp[beforeDay]+costs[b];
            }
        }
        return dp[days[days.length-1]];
    }
}
