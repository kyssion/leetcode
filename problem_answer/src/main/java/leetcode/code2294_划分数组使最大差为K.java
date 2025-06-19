package leetcode;

import java.util.Arrays;

public class code2294_划分数组使最大差为K {
    public int partitionArray(int[] nums, int k) {
        Arrays.sort(nums);
        int ans = 0;
        for(int i=0,min=nums[0],max=nums[0];i<nums.length;i++){
            min=Math.min(min,nums[i]);
            max=Math.max(max,nums[i]);
            if(max-min>k){
                min=max;
                ans++;
            }
        }
        return ans+1;
    }
}
