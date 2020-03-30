package leetcode.num651_700;

/**
 * 岛屿最大面积深度搜索
 */
public class code695_岛屿的最大面积 {
    class Solution {
        public int maxAreaOfIsland(int[][] grid) {
            int max = 0;
            for (int a=0;a<grid.length;a++){
                for (int b=0;b<grid[a].length;b++){
                    if(grid[a][b]!=0){
                        max = Math.max(ans(grid,a,b),max);
                    }
                }
            }
            return max;
        }

        private int ans(int[][] grid, int a, int b) {
            if(a<0||a>=grid.length||b<0||b>=grid[a].length||grid[a][b]==0){
                return  0;
            }
            int now = 1;
            grid[a][b] = 0;
            now += ans(grid,a-1,b);
            now += ans(grid,a,b-1);
            now += ans(grid,a+1,b);
            now += ans(grid,a,b+1);
            return now;
        }
    }
}
