package leetcode;

public class code416_分割等和子集{
    public static void main(String[] args) {
        System.out.println(new code416_分割等和子集().canPartition(new int[]{1,5,11,5}));
    }
    public boolean canPartition(int[] nums) {
        int all = 0;
        for(int item:nums){
            all+=item;
        }
        if (all%2!=0){
            return false;
        }
        int mu = all/2;
        boolean[][] dp = new boolean[mu+1][nums.length];
        for (int a=1;a<=mu;a++){
            for(int b=0;b<nums.length;b++){
                if(b==0){
                    dp[a][b] = a==nums[b];
                    continue;
                }
                if(dp[a][b-1] || nums[b] == a || (a-nums[b]>0 && dp[a-nums[b]][b-1])){
                    dp[a][b] = true;
                }
            }
        }
        return dp[mu][nums.length-1];
    }
}
