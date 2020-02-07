package leetcode.num451_500;

import java.util.HashMap;

public class code454_四数相加2 {
    class Solution {
        public int fourSumCount(int[] A, int[] B, int[] C, int[] D) {
            HashMap<Integer,Integer> mapAB = new HashMap<>(A.length*B.length);
            int temp = 0,ans = 0;
            for (int i = 0; i < A.length; i++) {
                for (int j = 0; j < B.length; j++) {
                    temp = A[i]+B[j];
                    mapAB.merge(temp,1, Integer::sum);
                }
            }
            for (int i = 0; i < C.length; i++) {
                for (int j = 0; j < D.length; j++) {
                    temp = -(C[i]+D[j]);
                    if(mapAB.containsKey(temp))ans+=mapAB.get(temp);
                }
            }
            return ans;
        }
    }
}
