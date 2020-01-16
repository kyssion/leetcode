package leetcode.num351_400;

public class code396_旋转数组 {

    public static void main(String[] args) {
        System.out.println(new code396_旋转数组().maxRotateFunction(new int[] {
                4, 3, 2, 6
        }));
    }

    public int maxRotateFunction(int[] A) {
        int all = 0;
        for (int a = 0, before = 0; a < A.length; a++) {
            all += A[a];
        }
        int before = 0;
        for (int a = 0; a < A.length; a++) {
            before += a * A[a];
        }
        int newMax = before;
        for (int a = 1; a < A.length; a++) {
            before = before-all+A[a-1]*A.length;
            newMax = Math.max(before,newMax);
        }
        return newMax;
    }
}
