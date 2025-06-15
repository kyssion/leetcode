package leetcode;

public class code2016_增量元素之间的最大差值 {
    public int maximumDifference(int[] nums) {
        int ans = Math.max(nums[1]-nums[0],-1);
        int minBefore = Math.min(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++){
            ans = Math.max(nums[i]-minBefore,ans);
            minBefore = Math.min(nums[i],minBefore);
        }
        return ans==0?-1:ans;
    }
}
