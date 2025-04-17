package leetcode;

import java.util.HashMap;
import java.util.Map;

public class code2364_统计坏数对的数目 {
    public static void main(String[] args) {
        System.out.println(new code2364_统计坏数对的数目().countBadPairs(new int[]{4,1,3,3}));
        System.out.println(new code2364_统计坏数对的数目().countBadPairs(new int[]{4,1,3,5633,1,1,1,52,1,1,6,14,7,82,9,10,12,1,21,1211,1,6,1,7,88,9,10,22,2,49,91,762,1,71,8,9,6043,2,1,1,4,1,1,6,15,7,8,9,10,1,1,412,2,1,6,1,7,8,9,10,1,1,1,21,6,1,7,8,9,10,1,1,212,2,2,22,1,88,2,2,1,2,2,1,1,1,4,1,1,3}));

    }
    public long countBadPairs(int[] nums) {
        Map<Integer ,Integer> num = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int a = num.getOrDefault(i-nums[i],0);
            num.put(i-nums[i], a+1);
        }
        long ans = (long)nums.length* (long)(nums.length - 1) / 2;
        for (Integer value : num.values()) {
            ans -= (long)value * (long)(value - 1) / 2;
        }
        return ans;
    }
    public  long countBadPairsV2(int[] nums){
            long ans=0;
            int n=nums.length;
            HashMap<Integer,Integer> cnt=new HashMap<>(n<<1);

            for(int i=0;i<n;i++){
                int c=i-nums[i];
                ans += i-(cnt.merge(c, 1, Integer::sum) - 1);
            }
            return ans;
    }
}
