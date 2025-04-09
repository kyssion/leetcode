package leetcode;

import leetcode.util.ShowUtil;

public class code2575_找出字符串的可整除数组 {
    public static void main(String[] args) {
        ShowUtil.showArr(new code2575_找出字符串的可整除数组().divisibilityArray("998244353",3));
    }
    public int[] divisibilityArray(String word, int m) {
        int[] ans = new int[word.length()];
        long y  = 0;
        for(int a=0;a<word.length();a++){
            long now = word.charAt(a)-'0'+y*10;
            y = now%m;
            if(y==0){
                ans[a]=1;
            }
        }
        return ans;
    }
}
