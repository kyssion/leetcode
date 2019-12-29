package leetcode.num151_200;

public class code200_岛屿数量 {
    public int numIslands(char[][] grid) {
        int num = 0;
        for (int a = 0; a < grid.length; a++) {
            for (int b = 0; b < grid[a].length; b++) {
                if (grid[a][b] == '1') {
                    find(a, b, grid);
                    num++;
                }
            }
        }
        return num;
    }

    private void find(int start, int end, char[][] grid) {
        if (start < 0 || end < 0 || start >= grid.length || end >= grid[start].length ||
                grid[start][end] == '0') {
            return;
        }
        grid[start][end] = '0';
        find(start - 1, end, grid);
        find(start + 1, end, grid);
        find(start, end - 1, grid);
        find(start, end + 1, grid);
    }
}
