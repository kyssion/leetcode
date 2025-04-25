package leetcode;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// 素数筛
public class code2338_统计理想数组的数目 {
    public static void main(String[] args) {
        System.out.println(new code2338_统计理想数组的数目().idealArrays(9999,9999));
    }
    Map<Integer, Map<Integer, Integer>> dp;
    public int idealArrays(int n, int maxValue) {
        int ans =0;
        dp = new HashMap<>();
        for(int a=maxValue;a>=1;a--){
            ans = ans + getAns(n-1,a)%mod;
        }
        return ans;
    }
    public  int getAns(int n , int num){
        if (n==1){
            return 1;
        }
        var ansMap = dp.get(n);
        if (ansMap == null){
            ansMap = new HashMap<>();
        }
        var ansValue = ansMap.get(num);
        if(ansValue != null){
            return ansValue;
        }
        int ans = 0;

        for (int a=num;a>=1;a--){
            if(num%a==0){
                ans = ans + getAns(n-1,a)%mod;
            }
        }
        ansMap.put(num, ans);
        dp.put(n, ansMap);
        return ans;
    }

    int mod = (int)1e9+7;
    public int idealArraysNo(int n, int maxValue) {
        int[][] dp2 = new int[2][maxValue+1];
        boolean isZero = true;
        long time = 0;
        Arrays.fill(dp2[0],1);
        for(int a=1;a<n;a++){
            int before = isZero?0:1;
            int now = isZero?1:0;
            for (int b=1;b<=maxValue;b++){
                for (int c=0;c*b<=maxValue;c++){
                    time ++;
                    dp2[now][c*b] =  (dp2[now][c*b]+ dp2[before][b]%mod)%mod;
                }
            }
            Arrays.fill(dp2[before],0);
            isZero = !isZero;
        }
        System.out.println("time: "+time);
        int ans = 0;
        int index = isZero?0:1;
        for (int a=1;a<=maxValue;a++){
            ans =(ans + dp2[index][a]%mod)%mod;
        }
        return ans;
    }
}
