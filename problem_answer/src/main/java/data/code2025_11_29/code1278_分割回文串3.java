package data.code2025_11_29;

import java.util.Arrays;

public class code1278_分割回文串3 {
    public static void main(String[] args) {
        System.out.println(new code1278_分割回文串3().maxMatrixSum(new int[][]{
                {1,-1},
                        {-1,1}
        }));
    }

    // 我这个算法
    public int palindromePartition(String s, int k) {
        System.out.println(s.length());
        char[] charArr = s.toCharArray();
        int[][][] dp = new int[100][100][100];
        return getAns(charArr,k,0,charArr.length-1,dp);
    }

    private int getAns(char[] charArr, int k, int start, int end, int[][][] dp) {
        if(k==0){
            return Integer.MAX_VALUE;
        }
        if(dp[start][end][k]!=0){
            return dp[start][end][k];
        }
        int ansNow = Integer.MAX_VALUE;
        if(k==1){
            ansNow = 0;
            int minNum = (end-start)/2;
            for(int i=0;i<=minNum;i++){
                if(charArr[start+i]!=charArr[end-i]){
                    ansNow++;
                }
            }
        }else{
            for(int i = start;i<=end;i++){
                if(k-1>end-i){
                    break;
                }
                ansNow = Math.min(ansNow,getAns(charArr,1,start,i,dp)+getAns(charArr,k-1,i+1,end,dp));
            }
        }
        dp[start][end][k] = ansNow;
        return ansNow;
    }


    // todo 动态规划还能这么处理一下
    public int palindromePartition2(String s, int k) {
        int n = s.length();
        int[][] f = new int[n + 1][k + 1];
        for (int[] row : f) {
            Arrays.fill(row, 1000000000);
        }
        f[0][0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= Math.min(k, i); j++) {
                if (j == 1) {
                    f[i][j] = cost(0, i - 1, s);
                } else {
                    for (int i0 = j - 1; i0 < i; i0++) {
                        f[i][j] = Math.min(f[i][j], f[i0][j - 1] + cost(i0, i - 1, s));
                    }
                }
            }
        }

        return f[n][k];
    }

    private int cost(int l, int r, String s) {
        int ret = 0;
        int i = l, j = r;
        while (i < j) {
            ret += (s.charAt(i) == s.charAt(j) ? 0 : 1);
            i++;
            j--;
        }
        return ret;
    }


    public long maxMatrixSum(int[][] matrix) {
        int[] num = new int[matrix.length*matrix[0].length];
        long allNum = 0;
        for(int i=0,index = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                num[index++] = matrix[i][j];
                allNum+=matrix[i][j];
            }
        }
        Arrays.sort(num);
        for(int i=1;i<num.length;i+=2){
            int i1 = -num[i - 1] - num[i];
            if(i1 >=0){
                allNum += 2L *i1;
            }else{
                break;
            }
        }
        return allNum;
    }


    // todo 其实不用sort
    public long maxMatrixSum2(int[][] matrix) {
        long ans=0;int conut=0;int min=Math.abs(matrix[0][0]);
        for(int[] matri:matrix){
            for(int ma:matri){
                if(ma<0){
                    conut++;
                }
                ans+=Math.abs(ma);
                min=Math.min(min,Math.abs(ma));
            }
        }
        if(conut%2==0){
            return ans;
        }else{
            return ans-min-min;
        }
    }
}
