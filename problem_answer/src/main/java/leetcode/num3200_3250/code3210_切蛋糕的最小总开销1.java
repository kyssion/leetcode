package leetcode.num3200_3250;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.IntStream;

public class code3210_切蛋糕的最小总开销1 {

    public static void main(String[] args) {
        System.out.println(new code3210_切蛋糕的最小总开销1().minimumCost(6,3,new int[]{2,3,2,3,1},new int[]{1,2}));


    }

    // 这题可以 贪心算法
    public int minimumCost(int m, int n, int[] horizontalCut, int[] verticalCut){
        horizontalCut = IntStream.of(horizontalCut).boxed().sorted(Collections.reverseOrder()).mapToInt(Integer::intValue).toArray();
        verticalCut = IntStream.of(verticalCut).boxed().sorted(Collections.reverseOrder()).mapToInt(Integer::intValue).toArray();
        int hIndex = 0;
        int vIndex = 0;
        int ans = 0;
        while(hIndex<horizontalCut.length && vIndex<verticalCut.length){
            if (horizontalCut[hIndex]>verticalCut[vIndex]){
                ans += horizontalCut[hIndex]*(vIndex+1);
                hIndex++;
            }else{
                ans += verticalCut[vIndex]*(hIndex+1);
                vIndex++;
            }
        }
        while(hIndex<horizontalCut.length){
            ans += horizontalCut[hIndex++]*(vIndex+1);
        }
        while(vIndex<verticalCut.length){
            ans += verticalCut[vIndex++]*(hIndex+1);
        }
        return ans;
    }

    // 记忆化搜索 深度dp 方法1  有点慢 其实我们没必要记录所有的， 可以换一种方法dp
    public int minimumCost1(int m, int n, int[] horizontalCut, int[] verticalCut) {
        int[][][][] dp = new int[m][n][m][n];
        return getCost(0,0,m-1,n-1,horizontalCut,verticalCut,dp);
    }
    public int getCost(int aX,int aY,int bX,int bY,int[] horizontalCut,int[] verticalCut,int[][][][] dp) {
        if (dp[aX][aY][bX][bY] != 0){
            return dp[aX][aY][bX][bY];
        }
        if(aX==bX && aY ==bY){
            dp[aX][aY][bX][bY] = 0;
            return 0;
        }
        int minCost = Integer.MAX_VALUE;
        // 竖切 -
        for (int i=aY;i<bY;i++){
            minCost=Math.min(minCost,getCost(aX,aY,bX,i,horizontalCut,verticalCut,dp)+getCost(aX,i+1,bX,bY,horizontalCut,verticalCut,dp)+verticalCut[i]);
        }
        // 横切
        for(int i=aX;i<bX;i++){
            minCost = Math.min(minCost, getCost(aX,aY,i,bY,horizontalCut,verticalCut,dp)+getCost(i+1,aY,bX,bY,horizontalCut,verticalCut,dp)+horizontalCut[i]);
        }
        dp[aX][aY][bX][bY] = minCost;
        return minCost;
    }
}
