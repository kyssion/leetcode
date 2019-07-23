package kyssion.leetcode.num300_350;

public class code334_递增的三元子序列 {

    public static void main(String[] args) {
        System.out.println(new code334_递增的三元子序列().increasingTriplet(
                new int[]{
                        1, 2, 3, 4, 5, 6
                }
        ));
        System.out.println(new code334_递增的三元子序列().increasingTriplet(
                new int[]{
                        6, 5, 4, 5, 2, 3, 2, 3, 4, 4, 3, 2
                }
        ));
    }

    public boolean increasingTriplet(int[] nums) {
        if (nums.length <= 2) {
            return false;
        }
        int minOne = nums[0] > nums[1] ? nums[1] : nums[0];
        int minTwo = nums[0] < nums[1] ? nums[1] : nums[0];
        for (int a = 2; a < nums.length; a++) {
            if(nums[a]>minTwo){
                return true;
            }

        }
        return true;
    }
}
