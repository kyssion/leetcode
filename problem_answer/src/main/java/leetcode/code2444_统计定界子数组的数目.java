package leetcode;

public class code2444_统计定界子数组的数目 {
    public static void main(String[] args) {
        System.out.println(new code2444_统计定界子数组的数目().countSubarrays(
                new int[]{1,1,1,1},1,1
        ));
    }
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long ans = 0;
        int minKIndex = -1;
        int maxKIndex = -1;
        int left = 0;
        int right =0;
        while(right<nums.length){
            if(nums[right]<minK||nums[right]>maxK){
                right++;
                left = right;
                minKIndex = -1;
                maxKIndex = -1;
                continue;
            }
            if(nums[right]==minK ){
               minKIndex = Math.max(minKIndex,right);
            }
            if (nums[right] == maxK){
                maxKIndex = Math.max(right,maxKIndex);
            }
            if(maxKIndex!= -1 && minKIndex!= -1){
                ans += Math.min(maxKIndex,minKIndex) - left + 1;
            }
            right++;
        }
        return ans;
    }
}
