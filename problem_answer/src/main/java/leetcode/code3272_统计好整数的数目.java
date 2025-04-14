package leetcode;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class code3272_统计好整数的数目 {

    public static void main(String[] args) {
        System.out.println(new code3272_统计好整数的数目().GetAns(new int[]{2,1},4));// 1102
    }

    long ans = 0;
    public long countGoodIntegers(int n, int k) {
        int length = n/2;
        boolean needZ = n%2==0;
        Set<Long> isUsed = new HashSet<>();
        ans = 0;

        return ans;
    }
    public long GetAns(int[] speeds , int length){
        // 第一位是0
        long ans1 = 1;
        // 第一位不是0
        long ans2 = 1;
        int beforeNum = 0;
        for (int a=0;a<speeds.length;a++){
            if(speeds[a]==0){
                continue;
            }
            // 最新的第一位没有值的 .
            long nowAns1 = 1;
            for(int b = 0;b<speeds[a];b++){
                nowAns1 = nowAns1 * (length-1-b-beforeNum);
            }
            nowAns1 = ans1 * nowAns1;

            // 第一位是之前的值 , 我填充后面的所有
            long nowAns2 = 1;
            for(int b = 0;b<speeds[a];b++){
                nowAns2 = nowAns2 * (length-1-b-(beforeNum-1));
            }
            nowAns2 = ans2 * nowAns2;
            // 第一位是现在的值 ,
            long nowAns3 = 1;
            for(int b = 1;b<speeds[a];b++){
                nowAns3 = nowAns1*(length-1-b-beforeNum);
            }
            nowAns3 = ans1 * nowAns3;
            ans1 = nowAns1;
            ans2 = nowAns2+nowAns3;
        }
        return ans2;
    }
}
