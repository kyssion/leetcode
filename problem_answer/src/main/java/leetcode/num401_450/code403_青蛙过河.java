package leetcode.num401_450;

import java.util.HashMap;
import java.util.Map;

public class code403_青蛙过河 {
    public boolean canCross(int[] stones) {
        Map<Integer, Integer> index = new HashMap<>();
        for(int a=0;a<stones.length;a++){
            index.put(stones[a],a);
        }
        boolean[][] map = new boolean[2001][2001];
        map[0][1] = true;
        for(int a=1;a<stones.length;a++){
            for(int b=0;b<=a;b++){

            }
        }
        return false;
    }
}
