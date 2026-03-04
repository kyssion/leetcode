package data.code2026;

public class code1582_二进制矩阵中的特殊位置 {
    public static void main(String[] args) {
        System.out.println(new code1582_二进制矩阵中的特殊位置().numSpecial(
                new int[][]{
                        {1,0,0},
                        {0,0,1},
                        {1,0,0}
                }
        ));
    }
    public int numSpecial(int[][] mat) {
       boolean[] rowStats = new boolean[mat.length];
       boolean[] colStats = new boolean[mat[0].length];
       for (int i = 0;i<mat.length;i++) {
           int num = 0;
           for (int j = 0;j<mat[0].length;j++) {
               if(mat[i][j]==1){
                   num++;
               }
           }
           if(num <= 1){
               rowStats[i] = true;
           }
       }
       for(int i = 0;i<mat[0].length;i++){
           int num = 0;
           for(int j = 0;j<mat.length;j++){
               if(mat[j][i]==1){
                   num++;
               }
           }
           if(num <= 1){
               colStats[i] = true;
           }
       }
       int ans = 0;
       for(int i = 0;i<mat.length;i++){
           for(int j = 0;j<mat[0].length;j++){
               if(mat[i][j]==1&&rowStats[i]&&colStats[j]){
                   ans ++;
               }
           }
       }
       return ans;
    }
}
