package leetcode.num451_500;

import leetcode.num1100_1150.code1143_最长公共子序列;

public class code495_提莫攻击 {
    public static void main(String[] args) {
        System.out.println(new code495_提莫攻击().findPoisonedDuration(
                new int[]{1,2,3,4,5,6,7,8,9}, 1
        ));
        System.out.println(new code495_提莫攻击().findPoisonedDuration(
                new int[]{1,4}, 2
        ));
    }
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries.length==0){
            return 0;
        }
        int time = 0;
        int startTime = timeSeries[0],nextTime = timeSeries[0]+duration;
        for(int a=1;a<timeSeries.length;a++){
            if(timeSeries[a]>=nextTime){
                time += nextTime-startTime;
                startTime = timeSeries[a];
            }
            nextTime = timeSeries[a]+duration;
        }
        return time+(nextTime-startTime);
    }
}
