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
    // 滑动窗口
    // 时间复杂度: O(M * N)
    // 空间复杂度: O(1)
    public int findLength2(int[] A, int[] B) {
        if (A == null || B == null) return 0;
        int m = A.length, n = B.length;
        if (m == 0 || n == 0) return 0;

        int ans = 0;
        for (int i = 0; i < m; i++) {
            int windowSize = Math.min(n, m - i);
            int maxLen = maxLength(A, B, i, 0, windowSize);
            ans = Math.max(maxLen, ans);
        }

        for (int j = 0; j < n; j++) {
            int windowSize = Math.min(m, n - j);
            int maxLen = maxLength(A, B, 0, j, windowSize);
            ans = Math.max(maxLen, ans);
        }

        return ans;
    }

    private int maxLength(int[] A, int[] B, int offsetA, int offsetB, int windowSize) {
        int res = 0, k = 0;
        for (int i = 0; i < windowSize; i++) {
            if (A[i + offsetA] == B[i + offsetB]) k++;
            else k = 0;
            res = Math.max(res, k);
        }

        return res;
    }
}
