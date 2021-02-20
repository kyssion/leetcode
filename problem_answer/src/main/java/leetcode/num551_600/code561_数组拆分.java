package leetcode.num551_600;

import java.util.Arrays;

public class code561_数组拆分 {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int all = 0;
        for(int a=0;a<nums.length;a+=2){
            all+=nums[a];
        }
        return all;
    }
}
