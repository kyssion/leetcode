package leetcode.num300_350;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.Condition;

public class code304_二维区域和检索矩阵不可变 {

    public static void main(String[] args) {
        int[][] iii = new int[][]{
                {3, 0, 1, 4, 2},
                {5, 6, 3, 2, 1},
                {1, 2, 0, 1, 5},
                {4, 1, 0, 1, 7},
                {1, 0, 3, 0, 5}
        };
        NumMatrix matrix = new NumMatrix(
                new int[][]{
                        {1,-7}
                }
        );
        System.out.println(matrix.sumRegion(0,0,0,0));
        System.out.println(matrix.sumRegion(1,0,1,0));
    }

    static class NumMatrix {
        private int[][] sum;
        public NumMatrix(int[][] matrix) {
            if (matrix.length > 0) {
                sum = new int[matrix.length][matrix[0].length];
                for (int i = 0; i < matrix.length; i++) {
                    for (int j = 0; j < matrix[i].length; j++) {
                        sum[i][j] = matrix[i][j];
                        if (i > 0 && j > 0) {
                            sum[i][j] += sum[i - 1][j] + sum[i][j - 1] - sum[i - 1][j - 1];
                        } else if (i > 0) {
                            sum[i][j] += sum[i - 1][j];
                        } else if (j > 0) {
                            sum[i][j] += sum[i][j - 1];
                        }
                    }
                }
            }

        }

        public int sumRegion(int row1, int col1, int row2, int col2) {
            if (sum == null) return 0;
            int result = 0;
            if (row1 > 0) {
                result += sum[row1 - 1][col2];
            }
            if (col1 > 0) {
                result += sum[row2][col1 - 1];
            }
            if (row1 > 0 && col1 > 0) {
                result -= sum[row1 - 1][col1 - 1];
            }
            return sum[row2][col2] - result;
        }
    }
}
