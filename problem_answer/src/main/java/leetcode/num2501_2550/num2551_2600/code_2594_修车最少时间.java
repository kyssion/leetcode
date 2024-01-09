package leetcode.num2501_2550.num2551_2600;

public class code_2594_修车最少时间 {
    // 给你一个整数数组 ranks ，表示一些机械工的 能力值 。ranksi 是第 i 位机械工的能力值。能力值为 r 的机械工可以在 r * n2 分钟内修好 n 辆车。
    //
    //同时给你一个整数 cars ，表示总共需要修理的汽车数目。
    //
    //请你返回修理所有汽车 最少 需要多少时间。
    //
    //注意：所有机械工可以同时修理汽车。
    public int[] repairCars(int[] ranks, int cars) {
        int[][] dp = new int[101][cars]; // touX个个人 ， 修 cars 量车需要的时间
        dp[0][0] = Integer.MAX_VALUE;
        int[] rMap = new int[101]; // 功耗x 一次可以修
        for (int a=0;a<ranks.length;a++){
            rMap[ranks[a]]++;
        }
        for (int a=0;a<rMap.length;a++){
            if (rMap[a]==0){
                continue;
            }
            int now = rMap[a];
            for (int b=1;b<=cars;b++){

            }
        }
        return dp[cars];
    }
}
