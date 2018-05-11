package leetcode;

import java.util.HashMap;
import java.util.HashSet;

/**
 * 两数之和
 给定一个整数数组和一个目标值，找出数组中和为目标值的两个数。

 你可以假设每个输入只对应一种答案，且同样的元素不能被重复利用。
 */
public class Code01 {
    public static void main(String[] args) {
        Code01 code01 = new Code01();
        code01.twoSum(new int[]{2,7,11,15},9);
    }
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hashMap = new HashMap<>();
        for(int a=0;a<nums.length;a++){
            hashMap.put(nums[a],a);
        }
        int[] need = new int[2];
        for (int a=0;a<nums.length;a++){
            int end = target-nums[a];
            if (hashMap.get(end)!=null&&hashMap.get(end)>a){
                need[0]=a;
                need[1]=hashMap.get(end);
                return need;
            }
        }
        return need;
    }
}
