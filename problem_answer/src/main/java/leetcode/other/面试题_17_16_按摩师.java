package leetcode.other;

public class 面试题_17_16_按摩师 {

    public static void main(String[] args) {
        System.out.println(new 面试题_17_16_按摩师().massage(
                new int[]{
                        2,1,1,2
                }
        ));
    }

    public int massage(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        if(nums.length==1){
            return nums[0];
        }
        int max = Math.max(nums[0],nums[1]);
        nums[1] = Math.max(nums[0], nums[1]);
        for (int a=2;a<nums.length;a++){
            nums[a] = Math.max(nums[a-2]+nums[a],nums[a-1]);
            max = Math.max(max,nums[a]);
        }
        return max;
    }
}
