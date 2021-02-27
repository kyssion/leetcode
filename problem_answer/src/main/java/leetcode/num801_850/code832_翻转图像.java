package leetcode.num801_850;

import java.util.Arrays;

public class code832_翻转图像 {

    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(new code832_翻转图像().flipAndInvertImage(
                new int[][]{{1,1,0,0},{1,0,0,1},{0,1,1,1},{1,0,1,0}}
        )));
    }

    public int[][] flipAndInvertImage(int[][] A) {
        for(int a=0;a<A.length;a++){
            for (int b=0;b<=(A[a].length-1)/2;b++){
                int next = A[a].length-1-b;
                if(b !=next) {
                    int item  = A[a][b] == 0 ? 1 : 0;
                    A[a][b] = A[a][next] == 0 ? 1 : 0;
                    A[a][next] = item;
                }else{
                    A[a][b] = A[a][b]==0?1:0;
                }
            }
        }
        return A;
    }
    //写法更加优秀
    public int[][] flipAndInvertImagew(int[][] A) {
        int C = A[0].length;
        for (int [] row : A) {
            int l = 0, r = C - 1;
            while (l <= r) {
                // swap(r, l, r);
                int t = 1 - row[l];
                row[l] = 1 - row[r];
                row[r] = t;
                ++l;
                --r;
            }
        }

        return A;
    }

}
