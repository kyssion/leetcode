package leetcode.num850_900;

import java.util.*;

/**
 * 思路1 . -> 使用前项和配合优先队列解决 -> 优先队列出满足条件的
 * 思路2 . ->
 */
public class code862和至少为K的最短子数组 {

    public static void main(String[] args) {
        System.out.println(new code862和至少为K的最短子数组().shortestSubarray2(
                new int[]{
                        2,-1,2
                },3
        ));
    }

    /**
     * 理解错题目了 , 至少和为K ,  我这里算的是等于K
     * @param A
     * @param K
     * @return
     */
    public int shortestSubarray2(int[] A, int K) {
        Map<Integer,Integer> sumLength = new HashMap<>();
        int minLength = Integer.MAX_VALUE;
        for(int a=0,sum=0;a<A.length;a++){
            sum+=A[a];
            if(sum==K){
                minLength = Math.min(a+1,minLength);
            }else if(sumLength.containsKey(K-sum)){
                minLength = Math.min(a-sumLength.get(K-sum),minLength);
            }
            sumLength.put(sum,a);
        }
        return minLength==Integer.MAX_VALUE?-1:minLength;
    }

    public int shortestSubarray(int[] A, int K) {
        return getMin(A,0,A.length-1,K);
    }

    private int getMin(int[] a, int left, int rigth, int k) {
        if(left>=rigth){
            if(a[left]>=k){
                return 1;
            }else{
                return -1;
            }
        }
        int midle = (left+rigth)/2;
        int l = getMin(a,left,midle,k);
        int r = getMin(a,midle+1,rigth,k);
        return -1;

    }
    class Solution {
        public int shortestSubarray(final int[] A, int K) {
            int len = A.length;
            int sum = 0, begin = 0, res = -1;
            for (int i = 0; i < len; i++) {
                if (A[i] >= K) return 1;
                sum += A[i];
                if (sum < 1) {
                    sum = 0;
                    begin = i + 1;
                    continue;
                }
                for (int j = i - 1; A[j + 1] < 0; j--) {
                    A[j] = A[j + 1] + A[j];
                    A[j + 1] = 0;
                }
                if (sum >= K) {
                    while (sum - A[begin] >= K || A[begin] <= 0)
                        sum -= A[begin++];
                    int length = i - begin + 1;
                    if (res < 0 || res > length)
                        res = length;
                }
            }
            return res;
        }
    }


    class Solution2 {
        public int shortestSubarray(int[] A, int K) {
            int N = A.length;
            long[] P = new long[N+1];
            for (int i = 0; i < N; ++i)
                P[i+1] = P[i] + (long) A[i];

            // Want smallest y-x with P[y] - P[x] >= K
            int ans = N+1; // N+1 is impossible
            Deque<Integer> monoq = new LinkedList(); //opt(y) candidates, as indices of P

            for (int y = 0; y < P.length; ++y) {
                // Want opt(y) = largest x with P[x] <= P[y] - K;
                while (!monoq.isEmpty() && P[y] <= P[monoq.getLast()])
                    monoq.removeLast();
                while (!monoq.isEmpty() && P[y] >= P[monoq.getFirst()] + K)
                    ans = Math.min(ans, y - monoq.removeFirst());

                monoq.addLast(y);
            }

            return ans < N+1 ? ans : -1;
        }
    }
}
