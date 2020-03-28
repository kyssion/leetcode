package leetcode.num951_100;

public class code982_三维体的表面积 {
    /**
     * 想错了  凹陷问题
     *
     * @param grid
     * @return
     */
    public int surfaceArea(int[][] grid) {
        int top = 0;
        int left = 0;
        int in = 0;
        for (int[] value : grid) {
            for (int i : value) {
                if (i != 0) {
                    top++;
                }
            }
        }
        for (int[] ints : grid) {
            int max = 0;
            for (int anInt : ints) {
                if (anInt != 0) {
                    max = Math.max(max, anInt);
                }
            }
            left += max;
        }
        for (int b = 0; b < grid[0].length; b++) {
            int max = 0;
            for (int[] ints : grid) {
                if (ints[b] != 0) {
                    max = Math.max(max, ints[b]);
                }
            }
            in += max;
        }
        return top * 2 + left * 2 + in * 2;
    }

    public int surfaceArea2(int[][] grid) {
        int all = 0;
        for (int a = 0; a < grid.length; a++) {
            for (int b = 0; b < grid[a].length; b++) {
                if(grid[a][b]==0){
                    continue;
                }
                all=all+grid[a][b]*4+2-(a>0?Math.min(grid[a][b],grid[a-1][b])*2:0)-(b>0?Math.min(grid[a][b],grid[a][b-1])*2:0);
            }
        }
        return all;
    }

    public static void main(String[] args) {
        System.out.println(new code982_三维体的表面积().surfaceArea2(
                new int[][]{
                        {1,0},{0,2}
                }
        ));
    }
}
