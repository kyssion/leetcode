package leetcode.num1001_1100;

import java.util.Arrays;
import java.util.Comparator;

public class code1024_视频拼接 {

    public static void main(String[] args) {
        System.out.println(new code1024_视频拼接().videoStitching(
                new int[][]{{0,1},{6,8},{0,2},{5,6},{0,4},{0,3},{6,7},{1,3},{4,7},{1,4},{2,5},{2,6},{3,4},{4,5},{5,7},{6,9}}
                ,9
        ));
    }

    //贪心算法
    public int videoStitching(int[][] clips, int T){
        Arrays.sort(clips, Comparator.comparingInt(i -> i[0]));
        int speed = 1,before = 0,now=0;
        for (int a=1;a<clips.length;a++){
            if(clips[now][1]>=T){
                break;
            }
            if(clips[a][0]>=clips[before][1]){
                speed++;before = now;now = a;
            }else{
                if(clips[a][1]>clips[now][1]){
                    now=a;
                }
            }
        }
        return before!=now?speed+1:speed;
    }
}
