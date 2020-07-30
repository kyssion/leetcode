package leetcode.num300_350;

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
}
