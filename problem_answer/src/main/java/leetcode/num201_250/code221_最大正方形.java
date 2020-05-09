package leetcode.num201_250;

public class code221_最大正方形 {
    class Solution {
        public int maximalSquare(char[][] matrix) {
            if (matrix.length == 0) {
                return 0;
            }
            int[][] dp = new int[matrix.length][matrix[0].length];
            int maxR = 0;
            for (int a=0;a<matrix.length;a++){
                for(int b=0;b<matrix[a].length;b++){
                    if (a==0||b==0||matrix[a][b]=='0'){
                        dp[a][b] = matrix[a][b]-'0';
                    }else{
                        int min = Math.min(dp[a-1][b],dp[a][b-1]);
                        dp[a][b] = matrix[a-min][b-min]=='0'?min:min+1;
                    }
                    maxR = Math.max(dp[a][b],maxR);
                }
            }
            return maxR*maxR;
        }
    }
}
