package leetcode;

import java.util.Arrays;

public class code2966_划分数组并满足最大差限制 {
    public int[][] divideArray(int[] nums, int k) {
        if(nums.length<3){
            return new int[][]{};
        }
        Arrays.sort(nums);
        int arrNums = nums.length/3;
        for(int i=2; i<nums.length; i+=3){
            if(nums[i]-nums[i-2]>k){
                return new int[][]{};
            }
        }
        int[][] ans = new int[arrNums][3];
        for(int i=0,j=0; i<arrNums; i++,j+=3){
            ans[i]=Arrays.copyOfRange(nums,j,j+3);
        }
        return ans;
    }

    // 这样更快一点
    public int[][] divideArray2(int[] nums, int k) {
        Arrays.sort(nums);
        int len = nums.length;
        int[][] res = new int[len / 3][];
        for(int i = 0; i < nums.length; i += 3) {
            if(nums[i+2] - nums[i] > k) return new int[][]{};
            res[i/3] = new int[]{nums[i],nums[i+1],nums[i+2]};
        }
        return res;
    }
}
