package leetcode.num1001_1100;

public class code1014_最佳观光组合 {
    class Solution {
        public int maxScoreSightseeingPair(int[] A) {
            int maxBefore = A[0];
            int ans = 0;
            for (int a=1;a<A.length;a++){
                ans = Math.max(A[a]+maxBefore-a,ans);
                maxBefore = Math.max(maxBefore,A[a]+a);
            }
            return ans;
        }
    }
    public int maxScoreSightseeingPair(int[] A) {
        int ans = 0;
        for (int a=1;a<A.length;a++){
            ans = Math.max(A[a]+A[0]-a,ans);
            A[0] = Math.max(A[0],A[a]+a);
        }
        return ans;
    }
}
