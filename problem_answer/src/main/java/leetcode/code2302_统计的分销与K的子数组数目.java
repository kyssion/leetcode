package leetcode;

public class code2302_统计的分销与K的子数组数目 {
    public static void main(String[] args) {
        System.out.println(new code2302_统计的分销与K的子数组数目().countSubarrays(
                new int[]{2,1,4,3,5}, 10
        ));
//        System.out.println(new code2302_统计的分销与K的子数组数目().countSubarrays(
//                new int[]{1,1,1}, 5
//        ));
    }
    public long countSubarrays(int[] nums, long k) {
        long ans = 0;
        int left = 0;
        int right = 0;
        long beforeAll =0; // 从left到right的值
        while(right<nums.length){
            int sp = right-left+1;
            long now = (long) (beforeAll + nums[right]) *sp;
            if(now>=k){
                while(left<=right&&now>=k){
                    beforeAll = beforeAll - nums[left];
                    now = (long) (beforeAll + nums[right]) *(sp-1);
                    left++;
                    sp--;
                }
                if(left>right){
                    right = left;
                    beforeAll = 0;
                    continue;
                }
            }
            beforeAll = beforeAll + nums[right];
            ans =ans+ (right-left+1);
            right++;
        }
        return ans;
    }
}
