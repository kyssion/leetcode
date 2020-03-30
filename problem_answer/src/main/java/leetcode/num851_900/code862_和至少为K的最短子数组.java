package leetcode.num850_900;

import java.util.*;

/**
 * 思路1 . -> 使用前项和配合优先队列解决 -> 优先队列出满足条件的
 * 思路2 . ->
 */
public class code862_和至少为K的最短子数组 {

    public static void main(String[] args) {
        System.out.println(new code862_和至少为K的最短子数组().shortestSubarray(
                new int[]{
                       -2,-1,2,-1,2,-1,1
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
     * 双端队列吊打  这道题目思路很经典的
     * @param A
     * @param k
     * @return
     */
    public int shortestSubarray(int[] A, int k) {
        if (A.length == 0) {
            return -1;
        }
        int[] needAll = new int[A.length];
        needAll[0] = A[0];
        for (int a = 1; a < A.length; a++) {
            needAll[a] = needAll[a - 1] + A[a];
        }
        int[] link = new int[A.length];
        int right = 0;
        int left = 0;
        int minLength = Integer.MAX_VALUE;
        for (int a = 0; a < A.length; a++) {
            minLength = needAll[a] >= k ? Math.min(minLength, a + 1) : minLength;
            while(right>left&&needAll[link[right-1]]>=needAll[a]){
                right--;
            }
            while(left<right&&needAll[a]-needAll[link[left]]>=k){
                minLength = Math.min(minLength,a-link[left]);
                left++;
            }
            link[right++] = a;
        }
        return minLength==Integer.MAX_VALUE?-1:minLength;
    }
}
