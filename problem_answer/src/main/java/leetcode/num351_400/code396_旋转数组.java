package leetcode.num351_400;

public class code396_旋转数组 {
    public int maxRotateFunction(int[] A) {
        int[] max = new int[A.length];
        for (int a = 0, before = 0; a < A.length; a++) {
            max[a] = before + A[a];
            before = max[a];
        }
        int before = 0;
        for (int a = 0; a < A.length; a++) {
            before += a * A[a];
        }
        int newMax = before;
        for (int a = 1; a < A.length; a++) {
            before = before + (max[a - 1] - max[0]) - (max[a] + max[max.length - 1]);
            newMax = Math.max(before, newMax);
        }
        return newMax;
    }
}
