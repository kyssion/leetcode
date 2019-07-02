package kyssion.leetcode.num201_250;

public class code223_矩形面积 {
    public static void main(String[] args) {
        System.out.println(new code223_矩形面积().computeArea(
                -2,
                -2,
                2,
                2,
                -2,
                -2,
                3,
                2
        ));
    }

    public int computeArea(int A, int B, int C, int D, int E, int F, int G, int H) {
        if (A > E) {
            return computeArea(E, F, G, H, A, B, C, D);
        }
        int area1 = (C - A) * (D - B) + (G - E) * (H - F);
        if (E >= A && E < C && G > A && G <= C && H > D && F >= B && F < D) {
            return area1 - (G - E) * (D - F);//上上里
        } else if (E >= A && E < C && G > C && H > D && F >= B && F < D) {
            return area1 - (C - E) * (D - F);//上右
        } else if (E >= A && E < C && G > C && F >= B && F < D && H > B && H <= D) {
            return area1 - (C - E) * (H - F); //右右里
        } else if (E >= A && E < C && G > C && F < B && H > B && H <= D) {
            return area1 - (C - E) * (H - B);//右下
        } else if (E >= A && E < C && G > A && G <= C && F < B && H > B && H <= D) {
            return area1 - (G - E) * (D - B);//下下里
        } else if (E <= C && G >= A && G <= C && F >= B && F <= D && H >= B && H <= D) {
            return area1 - (G - E) * (H - F);
        } else if (E < A && G > C && H >= D && F >= B && F < D) {
            return area1 - (C-A)*(D-F);//上上外
        } else if(E>=A&&E<C&&G>A&&G<=C)
        else {
            return area1;
        }
    }
}
