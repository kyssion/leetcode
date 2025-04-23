package leetcode;

import java.lang.reflect.Array;
import java.util.Arrays;

public class code2338_统计理想数组的数目 {
    public static void main(String[] args) {
        System.out.println(new code2338_统计理想数组的数目().idealArrays(10000,10000));
    }
    int mod = (int)1e9+7;

    public int idealArrays(int n, int maxValue) {
        int[][] dp2 = new int[2][maxValue+1];
        boolean isZero = true;
        long time = 0;
        Arrays.fill(dp2[0],1);
        for(int a=1;a<n;a++){
            int before = isZero?0:1;
            int now = isZero?1:0;
            for (int b=1;b<=maxValue;b++){
                for (int c=1;c*b<=maxValue;c++){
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
