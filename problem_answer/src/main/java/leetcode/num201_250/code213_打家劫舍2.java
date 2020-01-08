package leetcode.num201_250;

/**
 * 去掉第一个和最后一个分组dp
 */
public class code213_打家劫舍2 {

    public static void main(String[] args) {
        System.out.println(new code213_打家劫舍2().rob(new int[] {
                5, 5, 1
        }));

        //1 0
        //0 1
    }
    public int rob2(int[] nums) {
        int length = nums.length;
        if (length == 0)
            return 0;
        if (length == 1)
            return nums[0];
        int[] dp1 = new int[length+1];
        int[] dp2 = new int[length+1];
        dp1[0] = 0;
        dp1[1] = nums[0];

        dp2[0] = 0;
        dp2[1] = 0;
        for (int i=2;i<= length;i++){
            dp1[i] = Math.max(dp1[i-1],dp1[i-2] + nums[i-1]);
            dp2[i] = Math.max(dp2[i-1],dp2[i-2] + nums[i-1]);
        }
        return Math.max(dp1[length-1],dp2[length]);
    }
    public int rob(int[] nums) {
        if(nums.length==2){
            return Math.max(nums[0],nums[1]);
        }else if(nums.length==1){
            return nums[0];
        }else if(nums.length==0){
            return 0;
        }else{
            return Math.max(baseRob(nums, 2, nums.length - 2) + nums[0], baseRob(nums, 1, nums.length - 1));
        }
    }

    public int baseRob(int[] nums, int start, int end) {
        int[] borMoney = new int[nums.length];
        int[] noBorMoney = new int[nums.length];
        while (start <= end) {
            //nums no bor money bor
            noBorMoney[start] = Math.max(borMoney[start - 1], noBorMoney[start - 1]);
            borMoney[start] = noBorMoney[start - 1] + nums[start];
            start++;
        }
        return Math.max(borMoney[end], noBorMoney[end]);
    }
}
