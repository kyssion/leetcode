package leetcode.num300_350;

import java.util.LinkedList;
import java.util.Queue;

public class code329_矩阵中的最长递增路径 {

    public static void main(String[] args) {
        System.out.println(new code329_矩阵中的最长递增路径().longestIncreasingPath(
                new int[][]{
                        {9,9,4},
                        {6,6,8},
                        {2,1,1}
                }
        ));
    }

    public int longestIncreasingPath(int[][] matrix) {
        if(matrix.length==0){
            return 0;
        }
        int ans = 1;
        int[][] max = new int[matrix.length][matrix[0].length];
        for(int a=0;a< matrix.length;a++){
            for (int b = 0;b<matrix[a].length;b++){
                if(max[a][b]==0){
                    findMax(a,b,matrix,max);
                }
                ans = Math.max(max[a][b] , ans);
            }
        }
        return ans;
    }

    private int findMax(int a, int b, int[][] matrix, int[][] max) {
        if(a<0||a>=matrix.length||b<0||b>=matrix[a].length){
            return 0;
        }
        if(max[a][b]!=0){
            return max[a][b];
        }
        int maxNow = 1;
        if(a-1>=0){
            if(matrix[a-1][b]> matrix[a][b]){
                maxNow = Math.max(maxNow,findMax(a-1,b,matrix,max)+1);
            }
        }
        if(a+1<matrix.length){
            if(matrix[a+1][b]> matrix[a][b]){
                maxNow = Math.max(maxNow,findMax(a+1,b,matrix,max)+1);
            }
        }
        if(b-1>=0){
            if(matrix[a][b-1]> matrix[a][b]){
                maxNow = Math.max(maxNow,findMax(a,b-1,matrix,max)+1);
            }
        }
        if(b+1<matrix[a].length){
            if(matrix[a][b+1]> matrix[a][b]){
                maxNow = Math.max(maxNow,findMax(a,b+1,matrix,max)+1);
            }
        }

        max[a][b] = maxNow;
        return max[a][b];
    }


    /**
     * 拓扑排序 , 所有的关系都是一个图 ,  我们遍历的是其实是图的最大深度
     */
    class Solution {
        public int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        public int rows, columns;

        public int longestIncreasingPath(int[][] matrix) {
            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
                return 0;
            }
            rows = matrix.length;
            columns = matrix[0].length;
            int[][] outdegrees = new int[rows][columns];
            for (int i = 0; i < rows; ++i) {
                for (int j = 0; j < columns; ++j) {
                    for (int[] dir : dirs) {
                        int newRow = i + dir[0], newColumn = j + dir[1];
                        if (newRow >= 0 && newRow < rows && newColumn >= 0 && newColumn < columns && matrix[newRow][newColumn] > matrix[i][j]) {
                            ++outdegrees[i][j];
                        }
                    }
                }
            }
            Queue<int[]> queue = new LinkedList<int[]>();
            for (int i = 0; i < rows; ++i) {
                for (int j = 0; j < columns; ++j) {
                    if (outdegrees[i][j] == 0) {
                        queue.offer(new int[]{i, j});
                    }
                }
            }
            int ans = 0;
            while (!queue.isEmpty()) {
                ++ans;
                int size = queue.size();
                for (int i = 0; i < size; ++i) {
                    int[] cell = queue.poll();
                    int row = cell[0], column = cell[1];
                    for (int[] dir : dirs) {
                        int newRow = row + dir[0], newColumn = column + dir[1];
                        if (newRow >= 0 && newRow < rows && newColumn >= 0 && newColumn < columns && matrix[newRow][newColumn] < matrix[row][column]) {
                            --outdegrees[newRow][newColumn];
                            if (outdegrees[newRow][newColumn] == 0) {
                                queue.offer(new int[]{newRow, newColumn});
                            }
                        }
                    }
                }
            }
            return ans;
        }
    }
}
