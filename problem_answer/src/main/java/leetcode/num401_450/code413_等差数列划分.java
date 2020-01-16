package leetcode.num401_450;

public class code413_等差数列划分 {

    public static void main(String[] args) {
        System.out.println(new code413_等差数列划分().numberOfArithmeticSlices(
                new int[]{
                        1,2,3,4,5
                }
        ));
    }

    public int numberOfArithmeticSlices(int[] A) {
        if (A.length <= 2) {
            return 0;
        }
        int beforeLength = 0;
        int maxLength = 0;
        for (int a = 2; a < A.length; a++) {
            if (A[a] - A[a - 1] == A[a - 1] - A[a - 2]) {
                beforeLength = beforeLength + 1;
            } else {
                beforeLength = 0;
            }
            maxLength +=beforeLength;
        }
        return maxLength;
    }
}
