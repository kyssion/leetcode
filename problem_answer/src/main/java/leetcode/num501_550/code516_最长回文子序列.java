package leetcode.num501_550;

public class code516_最长回文子序列 {
    public int  longestPalindromeSubseq(String s){
        int[][] dp = new int[s.length()][s.length()];
        for(int a=0;a<s.length();a++){
            for(int b=a;b>=0;b--){
                if(a==b){
                    dp[b][a]=1;
                }else{
                    if(s.charAt(a)==s.charAt(b)){
                        if(b+1!=a){
                            dp[b][a] = Math.max(Math.max(dp[b][a-1],dp[b+1][a]),2+dp[b+1][a-1]);
                        }else{
                            dp[b][a] = Math.max(Math.max(dp[b][a-1],dp[b+1][a]),2);
                        }
                    }else{
                        dp[b][a] = Math.max(dp[b][a-1],dp[b+1][a]);
                    }
                }
            }
        }
        return dp[0][s.length()-1];
    }
}
