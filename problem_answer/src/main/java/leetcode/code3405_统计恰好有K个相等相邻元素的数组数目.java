package leetcode;

public class code3405_统计恰好有K个相等相邻元素的数组数目 {
    public static void main(String[] args) {
        System.out.println(new code3405_统计恰好有K个相等相邻元素的数组数目().countGoodArrays(
                10,10,0
        ));
    }
    public int countGoodArrays(int n, int m, int k) {
        int mod = (int)Math.pow(10, 9) + 7;
        long[][] dp = new long[k+1][n];
        for (int i=0;i<=k;i++){
            for(int j=0;j<n;j++){
                if(i==0){
                    dp[i][j]=j==0?m:(((m-1)*dp[i][j-1])%mod);
                    continue;
                }
                if (j==0){
                    dp[i][j]=0;
                    continue;
                }
                dp[i][j]=(((m-1)*dp[i][j-1])%mod+dp[i-1][j-1])%mod;
            }
        }
        return (int)dp[k][n-1];
    }
}
