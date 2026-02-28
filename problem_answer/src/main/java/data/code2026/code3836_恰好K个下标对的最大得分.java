package data.code2026;

import java.util.Arrays;

public class code3836_恰好K个下标对的最大得分 {

    public static void main(String[] args) {
//        System.out.println(new code3836_恰好K个下标对的最大得分().maxScore(
//                new int[]{-1,2,-3,-1,15,8,-1,6,13,1,16,-8,0,19,-11,0,16,-3,1,-9,-6,-1,12,-20,1,-9,2,0,17,-4,1,12,3,0,1,3,0,-16,14,1,-10,0,-1,13,-5,1,-4,-20,-1,-6,2,0,-6,-19,-1,-10,12,0,7,10,1,0,-1,1,-20,-1,-1,17,14,1,3,8,-1,7,12,-1,7,-12,-1},
//                new int[]{-1,-11,1,-17,1,6,-1,14,0,14,0,4,-1,20,0,-1,0,4,-1,13,-1,-9,1,-19,0,-10,0,14,0,-9,0,18,-1,-2,0,9,-1,5,1,-16,1,-8,0,-19,0,-2,1,-18,0,10,-1,5,-1,12},
//                27
//        ));
        System.out.println(new code3836_恰好K个下标对的最大得分().maxScoreBase(
                new int[]{-1,2,-3,-1,15,8,-1,6,13,1,16,-8,0,19,-11,0,16,-3,1,-9,-6,-1,12,-20,1,-9,2,0,17,-4,1,12,3,0,1,3,0,-16,14,1,-10,0,-1,13,-5,1,-4,-20,-1,-6,2,0,-6,-19,-1,-10,12,0,7,10,1,0,-1,1,-20,-1,-1,17,14,1,3,8,-1,7,12,-1,7,-12,-1},
                new int[]{-1,-11,1,-17,1,6,-1,14,0,14,0,4,-1,20,0,-1,0,4,-1,13,-1,-9,1,-19,0,-10,0,14,0,-9,0,18,-1,-2,0,9,-1,5,1,-16,1,-8,0,-19,0,-2,1,-18,0,10,-1,5,-1,12},
                27
        ));
//        System.out.println(new code3836_恰好K个下标对的最大得分().maxScore(
//                new int[]{-1,2,-3,-1,15,8,-1,6,13,1,16,-8,0,19,-11,0,16,-3,1,-9,-6,-1,12,-20,1,-9,2,0,17,-4,1,12,3,0,1,3,0,-16,14,1,-10,0,-1,13,-5,1,-4,-20,-1,-6,2,0,-6,-19,-1,-10,12,0,7,10,1,0,-1,1,-20,-1,-1,17,14,1,3,8,-1,7,12,-1,7,-12,-1},
//                new int[]{-1,-11,1,-17,1,6,-1,14,0,14,0,4,-1,20,0,-1,0,4,-1,13,-1,-9,1,-19,0,-10,0,14,0,-9,0,18,-1,-2,0,9,-1,5,1,-16,1,-8,0,-19,0,-2,1,-18,0,10,-1,5,-1,12},
//                27
//        ));
    }



    public long maxScoreBase(int[] nums1, int[] nums2, int K) {
        int n = nums1.length;
        int m = nums2.length;
        long[][][] f = new long[K + 1][n + 1][m + 1];
        for (int k = 1; k <= K; k++) {
            for (long[] row : f[k]) {
                Arrays.fill(row, Long.MIN_VALUE);
            }
        }
        for(int k1 = 1;k1<=K;k1++){
            for(int i=nums1.length-k1;i>=0;i--){
                for(int j=nums2.length-k1;j>=0;j--){
                    f[k1][i][j] =
                            Math.max((long) nums1[i] *nums2[j]+f[k1-1][i+1][j+1],
                                    Math.max(f[k1][i+1][j],f[k1][i][j+1]));
                }
            }
        }
        return f[K][0][0];
    }


    long[][][] dpInfo;
    boolean[][][] dpFind;
    int all = 0;
    public long maxScore(int[] nums1, int[] nums2, int k) {
        dpInfo = new long[nums1.length+1][nums2.length+1][k+1];
        dpFind = new boolean[nums1.length+1][nums2.length+1][k+1];
        long ans =  getAns(0,0,k,nums1,nums2);
        System.out.println(all);
        return ans;
    }

    // 这个以后要注意下，构建数组的时候过程太多了。虽然每次都会命中缓存但是没有直达的。
    private long getAns(int i1, int j1, int k, int[] nums1, int[] nums2) {
        all++;
        int length1 = nums1.length;
        int length2 = nums2.length;
        if(length1-i1<k||length2-j1<k||k==0) return 0;
        if(dpFind[i1][j1][k]){
            return dpInfo[i1][j1][k];
        }
        long ans = Long.MIN_VALUE;
        for(int i=i1;i<nums1.length;i++){
            if(length1-i<k){
                break;
            }
            for(int j=j1;j<nums2.length;j++){
                if(length2-j<k){
                    break;
                }
                long newAns = ((long) nums1[i]) * ((long) nums2[j])+getAns(i+1,j+1,k-1,nums1,nums2);
                ans = Math.max(ans,newAns);
            }
        }
        dpInfo[i1][j1][k] = ans;
        dpFind[i1][j1][k]=true;
        return ans;
    }
    static class Solution {
        int all = 0;
        public long maxScore(int[] nums1, int[] nums2, int k) {
            int n = nums1.length;
            int m = nums2.length;
            long[][][] memo = new long[k + 1][n][m];
            for (long[][] mat : memo) {
                for (long[] row : mat) {
                    Arrays.fill(row, Long.MIN_VALUE);
                }
            }
            long ans =  dfs(k, n - 1, m - 1, nums1, nums2, memo);
            System.out.println(all);
            return ans;
        }

        private long dfs(int k, int i, int j, int[] nums1, int[] nums2, long[][][] memo) {
            all++;
            if (k == 0) { // 选完了
                return 0;
            }
            if (i + 1 < k || j + 1 < k) { // 剩余元素不足 k 个
                return Long.MIN_VALUE; // 下面计算 max 不会取到 MIN_VALUE
            }
            if (memo[k][i][j] != Long.MIN_VALUE) { // 之前计算过
                return memo[k][i][j];
            }

            long res1 = dfs(k, i - 1, j, nums1, nums2, memo); // 不选 nums1[i]
            long res2 = dfs(k, i, j - 1, nums1, nums2, memo); // 不选 nums2[j]
            long res3 = dfs(k - 1, i - 1, j - 1, nums1, nums2, memo) + (long) nums1[i] * nums2[j]; // 选 nums1[i] 和 nums2[j]
            return memo[k][i][j] = Math.max(Math.max(res1, res2), res3); // 记忆化
        }
    }
}
