package kyssion.leetcode.num201_250;

public class code209_最长最小子数组 {

    public static void main(String[] args) {
        System.out.println(new code209_最长最小子数组().minSubArrayLen(
                7, new int[]{
                        2, 3, 1, 2, 4, 3
                }
        ));
    }

    public int minSubArrayLen(int s, int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int start = 0;
        int end = 1;
        int all = nums[0];
        int time = Integer.MAX_VALUE;
        while (end < nums.length) {

        }
        return 0;
    }
}
