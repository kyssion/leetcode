package leetcode.num550_600;

public class code546_移除盒子 {

    public static void main(String[] args) {
        System.out.println(new code546_移除盒子().removeBoxes(new int[]{
                2,2,1,2,1,2,2
        }));
    }

    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        int[][][] dp = new int[n][n][n];
        return dfs(boxes, dp, 0, n - 1, 0);
    }

    private int dfs(int[] boxes, int[][][] dp, int l, int r, int k){
        if(l > r){
            return 0;
        }
        if(dp[l][r][k] != 0){
            return dp[l][r][k];
        }
        while(l < r && boxes[l] == boxes[l+1]){
            l++;
            k++;
        }
        dp[l][r][k] = (k + 1) * (k + 1) + dfs(boxes, dp, l + 1, r, 0);
        for(int i = l + 1; i <= r; i++){
            if(boxes[i] == boxes[l]){
                dp[l][r][k] = Math.max(dp[l][r][k], dfs(boxes, dp, l + 1, i - 1, 0) + dfs(boxes, dp, i, r, k + 1));
                while(i<=r&&boxes[i]==boxes[l]){
                    i++;
                }
                i--;
            }
        }
        return dp[l][r][k];
    }
}
