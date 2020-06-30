package leetcode.num251_300;

import java.util.Arrays;
import java.util.PriorityQueue;

public class code253_会议室2 {

    public static void main(String[] args) {
        System.out.println(new code253_会议室2().minMeetingRooms2(
                new int[][]{
                        {0,30},{5,10},{15,20}
                }
        ));
    }

    /**
     * 对排序
     * @param intervals
     * @return
     */
    public int minMeetingRooms(int[][] intervals) {
        if(intervals.length==0){
            return 0;
        }
        Arrays.sort(intervals,(a,b)-> a[0]!=b[0]?a[0]-b[0]: a[1]-b[1]);
        PriorityQueue<Integer> classRom = new PriorityQueue<>();
        classRom.add(intervals[0][1]);
        for(int a=1;a<intervals.length;a++){
            if(classRom.peek()<=intervals[a][0]){
                classRom.poll();
            }
            classRom.add(intervals[a][1]);
        }
        return classRom.size();
    }


    /**
     * 尝试去掉优先队列用数组模拟
     * @param intervals
     * @return
     */
    public int minMeetingRooms2(int[][] intervals) {
        if(intervals.length==0){
            return 0;
        }
        Arrays.sort(intervals,(a,b)-> a[0]!=b[0]?a[0]-b[0]: a[1]-b[1]);
        int[] classRom = new int[intervals.length];
        int length = 0;
        int start = 0;
        classRom[length++] = intervals[0][1];
        for(int a=1;a<intervals.length;a++){
            if(classRom[start]<=intervals[a][0]){
                start++;
            }
            classRom[length++] = intervals[a][1];
            int item = length-1;
            while(item>start&&classRom[item]<classRom[item-1]){
                int now = classRom[item];
                classRom[item] = classRom[item-1];
                classRom[item-1] = now;
                item--;
            }
        }
        return length-start;
    }
}
