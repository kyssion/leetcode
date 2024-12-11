package leetcode.num2700_3000;

import leetcode.num251_300.code280_摆动排序;

public class code2717_半有序数组 {
    public static void main(String[] args) {
        System.out.println(new code2717_半有序数组().semiOrderedPermutation(new int[]{
                2,1,4,3
        }));
    }
    public int semiOrderedPermutation(int[] nums) {
        int leftIndex = 0;
        int rightIndex = 0;
        for (int a=0;a<nums.length;a++) {
            if (nums[a] == 1){
                leftIndex = a;
            }
            if (nums[a]==nums.length){
                rightIndex = a;
            }
        }
        return leftIndex + (nums.length-rightIndex-1)-(rightIndex>leftIndex?0:1);
    }
}
