package leetcode.num401_450;

public class code416_分割等和子集 {

    public static void main(String[] args) {
        System.out.println(new code416_分割等和子集().canPartition(new int[]{
               1,1,1,1
        }));
    }

    // todo 这个dp在反思一下啊, dp这个能正就能负换个角度想就行了

    public boolean canPartition(int[] nums){
        int all = 0;
        for(int item:nums){
            all+=item;
        }
        if (all%2!=0){
            return false;
        }
        int mu = all/2;
        boolean[] dp = new boolean[mu+1];
        for(int a:nums){
            for (int b=mu;b>=0;b--){
                if(b == a){
                    dp[b] = true;
                    continue;
                }
                if(b-a>=0&&dp[b-a]){
                    dp[b] = true;
                }
            }
            if(dp[mu]){
                return true;
            }
        }
        return dp[mu];
    }

    public boolean canPartitionV2(int[] nums) {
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

    public boolean canPartitionV4(int[] nums) {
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
