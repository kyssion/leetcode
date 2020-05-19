package leetcode.num351_400;

import java.util.HashMap;
import java.util.Map;

public class code361_炸弹人 {

    public static void main(String[] args) {
        Map<Short, String> map = new HashMap<>();
        for(short i = 0; i <100; i++) {
            map.put(i, String.valueOf(i));
            System.out.println(map.remove((short)(i-1)));
        }
        System.out.println(map.size());
    }

    public int maxKilledEnemies(char[][] grid){
        int[][] dp = new int[grid.length][grid[0].length];
        return 0;
    }
}
