package leetcode;

import java.util.Arrays;

public class code2338_统计离线数组的数目 {
    public int idealArrays(int n, int maxValue) {
        int[][] dp = new int[n][maxValue+1];
        Arrays.fill(dp[0],1);
        for(int a=0;a<n-1;a++){
            Arrays.fill(dp[a+1],1);
            for (int b=1;b<=maxValue;b++){

            }
        }
        return 0;
    }
}
