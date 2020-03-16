package leetcode.num850_900;

import java.util.HashMap;
import java.util.Map;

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
        
    }
}
