package leetcode.num951_1000;

public class code995_K连续位的最小翻转次数 {

    public static void main(String[] args) {
        System.out.println(new code995_K连续位的最小翻转次数().minKBitFlips(
                new int[]{
                        0,0,0,1,0,1,1,0
                },3
        ));
    }

    //超时 -  用一个队列可以解决超时的问题
    public int minKBitFlips(int[] A, int K) {
        int times = 0;
        for(int a=0;a<A.length-K;a++){
            if(A[a]==1){
                continue;
            }
            int end =a;
            while (A[end]!=0&&end-a<K){
                A[end++] = 1;
            }
            times++;
            for (int b = end+1;b<a+K;b++) {
                A[b] = A[b]==1?0:1;
            }
        }
        boolean has1 = false;
        boolean has0 = false;
        for (int a=A.length-K;a<A.length;a++) {
            has1 = has1||(A[a]==1);
            has0 = has0||(A[a]==0);
        }
        if (has1&&!has0) {
            return times;
        } else if (!has1&&has0){
            return times+1;
        } else {
            return -1;
        }
    }
}
