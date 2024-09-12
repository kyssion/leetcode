package leetcode_new;

public class code2555_两个线段获得的最多奖品 {
    public int maximizeWin(int[] prizePositions, int k) {
        if(prizePositions.length==0){
            return 0;
        }
        int[] beforeIndex = new int[prizePositions.length];
        int[] dp = new int[prizePositions.length];
        for (int i = 0, leftIndex=0,beforeNum = 1; i < prizePositions.length; i++) {
            if(prizePositions[i] - prizePositions[leftIndex]<=k){
                beforeNum++;
                beforeIndex[i] = leftIndex;
                dp[i] = beforeNum;
            }else{
                while(prizePositions[i]-prizePositions[leftIndex]>k){
                    leftIndex++;
                    beforeNum--;
                }
            }
        }
        for(int i=1; i<dp.length;i++){
            dp[i] = Math.max(dp[i-1],dp[i]+dp[beforeIndex[i]-1]);
        }
        return dp[prizePositions.length-1];
    }
}
