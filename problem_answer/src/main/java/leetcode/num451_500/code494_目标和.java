package leetcode.num451_500;

public class code494_目标和 {

    public int findTargetSumWays(int[] nums, int S) {
        int[] z = new int[1001];
        int[] f = new int[1001];

        return S>=0?z[S]:f[S];
    }
}
