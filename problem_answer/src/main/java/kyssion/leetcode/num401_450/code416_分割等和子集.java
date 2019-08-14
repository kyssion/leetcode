package kyssion.leetcode.num401_450;

public class code416_分割等和子集 {

    public static void main(String[] args) {
        System.out.println(new code416_分割等和子集().canPartition(new int[]{
                1, 5, 11, 5,7,6,5,4,3,2,2,4,5,6,2,3,4,2,5,6,2,2,3,4,5,2,4,6,8,6,5,4,3,2
        }));
    }

    public boolean canPartition(int[] nums) {
        int all = 0;
        for (int item : nums){
            all+=item;
        }
        if(all%2!=0){
            return false;
        }
        int mu = all/2;
        boolean[] dp = new boolean[mu+1];
        for(int a:nums){
            for (int b=dp.length-1;b>=0;b--){
                if(!dp[b]){
                    dp[b] = b ==a;
                }else{
                    if(b+a<=mu){
                        dp[b+a]=true;
                    }
                }
            }
            if(dp[mu]){
                return true;
            }
        }
        return dp[mu];
    }

    public boolean canPartition2(int[] nums) {
        int sum = 0;
        for(int num : nums){
            sum += num;
        }
        if(sum % 2 != 0)return false;
        return helper(nums, nums.length - 1, sum / 2);
    }
    private boolean helper(int[] nums, int idx, int cap){
        if(cap == 0)return true;
        if(idx < 0 || cap <0 || cap - nums[idx] < 0){
            return false;
        }
        // 先调用取的情况，减少遍历时间，否则会报超时错误
        return helper(nums, idx - 1, cap - nums[idx]) || helper(nums, idx - 1, cap);
    }
}
