package leetcode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class code3342_到达最后一个房间的最少时间II {
    class Item {
        public Item(int x, int y , int v , int speed){
            this.x = x;
            this.y = y;
            this.v = v;
            this.speed = speed;
        }
        int x;
        int y;
        int v;
        int speed;
    }
    public int minTimeToReach(int[][] moveTime) {
        int[][] dis = new int[moveTime.length][moveTime[0].length];// 标记这个房间是否被记录
        PriorityQueue<Item> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.v)); // 每次进入的数据
        pq.add(new Item(0,0,0,2));
        int time = 0;
        while(true){

        }
    }
}
