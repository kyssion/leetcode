package leetcode.num1100_1150;

public class code1143_最长公共子序列 {

    public static void main(String[] args) {
        System.out.println(new code1143_最长公共子序列().longestCommonSubsequence(
                "bsbininm",
                "jmjkbkjkv"
        ));
        System.out.println(new code1143_最长公共子序列().longestCommonSubsequence(
                "abcde",
                "ace"
        ));
        System.out.println(new code1143_最长公共子序列().longestCommonSubsequence(
                "abcba",
                "abcbcba"
        ));
    }

    public int longestCommonSubsequence(String text1, String text2) {
        int[] dp = new int[text2.length()];
        int max = 0;
        for (int a=0;a<text1.length();a++){
            int maxBefore = 0;
            for (int b=0;b<text2.length();b++){
                int next = Math.max(dp[b],maxBefore);
                if(text2.charAt(b)==text1.charAt(a)){
                    dp[b] = maxBefore+1;
                }
                maxBefore = next;
                max = Math.max(max,dp[b]);
            }
        }
        return max;
    }
}
