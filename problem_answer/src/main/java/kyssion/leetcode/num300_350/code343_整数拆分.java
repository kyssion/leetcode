package kyssion.leetcode.num300_350;

public class code343_整数拆分 {

    /**
     * 数论解法
     * 设n分成k份时乘积最大，则要令d (n/k)^k / dk等于零，或令d k*log(n/k) / dk等于零。求出来k=n/e，所以每份应尽量接近e=2.7，因此尽量凑3
     *
     * @param n
     * @return
     */
    int integerBreak(int n) {
        if(n == 2)
            return 1;
        if(n == 3)
            return 2;
        int a = 1;
        while(n > 4){
            n = n - 3;
            a = a * 3;
        }
        return a * n;
    }

    /**
     * 动态规划解法
     *
     * @param n
     * @return
     */
    public int integerBreak2(int n) {
        // 动态规划
        int[] dp = new int[n + 1];
        dp[2] = 1;
        for(int i = 2; i <= n; i++)
            for(int j = 2; j < i; j++)// 内层的math.max计算的是每一次j取值的最大值，外层的Math.max作用是每一次取出当前j取值的最大值和已经存在的dp[i]哪个更大
                dp[i] = Math.max(dp[i] ,Math.max(j * (i - j), dp[j] * (i - j)));
        return dp[n];
    }
}
