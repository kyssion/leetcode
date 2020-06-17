package leetcode.num1001_1100;

public class code1014_最佳观光组合 {
    public int maxScoreSightseeingPair(int[] A) {
        int ans = 0;
        for (int a=1;a<A.length;a++){
            ans = Math.max(A[a]+A[0]-a,ans);
            A[0] = Math.max(A[0],A[a]+a+1);
        }
        return ans;
    }
}
