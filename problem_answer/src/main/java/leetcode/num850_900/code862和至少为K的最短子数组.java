package leetcode.num850_900;

import java.util.HashMap;
import java.util.Map;

public class code862和至少为K的最短子数组 {

    public static void main(String[] args) {
        System.out.println(new code862和至少为K的最短子数组().shortestSubarray2(
                new int[]{
                        2, -1, 2
                }, 3
        ));
    }

    /**
     * 理解错题目了 , 至少和为K ,  我这里算的是等于K
     *
     * @param A
     * @param K
     * @return
     */
    public int shortestSubarray2(int[] A, int K) {
        Map<Integer, Integer> sumLength = new HashMap<>();
        int minLength = Integer.MAX_VALUE;
        for (int a = 0, sum = 0; a < A.length; a++) {
            sum += A[a];
            if (sum == K) {
                minLength = Math.min(a + 1, minLength);
            } else if (sumLength.containsKey(K - sum)) {
                minLength = Math.min(a - sumLength.get(K - sum), minLength);
            }
            sumLength.put(sum, a);
        }
        return minLength == Integer.MAX_VALUE ? -1 : minLength;
    }


    private int getMin(int[] a, int left, int rigth, int k) {
        if (left >= rigth) {
            if (a[left] >= k) {
                return 1;
            } else {
                return -1;
            }
        }
        int midle = (left + rigth) / 2;
        int l = getMin(a, left, midle, k);
        int r = getMin(a, midle + 1, rigth, k);
        return -1;
    }

    /**
     * 想多了 ，  这道题就他妈是一个递减序列啊
     * 双端队列吊打
     * @param A
     * @param k
     * @return
     */
    public int shortestSubarray(int[] A, int k) {
        if (A.length == 0) {
            return -1;
        }
        int[] needAll = new int[A.length];
        for (int a = 1; a < A.length; a++) {
            needAll[a] = needAll[a - 1] + A[a];
        }
        int[] link = new int[A.length];
        int length = 0;
        int left = 0;
        int minLength = Integer.MAX_VALUE;
        for (int a = 0; a < A.length; a++) {
            minLength = needAll[a] >= k ? Math.min(minLength, a + 1) : minLength;
            int p = length - 1;
            while (p >= left && needAll[a] - needAll[link[p]] < k) {
                p--;
            }
            if (p >= left) {
                minLength = Math.min(minLength, a - link[p]);
                left = p;
            }else{
                left = length;
            }
            while (length > left && needAll[link[length - 1]] >= needAll[a]) {
                length--;
            }
            link[length++] = a;
        }
        return minLength;
    }
}
