package leetcode.num401_450;

import java.util.*;

public class code446_等差数列划分2_子序列 {

    public static void main(String[] args) {
        System.out.println(new code446_等差数列划分2_子序列().numberOfArithmeticSlices(
                new int[]{0,2000000000,-294967296}
        ));
    }

    public int numberOfArithmeticSlices(int[] A) {
        if(A.length<=2){
            return 0;
        }
        Map<Long,Integer>[] dp = new HashMap[A.length];
        dp[0] = new HashMap<>();
        dp[1] = new HashMap<>();
        dp[1].put((long)A[1]-(long)A[0],1);
        int all = 0;
        for (int a=2;a<A.length;a++){
            dp[a] = new HashMap<>();
            for (int b=0;b<a;b++){
                long key = (long)A[a]-(long)A[b];
                Map<Long,Integer> itemMap = dp[b];
                int add = itemMap.getOrDefault(key,0);
                dp[a].put(key,dp[a].getOrDefault(key,0)+add);
                all+=add;
                dp[a].put(key,dp[a].getOrDefault(key,0)+1);
            }
        }
        return all;
    }
}
