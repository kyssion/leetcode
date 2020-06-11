package leetcode.num851_900;

import java.util.Comparator;
import java.util.PriorityQueue;

public class code871_最低加油次数 {

    public static void main(String[] args) {
        while(true)
        System.out.println(new code871_最低加油次数().minRefuelStops2(
                100,50,  new int[][]{{25,25},{50,50}}
        ));
    }

    /**
     * 每次选择之前一个最大的来加油就行了 灵感 ， 其实就是解决问题的感觉
     * @param target
     * @param startFuel
     * @param stations
     * @return
     */
    public int minRefuelStops2(int target , int startFuel , int[][] stations){
        PriorityQueue<int[]> maxY = new PriorityQueue<>((a,b)->b[1]-a[1]);
        int speed = 0;
        int allLength = 0;
        for (int a=0;a<stations.length;a++){
            allLength = stations[a][0];
            if(allLength>startFuel){
                if(maxY.isEmpty()){
                    return -1;
                }
                speed++;
                startFuel+= maxY.poll()[1];
                a--;
                continue;
            }
            maxY.add(stations[a]);
        }

        while(!maxY.isEmpty()&&startFuel<target){
            speed++;
            startFuel+= maxY.poll()[1];
        }
        return startFuel>=target?speed:-1;
    }
    /**
     * 很丑的动态规划
     * @param target
     * @param startFuel
     * @param stations
     * @return
     */
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        if(startFuel>=target){
            return 0;
        }
        int speed = 1;
        //第一次运行的时候如果在x位置加油的话，可以有多少油
        int[][] canGoto = new int[stations.length][stations.length];

        for(int a=0;a<stations.length;a++){
            if(stations[a][0]>startFuel){
                break;
            }
            canGoto[0][a] = startFuel+stations[a][1];
            if(canGoto[0][a]>=target){
                return speed;
            }
        }
        //穷举所有的步数 最先找到的就是命中的
        while(speed<=stations.length){
            //我们要寻找speed = 2 的步数 ， 就要穷举 speed=1 的情况
            for(int a=0;a<stations.length;a++){
                int maxLefth = canGoto[speed-1][a];
                //如果maxLefth == 0 表述走不到这里
                if(maxLefth == 0){
                    continue;
                }
                //依次遍历之后的状况找到当前位置下可以跑到的最大路径
                for(int b=a+1;b<stations.length;b++){
                    if(stations[b][0]>maxLefth){
                        break;
                    }
                    canGoto[speed][b] =Math.max(canGoto[speed][b], maxLefth+stations[b][1]);
                    if(canGoto[speed][b]>=target){
                        return speed+1;
                    }
                }
            }
            speed++;
        }
        return -1;
    }
    class Solution {
        public int minRefuelStops(int target, int startFuel, int[][] stations) {
            int N = stations.length;
            long[] dp = new long[N + 1];
            dp[0] = startFuel;
            for (int i = 0; i < N; ++i)
                for (int t = i; t >= 0; --t)
                    if (dp[t] >= stations[i][0])
                        dp[t+1] = Math.max(dp[t+1], dp[t] + (long) stations[i][1]);

            for (int i = 0; i <= N; ++i)
                if (dp[i] >= target) return i;
            return -1;
        }
    }

}
