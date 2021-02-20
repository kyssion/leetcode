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
    public int minKBitFlips2(int[] A, int K) {
        int times = 0;
        int[] st = new int[A.length];
        int end = 0;
        int start=0;
        for(int a=0;a<A.length-K;a++){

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

    //利用滑动窗口优化
    public int minKBitFlips(int[] A, int K) {
        int[] st = new int[A.length];
        int start = 0;
        int end = 0;
        int times = 0;
        for (int a=0;a<A.length;a++){
            int length = end-start;
            boolean usT = (length%2)==0;
            if(!((usT)&&A[a]==1||(!usT)&&A[a]==0)){
                if(a+K>A.length){
                    return -1;
                }
                st[end++] = a+K-1;
            }
            if(length!=0&&st[start] <=a){
                start++;
                times++;
            }
        }
        return times;
    }

}
