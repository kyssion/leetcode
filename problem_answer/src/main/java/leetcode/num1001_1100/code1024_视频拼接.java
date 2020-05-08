package leetcode.num1001_1100;

import java.util.Arrays;
import java.util.Comparator;

public class code1024_视频拼接 {
    //贪心算法
    public int videoStitching(int[][] clips, int T){
        Arrays.sort(clips, Comparator.comparingInt(i -> i[0]));
        int speed = 0;
        for (int a=0;a<clips.length;a++){

        }
        return speed;
    }
}
