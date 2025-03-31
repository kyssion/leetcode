package leetcode;

public class code2140_解决智力问题 {
    public static void main(String[] args) {
        System.out.println(new code2140_解决智力问题().mostPoints(
                new int[][]{
                        {12,46},{78,19},{63,15},{79,62},{13,10}
                }
        ));
    }


    public  long mostPoints(int[][] questions){
        long[] ans = new long[questions.length];
        ans[questions.length-1] = questions[questions.length-1][0];
        for(int i= questions.length-2;i>=0;i--){
            int nextIndex = i + questions[i][1]+1;
            if(nextIndex<questions.length){
                ans[i] = Math.max(ans[i+1],questions[i][0]+ans[nextIndex]);
            }else{
                ans[i] = Math.max(questions[i][0],ans[i+1]);
            }
        }
        return ans[0];
    }


    // 递归dp
    public long mostPoints_second(int[][] questions){
        long[] ans = new long[questions.length];
        return getAns(questions,ans, 0);
    }
    public long getAns(int[][] questions, long[] ans , int index){
        if(index>=questions.length){
            return 0;
        }
        if(ans[index] != 0){
            return ans[index];
        }
        ans[index] =  Math.max(questions[index][0]+getAns(questions,ans,index+questions[index][1]+1),getAns(questions,ans,index+1));
        return ans[index];
    }

    // 动态规划 ac
    public long mostPoints_first(int[][] questions) {
        int[][] dp = new int[questions.length][questions[0].length]; // 0 是使用 1 是不适用
        for (int i = questions.length-1; i >=0; i--) {
            if(i+questions[i][1]+1> questions.length-1){
                dp[i][0] = questions[i][0];
            }else{
                dp[i][0] = questions[i][0]+Math.max(dp[i+questions[i][1]+1][0], dp[i+questions[i][1]+1][1]);
            }
            if(i == questions.length-1){
                dp[i][1] = 0;
            }else{
                dp[i][1] = Math.max(dp[i+1][1], dp[i+1][0]);
            }
        }
        return Math.max(dp[0][0], dp[0][1]);
    }
}
