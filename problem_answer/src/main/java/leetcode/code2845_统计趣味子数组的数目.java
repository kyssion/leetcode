package leetcode;

import java.util.HashMap;
import java.util.List;

public class code2845_统计趣味子数组的数目 {
    public static void main(String[] args) {
        System.out.println(new code2845_统计趣味子数组的数目().countInterestingSubarrays(null, 1, 1));
    }

    // todo 同余定理 (sum[r]−sum[l−1])mod modulo= k 可以转化成 (sum[r]−k+modulo)mod modulo=sum[l−1]mod modulo   (sum[r]−k)mod modulo =sum[l] mod modulo
    //
    public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) {
        long res=0;
        int n=nums.size();
        int[]cnt=new int[Math.min(n+1,modulo)];
        int prefix=0;
        cnt[0]++; // 这个地方很特殊 todo
        for(int i=0;i<n;i++){
            if(nums.get(i)%modulo==k){
                prefix++;
            }
            if(prefix>=k){
                res+=cnt[(prefix-k)%modulo];
            }
            cnt[prefix%modulo]++;
        }
        return res;
    }
}
