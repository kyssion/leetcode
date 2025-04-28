package leetcode;

public class code2962_统计最大元素出现至少K次的子数组 {
    public long countSubarrays(int[] nums, int k) {
        long ans = 0;
        int max= getMax(nums);
        int kNum = 0;
        for(int right=0,left=0;right<nums.length;right++){
            if(nums[right]==max){
                kNum++;
            }
            while(left<right && kNum>=k){
                if(nums[left]==max){
                    kNum--;
                }
            }
        }
        return ans;
    }
    public  int getMax(int[] nums){
        int max = nums[0];
        for (int a=1;a<nums.length;a++){
            if(nums[a]>max){
                max = nums[a];
            }
        }
        return max;
    }
}
