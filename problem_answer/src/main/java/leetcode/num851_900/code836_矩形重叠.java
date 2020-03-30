package leetcode.num850_900;

public class code836_矩形重叠 {

    public static void main(String[] args) {
        System.out.println( new code836_矩形重叠().isRectangleOverlap(
                new int[]{
                        2,17,6,20
                }, new int[]{
                        3,8,6,20
                }
        ));
    }

    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        if (rec1[1] > rec2[1]) {
            return isRectangleOverlap(rec2, rec1);
        }
        if (rec2[1] >= rec1[3]) {
            return false;
        }

        if (rec2[0] < rec1[0]) {
            return rec2[2] > rec1[0];
        } else {
            return rec2[0] < rec1[2];
        }
    }
}
