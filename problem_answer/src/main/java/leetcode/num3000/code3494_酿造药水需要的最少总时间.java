package leetcode.num3000;

public class code3494_酿造药水需要的最少总时间 {
    public static void main(String[] args) {
        System.out.println(new code3494_酿造药水需要的最少总时间().minTime(
                new int[]{1,5,2,4},
                new int[]{5,1,4,2}
        ));
    }

    public long minTime(int[] skill, int[] mana) {
        long[] dp = new long[skill.length];
        long pBefore = 0;
        for(int i=0;i<mana.length;i++){
            long magic = mana[i];
            long time = 0;
            if(i==0){
                for(int j=0;j<skill.length;j++){
                    time = time + skill[j]*magic;
                    dp[j] =time;
                }
            }else{
                long pNow = 0;
                for(int j=0;j<skill.length;j++){
                    if(time+pNow<dp[j]+pBefore){
                        pNow = (dp[j]+pBefore)-(time+pNow)+pNow;
                    }
                    time = time + skill[j]*magic;
                    dp[j] =time;
                }
                pBefore = pNow;
            }
        }
        return dp[skill.length-1]+pBefore;
    }

    // 原始 -
    public long minTimeV2(int[] skill, int[] mana) {
        int length = skill.length+1;
        long[][] dp = new long[mana.length][length];
        for(int i=0;i<mana.length;i++){
            long magic = mana[i];
            long time = 0;
            if(i==0){
                for(int j=0;j<skill.length;j++){
                    time = time + skill[j]*magic;
                    dp[i][j] =time;
                }
            }else{
                long pBefore = dp[i-1][skill.length];
                long pNow = 0;
                for(int j=0;j<skill.length;j++){
                    if(time+pNow<dp[i-1][j]+pBefore){
                        pNow = (dp[i-1][j]+pBefore)-(time+pNow)+pNow;
                    }
                    time = time + skill[j]*magic;
                    dp[i][j] =time;
                }
                dp[i][skill.length] = pNow;
            }
        }
        return dp[mana.length-1][skill.length-1]+dp[mana.length-1][skill.length];
    }
}
