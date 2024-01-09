package leetcode_new;

public class code_2707 {
    public static void main(String[] args) {
        System.out.println(new code_2707().minExtraChar("leetscodeshellosfffworld",new String[]{
                "leet","code","hello","world","osfffwo"
        }));
    }

    public int minExtraChar(String s, String[] dictionary) {
        char[] baseChars = s.toCharArray();
        int[] dp = new int[baseChars.length];
        for (int a=0;a<baseChars.length;a++){
            dp[a] = a==0?1:dp[a-1]+1;
            for (String string : dictionary) {
                if (string.length() - 1 > a) {
                    continue;
                }
                char[] nowChats = string.toCharArray();
                int index = a;
                boolean isFind = true;
                for (int c = nowChats.length - 1; c >= 0 && index >= 0; c--, index--) {
                    if (nowChats[c] != baseChars[index]) {
                        isFind = false;
                        break;
                    }
                }
                if (isFind) {
                    dp[a] = Math.min(dp[a], nowChats.length - 1 == a ? 0 : dp[a - nowChats.length]);
                }
            }
        }
        return dp[baseChars.length-1];
    }
}
