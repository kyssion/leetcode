package leetcode.num1400_1500;

public class code1438_绝对差不超过限制的最长连续子数组 {
    public static void main(String[] args) {
//        System.out.println(new code1438_绝对差不超过限制的最长连续子数组().longestSubarray(
//                new int[]{
//                        8,2,4,7
//                },4
//        ));
        System.out.println(new code1438_绝对差不超过限制的最长连续子数组().longestSubarray(
                new int[]{4,2,2,2,4,4,2,2},0
        ));
    }
    public int longestSubarray(int[] nums, int limit) {
        if(nums.length==0){
            return 0;
        }
        if(nums.length==1){
            return 1;
        }
        int[] minSt = new int[nums.length];
        int[] maxSt =new int[nums.length];
        int minL = 0;
        int maxL = 0;
        minSt[minL++] = nums[0];
        maxSt[maxL++] = nums[0];
        int maxLength = 1;
        int bIndex = 0;
        for (int a=0;a<nums.length;a++){
            while(maxL>0&&nums[a]>maxSt[maxL-1]){
                maxL--;
            }
            maxSt[maxL++] = nums[a];
            while(minL>0&&nums[a]<minSt[minL-1]){
                minL--;
            }
            minSt[minL++] = nums[a];
            if(maxSt[0]-minSt[minL-1]>limit){
                if(maxSt)
            }
        }
    }
}
