package leetcode_new;

public class code_1143_最长公共自序列 {
    public int longestCommonSubsequence(String text1, String text2) {
       int[] ans = new int[text2.length()];
       for (int a=0;a<text1.length();a++){
           int beforeInfo = 0;
           for (int b=0;b<text2.length();b++){
               int newBeforeInfo = ans[b];
               ans[b] = text1.charAt(a) == text2.charAt(b)? beforeInfo+1: Math.max(ans[b],b==0?ans[b]:ans[b-1]);
               beforeInfo = newBeforeInfo;
           }
       }
       return ans[ans.length-1];
    }
    public static void main(String[] args) {
        System.out.println(new code_1143_最长公共自序列().longestCommonSubsequence("ezupkr","ubmrapg"));
    }
}
