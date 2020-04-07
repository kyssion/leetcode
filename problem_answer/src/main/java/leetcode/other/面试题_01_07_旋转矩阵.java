package leetcode.other;

public class 面试题_01_07_旋转矩阵 {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        //1. 沿着对角线旋转
        for(int a=0;a<n;a++){
            for (int b=0;b<n-a;b++){
                int item= matrix[a][b];
                matrix[a][b] = matrix[n-b-1][n-a-1];
                matrix[n-b-1][n-a-1] = item;
            }
        }
        //2. 上下旋转
        for(int a=0;a<n;a++){
            for (int b=0;b<n/2;b++){
                int item = matrix[b][a];
                matrix[b][a] = matrix[n-b-1][a];
                matrix[n-b-1][a] = item;
            }
        }
    }
}
