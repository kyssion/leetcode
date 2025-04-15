package leetcode;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class code3272_统计好整数的数目 {

    public static void main(String[] args) {
        System.out.println(new code3272_统计好整数的数目().countGoodIntegers(2,4));// 1102
    }
    public long v2(int n, int k){
        Set<String> dict = new HashSet<>();
        int base = (int) Math.pow(10, (n - 1) / 2);
        int skip = n & 1;
        /* 枚举 n 个数位的回文数 */
        for (int i = base; i < base * 10; i++) {
            String s = Integer.toString(i);
            s += new StringBuilder(s).reverse().substring(skip);
            long palindromicInteger = Long.parseLong(s);
            /* 如果当前回文数是 k 回文数 */
            if (palindromicInteger % k == 0) {
                char[] chars = s.toCharArray();
                Arrays.sort(chars);
                dict.add(new String(chars));
            }
        }

        long[] factorial = new long[n + 1];
        factorial[0] = 1;
        for (int i = 1; i <= n; i++) {
            factorial[i] = factorial[i - 1] * i;
        }
        long ans = 0;
        for (String s : dict) {
            int[] cnt = new int[10];
            for (char c : s.toCharArray()) {
                cnt[c - '0']++;
            }
            /* 计算排列组合 */
            long tot = (n - cnt[0]) * factorial[n - 1];
            for (int x : cnt) {
                tot /= factorial[x];
            }
            ans += tot;
        }

        return ans;
    }

    long ans = 0;
    public long countGoodIntegers(int n, int k) {
        int length = n/2;
        boolean isD = n%2==0;
        Set<Long> isUsed = new HashSet<>();
        long item = (long) Math.pow(10,length);
        int[] nums = new int[10];
        long ans = 0;
        long ni = getJ(n);
        for(long i =item/10;i<item-1;i++){
            if(item % k ==0){
                Arrays.fill(nums,0);
                long newNum = rebuildArray(nums,i);
                if(isUsed.contains(newNum)){
                    continue;
                }
                isUsed.add(newNum);
                ans = ans + getAns(nums,length,isD,ni);
            }
        }
        return ans;
    }

    private long getJ(int n) {
        long ans = 1;
        while(n>0){
            ans = ans * n;
            n--;
        }
        return ans;
    }

    private long getAns(int[] nums, int length, boolean isD,long ni) {
        long item = 1;
        for(int a=1;a<nums.length;a++){
            item  = item * getJ(nums[a]*2);
        }
        if(!isD){
            return ni/item;
        }
        return ni/item;

    }

    private long rebuildArray(int[] nums, long i) {
        while(i>0){
            nums[(int) (i%10)]++;
            i=i/10;
        }
        long ans = 0;
        for (int a=1;a<nums.length;a++){
            if(nums[a]!=0){
                for(int j=nums[a];j>=0;j--){
                    ans = ans*10+a;
                }
            }
        }
        return ans;
    }
}
