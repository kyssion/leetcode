package leetcode;

import java.sql.Struct;

public class code1922_统计好数字的数目 {
    public static void main(String[] args) {
        System.out.println(new code1922_统计好数字的数目().countGoodNumbers(5));
    }
    // 思路一样我打了一个表
    public int countGoodNumbers(long n) {
        return (int) (pow(5, (n + 1) / 2) * pow(4, n / 2) % MOD);
    }

    private long pow(long x, long n) {
        // 比如你要算13次幂 13 -> 1101 8 + 4 + 1 = 13次幂
        long res = 1;
        while (n > 0) {
            if ((n & 1) > 0) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
            n >>= 1;
        }
        return res;
    }
    long MOD = 1000000007;

    public int countGoodNumbersV3(long n) {
       long[] dp = new long[101];
       dp[1] = 4*5;
       for (int a=2;a<=100;a++){
           dp[a] = (dp[a-1]%MOD)*(dp[a-1]%MOD);
       }
       long[] maxNum = new long[63];
        maxNum[0] = 1;
        for (int a=1;a<=62;a++){
            maxNum[a] = maxNum[a-1]*2;
        }
        long ans = 1;
        int index = 62;
        while(n>1){
            while(n<maxNum[index]){
                index--;
            }
            ans = ans*(dp[index]%MOD)%MOD;
            n = n-maxNum[index];
        }
        if (n==0){
            return (int) (ans);
        }
        return (int) ((ans*5)%MOD);
    }

    public int countGoodNumbersV2(long n) {
        // 1 3 5 7
        // 0 2 4 6 8
        if(n%2==0){
            return getAns(n,true);
        }
        return 4*getAns(n-1,true)%1000000007;

    }

    private int getAns(long n, boolean def) {
        if(n==1){
            return def?5:4;
        }
        long right = n-n/2;
        if(right%2==0){
            return getAns(n/2, def)%1000000007*getAns(n/2, def)%1000000007;
        }
        return getAns(n/2, def)%1000000007*getAns(n/2, !def)%1000000007;
    }
}
