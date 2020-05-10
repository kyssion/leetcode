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
        //id 起始位置从小开始排序 , 终止事件从大开始排序
        Arrays.sort(clips, (i,j)->i[0]!=j[0]?i[0]-j[0]:j[1]-i[1]);
        //时间不从0 开始直接异常
        if(clips[0][0]!=0){
            return -1;
        }

        //选择第一个
        int speed = 1;
        int index=1;

        //已经加入的元素
        int before = 0;
        //下一个待加入的
        int will = 0;

        boolean nextStart=true;

        while(index<clips.length&&clips[before][1]<T){
            if(clips[index][0]==clips[will][0]){
                index++;
                continue;
            }
            if(clips[index][0]<=clips[before][1]){
                if(clips[index][1]>clips[will][1]){
                    will=index;
                }
                if(nextStart){
                    speed++;
                    nextStart=false;
                }
            }else{
                if(will!=before){
                    before=will;
                    nextStart=true;
                }else{
                    return -1;
                }
            }
            index++;
        }
        return clips[will][1]<T? -1 : speed;
    }
}
