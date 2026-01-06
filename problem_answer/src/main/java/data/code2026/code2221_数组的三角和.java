package data.code2026;

public class code2221_数组的三角和 {
    public int triangularSum(int[] nums) {
        for(int i =0;i<nums.length;i++){
            for(int j = 0;j<nums.length-i-1;j++){
                nums[j] = (nums[j]+nums[j+1])%10;
            }
        }
        return nums[0];
    }
}
