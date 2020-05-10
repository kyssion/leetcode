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
        Arrays.sort(clips, (i,j)->i[0]!=j[0]?i[0]-j[0]:j[1]-i[1]);
        if(clips[0][0]!=0){
            return -1;
        }
        int start = 1,before = 0;
        int speed = 1;
        while(start<clips.length&&clips[start][1]<T){

        }
        return -1;
    }
}
