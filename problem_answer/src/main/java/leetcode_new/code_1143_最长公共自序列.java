package leetcode_new;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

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


    // 1444 切披萨的方块数
    public int ways(String[] pizza, int k) {
        if (pizza.length == 0 || pizza[0].length()==0){
            return 0;
        }
        int iLength = pizza.length;
        int jLength = pizza[0].length();
        int[][] dp = new int[iLength][jLength];
        char[][] pizzaChat = new char[iLength][jLength];
        for (int a=0;a<pizza.length;a++){
            pizzaChat[a] = pizza[0].toCharArray();
        }
        return getWay(pizzaChat,k,dp,0, 0,iLength, jLength);
    }
    public int getWay(char[][] pizzaArr , int k , int[][] dp , int iStart , int jStart, int iLength , int jLength){
        return 0;
    }
    public static void main(String[] args) {
        System.out.println(new code_1143_最长公共自序列().longestCommonSubsequence("ezupkr","ubmrapg"));
    }

    public int minimumJumps(int[] forbidden, int a, int b, int x) {

    }
}

