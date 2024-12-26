package leetcode.num3050_3100;

public class code3083_字符串及其反转中是否存在同一子字符串 {
    public boolean isSubstringPresent(String s) {
        if(s.length() <=1) return false;
        int[][] dp = new int[26][26];
        for(int i = 0; i < s.length()-1; i++){
            dp[s.charAt(i)-'a'][s.charAt(i+1)-'a'] = 1;
            if (i>0&& dp[s.charAt(i)-'a'][s.charAt(i-1)-'a'] == 1){
                return true;
            }
        }
        return dp[s.charAt(s.length()-1)-'a'][s.charAt(s.length()-2)-'a'] == 1;
    }
    // 位运算1为数组优化map
    public boolean isSubstringPresentV2(String s) {
        int[] h = new int[26];
        for(int i = 0; i < s.length() - 1; i++){
            int x = s.charAt(i) - 'a';
            int y = s.charAt(i+1) - 'a';
            h[x] |= 1 << y;
            if((h[y] >> x & 1) != 0){
                return true;
            }
        }
        return false;
    }
}
