package leetcode;

public class LCR_105_岛屿的最大面积 extends RuntimeException {
    public int maxAreaOfIsland(int[][] grid) {
        int ans =0;
        for (int a=0;a<grid.length;a++) {
            for (int b=0;b<grid[0].length;b++) {
                if(grid[a][b]==0) {
                    continue;
                }
                ans = Math.max(ans, getArea(grid, a, b));
            }
        }
        return ans;
    }

    private int getArea(int[][] grid, int a, int b) {
        if(a<0||a>=grid.length || b<0|| b>=grid[a].length||grid[a][b]==0) {
            return 0;
        }
        grid[a][b] = 0;
        return 1+getArea(grid, a, b-1)+getArea(grid, a, b+1)+getArea(grid, a-1, b)+getArea(grid, a+1, b);
    }
}
