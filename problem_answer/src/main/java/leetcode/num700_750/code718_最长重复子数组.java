package leetcode.num700_750;

import java.util.HashSet;
import java.util.Set;

public class code718_最长重复子数组 {
    public int findLength(int[] A, int[] B) {
        int maxLength = 0;
        int[][] dp = new int[B.length][A.length];
        for (int a=0;a<A.length;a++){
            for(int b=0;b<B.length;b++){
                if(a==0){
                    dp[b][a] = B[b]==A[a]?1:0;
                }else{
                    if(B[b]==A[a]){
                        dp[b][a] = b==0?1:dp[b-1][a-1]+1;
                    }
                }
                maxLength=Math.max(dp[b][a],maxLength);
            }
        }
        return maxLength;
    }

    /**
     * 有的时候思维可以使用的排除法 ,
     * 这题可以使用dp的方法 , 这种方法的思路是这样的
     * 情况1 使用p1 遍历 p2 跑一下
     * 情况2 使用p2 遍历 p1 跑一下
     * 其余的情况是 p2 p1 的子状态
     * 所以可以这么写代码
     * @param A
     * @param B
     * @return
     */
    public int findLength2(int[] A, int[] B) {
        if(A.length==0||B.length==0){
            return 0;
        }
        int maxLength = 0;

        for(int a=0;a<A.length;a++){
            maxLength = Math.max(maxLength,findMaxLength(A,B,a,0));
        }
        for(int b=0;b<B.length;b++){
            maxLength = Math.max(maxLength,findMaxLength(A,B,0,b));
        }
        return maxLength;
    }

    private int findMaxLength(int[] A, int[] B, int startA, int startB) {
        int maxLength = 0;
        int speed =0;
        while(startA<A.length&&startB<B.length){
            if(A[startA]==B[startB]){
                speed++;
            }else{
                speed=0;
            }
            maxLength = Math.max(maxLength,speed);
            startA++;
            startB++;
        }
        return maxLength;
    }

}
