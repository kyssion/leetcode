package leetcode;

import java.util.Arrays;

public class Code48 {
    public static void main(String[] args) {
        int[][] a = new int[][]{{1,2,3},{4,5,6},{7,8,9}};
        new Code48().rotate(a);
        System.out.println(Arrays.deepToString(a));
    }
    public void rotate(int[][] matrix) {
        for (int a=0;a<matrix.length;a++){
            for (int b=a;b<matrix.length;b++){
                changeItem(matrix,a,b,b,a);
            }
        }
        for (int a=0;a<matrix.length;a++){
            for (int b=0;b<matrix.length/2;b++){
                changeItem(matrix,a,b,a,matrix.length-1-b);
            }
        }
    }

    public void changeItem(int[][] matrix,int ax,int ay,int bx,int by){
        int a=matrix[ax][ay];
        matrix[ax][ay]=matrix[bx][by];
        matrix[bx][by]=a;
    }
}
