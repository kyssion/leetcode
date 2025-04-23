package leetcode;

import java.util.Arrays;

public class code2799_统计完全子数组的数目 {
    public static void main(String[] args) {
        System.out.println(new code2799_统计完全子数组的数目().countCompleteSubarrays(new int[]{1,3,1,2,2}));
    }

    public int countCompleteSubarrays(int[] nums) {
        int[] map = new int[2001];
        int diffNum = 0;
        for (int item : nums){
            if (map[item] == 0){
                diffNum++;
                map[item]++;
            }
        }
        map = new int[2001];
        int ans =  0;
        int left = 0;
        int right =0;
        int nowDiffNum = 0;
        while(right < nums.length){
            if(map[nums[right]] == 0){
                nowDiffNum++;
            }
            map[nums[right]]++;
            if(nowDiffNum == diffNum){
                // 收缩left 找到最小值
                while(left<right){
                    if(map[nums[left]]-1 == 0){
                        break;
                    }
                    map[nums[left++]]--;
                }
                ans = ans + left+1;
            }
            right++;
        }
        return ans;
    }
}
