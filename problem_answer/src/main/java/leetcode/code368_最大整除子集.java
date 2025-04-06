package leetcode;

import java.util.*;

public class code368_最大整除子集 {
    public static void main(String[] args) {
        new code368_最大整除子集().largestDivisibleSubset(
                new int[]{
                        1,12,24,3,4,5,36,2,9
                }
        );
    }
    //1 2 3 4 8 6 24
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        int maxIndex = 0;
        int[][] dp = new int[nums.length][2];
        for (int i = 0; i < nums.length; i++) {
            int nowLength = 1;
            int nowBefore = i;
            for(int j=0;j<i;j++){
                if(nums[i]%nums[j]==0 && nowLength<dp[j][1]+1){
                    nowBefore = j;
                    nowLength = dp[j][1]+1;
                }
            }
            dp[i][0] = nowBefore;
            dp[i][1] = nowLength;
            if(dp[maxIndex][1]<nowLength){
                maxIndex = i;
            }
        }
        List<Integer> ansList = new ArrayList<>();
        while(maxIndex!=dp[maxIndex][0]){
            ansList.add(nums[maxIndex]);
            maxIndex=dp[maxIndex][0];
        }
        ansList.add(nums[maxIndex]);
        return ansList;
    }
}
