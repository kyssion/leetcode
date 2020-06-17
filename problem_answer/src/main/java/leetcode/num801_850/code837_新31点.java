package leetcode.num801_850;

public class code837_新31点 {

    public static void main(String[] args) {
        System.out.println(new code837_新31点().new21Game(21,17,10));
        System.out.println(new code837_新31点().new21Game2(21,17,10));
    }

    /**
     * todo 概率 全概模型 ,  这个需要用条件概率的思维来做 , 用基本的古典概型是做不出来的
     * 概率dp -> 我们其实可以知道一个情况就是当我有 k-1张牌的时候
     */
    public double new21Game(int n, int k, int w) {
        if(k>=n){
            return 0.0;
        }
        double[] dp = new double[w+k+1];
        double ans = 1.0/w;
        // 手上有p张牌的时候 , 下次抽取满足的概率
        for(int a=k;a>=0;a--){
            //todo 这里其实可以进行优化的每次进一个出一个 , 做个优化就行了
            for(int b=1;b<=w;b++){
                int all = a+b;
                dp[a] +=((all>=k&&all<=n)?1.0/w:(dp[all]*ans));
            }
        }
        return dp[0];
    }

    public double new21Game2(int N, int K, int W) {
        if (K == 0) {
            return 1.0;
        }
        double[] dp = new double[K + W];
        for (int i = K; i <= N && i < K + W; i++) {
            dp[i] = 1.0;
        }
        for (int i = K - 1; i >= 0; i--) {
            for (int j = 1; j <= W; j++) {
                dp[i] += dp[i + j] / W;
            }
        }
        return dp[0];
    }
}