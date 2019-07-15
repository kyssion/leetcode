package kyssion.leetcode.num251_300;

public class code283_移动0 {
    public void moveZeroes(int[] nums) {
        for (int a = 0, zeroIndex = 0; a < nums.length; a++, zeroIndex++) {
            if (nums[a] != 0) {
                int i = nums[a];
                nums[a] = nums[zeroIndex];
                nums[zeroIndex] = i;
            } else {
                zeroIndex--;
            }
        }
    }
}
