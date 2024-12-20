package leetcode.num3000_3050;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class code3138_同位字符串连接的最小长度 {
    public static void main(String[] args) {
        System.out.println(new code3138_同位字符串连接的最小长度().minAnagramLength("xxe"));
    }

    // ?? hash
    public int minAnagramLength(String s){
        char[] ansItem = s.toCharArray();
        int[] base = new int[26];
        for (int i = 1; i <= ansItem.length; i++) {
            base[ansItem[i-1] - 'a']++;
            if (ansItem.length%i!=0){
                continue;
            }
            boolean flag = true;
            for (int j = i; j+i <= ansItem.length;) {
                int end = j+i-1;
                int[] newBase = new int[26];
                while(j<=end){
                    newBase[ansItem[j]-'a']++;
                    j++;
                }
                if (!isSame(base,newBase)){
                    flag = false;
                    break;
                }
            }
            if (flag){
                return i;
            }
        }
        return s.length();
    }

    private boolean isSame(int[] base, int[] newBase) {
        for(int a=0;a<24;a++){
            if(base[a]!=newBase[a]){
                return false;
            }
        }
        return true;
    }


    // 思路都是一个
    public int minAnagramLengthV2(String s) {
        char[] ansItem = s.toCharArray();
        int[][] dp = new int[ansItem.length][26];
        int defaultSpeed = s.length();
        for (int i = 0; i < ansItem.length; i++) {
            if(i!=0){
                System.arraycopy(dp[i - 1], 0, dp[i], 0, 26);
            }
            dp[i][ansItem[i]-'a']++;
        }
        int speed = 0;
        while(speed<s.length()){
            speed++;
            if(s.length()%speed!=0){
                continue;
            }
            int tempIndex = speed-1;
            boolean flag = true;
            for (int a=speed;a+speed<=s.length();a+=speed){
                int endIndex = a+speed-1;
                int startIndex = a-1;
                int[] newDpInfo =getNewArrInfo(dp[startIndex], dp[endIndex]);
                if (isDiff(newDpInfo,dp[tempIndex])){
                    flag = false;
                    break;
                }
            }
            if (flag){
                return speed;
            }
        }
        return defaultSpeed;
    }
    public  boolean isDiff(int[] arr1, int[] arr2){
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]!=arr2[i]){
                return true;
            }
        }
        return false;
    }
    public int[] getNewArrInfo(int[] startDp, int[] endDp) {
        int[] newOne = new int[26];
        for (int i = 0; i < startDp.length; i++) {
            newOne[i]=endDp[i]-startDp[i];
        }
        return newOne;
    }
}
