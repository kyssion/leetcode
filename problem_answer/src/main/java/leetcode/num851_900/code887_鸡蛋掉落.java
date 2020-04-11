package leetcode.num851_900;

public class code887_鸡蛋掉落 {

    /**
     * dp(K,N)=1+
     * 1≤X≤N
     * min  (max(dp(K−1,X−1),dp(K,N−X)))
     *
     * @param args
     */
    public int superEggDrop(int K, int N) {
        int[] dp = new int[K + 1];
        int ans = 0;    // 操作的次数
        while (dp[K] < N){
            for (int i = K; i > 0; i--) // 从后往前计算
                dp[i] = dp[i] + dp[i-1] + 1;
            ans++;
        }
        return ans;
    }

}
