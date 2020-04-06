package test;

public class TestItem {
    public int minDistance(String word1, String word2) {
        int[][] dp =new int[word1.length()+1][word2.length()+1];
        for(int a=0;a<dp[0].length;a++){
            if(a<=word2.length()){
                dp[0][a] = a;
            }else{
                dp[0][a] = word2.length();
            }
        }
        for (int a=1;a<word1.length();a++){
            for (int b=1;b<word2.length();b++){
                dp[a][b]  = Math.max(a,b);
                //增加
                dp[a][b]  = Math.min(dp[a][b-1]+1,dp[a][b]);
                //删除
                dp[a][b] = Math.min(dp[a-1][b]+1,dp[a][b]);
                //替换
                dp[a][b] = Math.min(dp[a-1][b-1]+(word1.charAt(a)==word2.charAt(b)?0:1),dp[a][b]);
            }
        }
        return dp[word1.length()][word2.length()];
    }
}
