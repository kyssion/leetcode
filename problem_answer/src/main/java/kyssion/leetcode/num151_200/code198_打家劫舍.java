package kyssion.leetcode.num151_200;

public class code198_打家劫舍 {
    public static void main(String[] args) {
        System.out.println(new code198_打家劫舍().rob(
                new int[]{

                }
        ));
    }
    public int rob(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        if(nums.length==2){
            nums[1] = Math.max(nums[0],nums[1]);
            return nums[1];
        }
        for (int a = 2; a < nums.length; a++) {
            nums[a]  = Math.max(nums[a-1],nums[a-1]+nums[a]);
        }
        return nums[nums.length - 1];
    }
}
