package leetcode;

import java.util.HashSet;
import java.util.Set;

public class code2395_和相等的子数组 {


    public boolean findSubarrays(int[] nums) {
        if(nums.length<3){
            return false;
        }
        int findIndex = 2;
        Set<Integer> set = new HashSet<>();
        set.add(nums[0]+nums[1]);
        while(findIndex<nums.length){
            int now = nums[findIndex]+nums[findIndex-1];
            if(set.contains(now)){
                return true;
            }
            set.add(nums[findIndex]+nums[findIndex-1]);
            findIndex++;
        }
        return false;
    }


    // 不要求连续
    public boolean findSubarraysV1(int[] nums) {
        Set<Integer> item = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            for(int j=i+1;j<nums.length;j++){
                if(item.contains(nums[i]+nums[j])){
                    return true;
                }else{
                    item.add(nums[i]+nums[j]);
                }
            }
        }
        return false;
    }

    // 起始和结束都不同

    public boolean findSubarraysV2(int[] nums) {
        if(nums.length<4){
            return false;
        }
        int beforeIndex = 1;
        int findIndex = 3;
        Set<Integer> set = new HashSet<>();
        set.add(nums[0]+nums[1]);
        while(findIndex<nums.length){
            int now = nums[findIndex]+nums[findIndex-1];
            if(set.contains(now)){
                return true;
            }
            findIndex++;
            beforeIndex++;
            set.add(nums[beforeIndex]+nums[beforeIndex-1]);
        }
        return false;
    }
}
