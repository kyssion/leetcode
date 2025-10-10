package leetcode;

import java.util.Arrays;

public class code3186_施咒的最大总伤害 {
    public static void main(String[] args) {
//        System.out.println(new code3186_施咒的最大总伤害()
//                .maximumTotalDamage(
//                        new int[]{
//                                7,1,6,6,2,3,4,2,2,3,4,5,56,45,23,23
//                        }));
        System.out.println(new code3186_施咒的最大总伤害()
                .maximumTotalDamage(
                        new int[]{
                                1,2,2,2,3,3
                        }));
    }
    public long maximumTotalDamage(int[] power) {
        if(power.length==0) return 0;
        Arrays.sort(power);
        long[][] ans = new long[power.length+3][2];
        int index = 3;int i = 0;
        while(i<power.length){
            ans[index][0]=power[i];
            int j = i;
            while(j<power.length&&power[j]==power[i]){
                ans[index][1]+=power[j];
                j++;
            }
            if(power[i]-ans[index-1][0]>2){
                ans[index][1] += ans[index-1][1];
            }else if(power[i]-ans[index-2][0]>2){
                ans[index][1] = Math.max(ans[index-1][1],ans[index-2][1]+ans[index][1]);
            }else{
                ans[index][1] = Math.max(ans[index-1][1],ans[index-3][1]+ans[index][1]);
            }
            index++;
            i=j;
        }
        return ans[index-1][1];
    }
    // todo 明天研究下
    public long maximumTotalDamageV2(int[] power) {
        int n = power.length;
        if (n == 0) return 0;
        Arrays.sort(power);
        long[] dp = new long[n + 1];
        int left = 0;
        int i = 0;
        while (i < n) {
            int current = power[i];
            int j = i;
            while (j < n && power[j] == current) j++;
            long sumSame = (long) (j - i) * current;
            while (left < i && power[left] < current - 2) left++;
            dp[j] = Math.max(dp[i], sumSame + dp[left]);
            i = j;
        }
        return dp[n];
    }
}
