package data.code2025_10_20;

import java.util.Arrays;

public class code3391_执行操作后不同元素的最大数量 {

    public int maxDistinctElements(int[] nums, int k) {
        Arrays.sort(nums);
        nums[0] = nums[0]-k;
        int ans = 0;
        for(int i=1;i<nums.length;i++) {
            int now = Math.max(nums[i - 1] + 1, nums[i] - k);
            if (now - nums[i]>k){
                ans++;
                now = nums[i] + k;
            }
            nums[i] = now;
        }
        return nums.length-ans;
    }

}
