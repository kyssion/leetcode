package leetcode.num1_50;


import java.util.ArrayList;

/**
 * 给定一个字符串 s，找到 s 中最长的回文子串。你可以假设 s 的最大长度为 1000。
 * <p>
 * 示例 1：
 * <p>
 * 输入: "babad"
 * 输出: "bab"
 * 注意: "aba" 也是一个有效答案。
 * 示例 2：
 * <p>
 * 输入: "cbbd"
 * 输出: "bb"
 */

//TODO malache算法 , 利用了回文串的性质
public class code5_回文子串 {

    public String longestPalindrome(String s) {
        char[] item = s.toCharArray();
        int[] dp = new int[item.length*2+1];
        int index = 0;
        int start = 0, end = item.length-1;
        while(index < end){

        }
        return "";
    }


    public static void main(String[] args) {
        System.out.println(new code5_回文子串().longestPalindrome3("abccbssaassbzo"));
    }

    /**
     * 使用Manacher算法
     *
     * @param s
     * @return
     */
    public String longestPalindrome4(String s) {
        if(s.length()==0){
            return s;
        }
        char[] item = new char[s.length()*2+1];
        int[] dp = new int[item.length];
        //这里必须注意  ,  一定是# 先开始 ,  因为这种情况  a#a#c#a#d 首不处理算法就有问题
        for (int a=0;a<s.length();a++){
            item[a * 2] = '#';
            item[2 * a + 1] = s.charAt(a);
        }
        item[item.length-1] = '#';
        int center = 0;
        for (int a=1;a<item.length;a++){
            int rIndex = dp[center]+center;
            if(a<=rIndex){
                dp[a] =Math.min(dp[center*2-a],rIndex-a);//这里关键
            }else{
                center = a;
                dp[a] = 0;

            }
            while(dp[a]<=a&&a+dp[a]<item.length&&item[a-dp[a]]==item[a+dp[a]]){
                dp[a]++;
            }
            dp[a]--;
            if(a+dp[a]>=rIndex){
                center=a;
            }
        }

        int maxCenter = 0;
        for (int a=0;a<dp.length;a++){
            if(dp[a]>dp[maxCenter]){
                maxCenter=a;
            }
        }
        return new String(item,maxCenter-dp[maxCenter],dp[maxCenter]*2+1).replaceAll("#","");
    }
    /**
     * 我之前的奇葩写法,不知道为啥是对的
     *
     * @param s
     * @return
     */
    public String longestPalindrome2(String s) {
        char[] at = new char[s.length() * 2 + 1];
        int[] length = new int[s.length() * 2 + 1];
        for (int a = 0; a < s.length(); a++) {
            at[a * 2] = '#';
            at[2 * a + 1] = s.charAt(a);
        }
        at[at.length - 1] = '#';
        length[0] = 1;
        int nowIndex = 0;
        int index = 0;
        for (int a = 0; a < at.length; a++) {
            if (nowIndex + length[nowIndex] > a) {
                length[a] = Math.min(nowIndex + length[nowIndex] - a, length[2 * nowIndex - a]);
            } else {
                length[a] = 1;
            }
            while (a - length[a] >= 0 && a + length[a] <= at.length - 1) {
                if (at[a - length[a]] == at[a + length[a]]) {
                    length[a]++;
                    continue;
                }
                break;
            }
            if (a + length[a] > nowIndex + length[nowIndex]) {
                nowIndex = a;
            }
            index = length[index] < length[a] ? a : index;
        }
        return  new String(at,index-length[index]+1,index-length[index]-1).replaceAll("#","");
    }

    /**
     * 从中间向两边遍历查询查找
     *
     * @param s
     * @return
     */
    public String longestPalindrome3(String s) {
        if (s == null || s.length() < 1) return "";
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    private int expandAroundCenter(String s, int left, int right) {
        int L = left, R = right;
        while (L >= 0 && R < s.length() && s.charAt(L) == s.charAt(R)) {
            L--;
            R++;
        }
        return R - L - 1;
    }
}
