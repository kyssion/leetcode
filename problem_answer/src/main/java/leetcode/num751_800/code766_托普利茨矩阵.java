package leetcode.num751_800;

public class code766_托普利茨矩阵 {
    //一遍循环
    public boolean isToeplitzMatrix(int[][] matrix) {
        for (int a=1;a<matrix.length;a++){
            for (int b=1;b<matrix[a].length;b++){
                if(matrix[a][b]!=matrix[a-1][b-1]){
                    return false;
                }
            }
        }
        return  true;
    }
}
