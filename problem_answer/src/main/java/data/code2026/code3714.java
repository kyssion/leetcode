package data.code2026;

import java.util.HashMap;
import java.util.Map;

public class code3714 {
    public static void main(String[] args) {
        System.out.println(new code3714().findMaxLength( new int[]{0,1,1,1,1,1,0,0,0}));
    }
    public int longestBalanced(String s) {
        return Math.max(run(s),run(new StringBuilder(s).reverse().toString()));
    }
    public int run(String s){
        Map<Long,Integer> map = new HashMap<>();
        map.put(0L,-1);
        int maxLength = 0;
        int[] nums = new int[]{0,0,0};
        for(int i=0;i<s.length();i++){
            nums[s.charAt(i)-'a']++;
            long minNum = getTryMinNum(nums);
            long status = getBase(nums);
            if(map.containsKey(minNum)){
                maxLength = Math.max(maxLength,i-map.get(minNum));
            }
            if(!map.containsKey(status)){
                map.put(status,i);
            }
        }
        return maxLength;
    }

    private long getBase(int[] nums){
        int min = Integer.MAX_VALUE;
        for (int num : nums) {
            min = Math.min(min, num);
        }
        long ans = 0;
        for (int num : nums) {
            ans = ans*1000000+num-min;
        }
        return ans;
    }

    private long getTryMinNum(int[] nums) {
        int min = Integer.MAX_VALUE;
        for (int num : nums) {
            if (num == 0) {
                continue;
            }
            min = Math.min(min, num);
        }
        long ans = 0;
        for(int num : nums){
            int p = num;
            if(p != 0){
                p = p-min;
            }
            ans = ans*1000000+p;
        }
        return ans;
    }


    public int findMaxLength(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int o= 0;
        int j = 0;
        int ans = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                o++;
            }else{
                j++;
            }
            if(map.containsKey(o-j)){
                ans = Math.max(ans,i-map.get(o-j));
            }else{
                map.put(o-j,i);
            }
        }
        return ans;
    }
}
