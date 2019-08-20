package kyssion.leetcode.num401_450;

import java.util.Arrays;
import java.util.Comparator;

public class code435_无重叠区间 {

    public static void main(String[] args) {
        System.out.println(new code435_无重叠区间().eraseOverlapIntervals(
                new int[][]{ {1,2},{1,3},{1,6},{2,3},{2,4}, {3,4},{3,8},{4,6},{4,8},{7,10},{10,15},{11,24}
                ,{34,35},{36,38},{36,56},{40,50},{52,66},{78,80}}
        ));
//        System.out.println(new code435_无重叠区间().eraseOverlapIntervals(
//                new int[][]{
//                        {1,2},{2,4},{3,6},{3,5}
//                }
//        ));
    }

    /**
     * 使用左边限制的思路,有点慢
     * @param intervals
     * @return
     */
    public int eraseOverlapIntervals(int[][] intervals) {
        if(intervals.length==0){
            return 0;
        }
        boolean[] use = new boolean[intervals.length];
        Arrays.sort(intervals, (left, right) -> left[0]-right[0]>0?1:left[0]==right[0]?left[1]-right[1]:-1);
        for (int a=1;a<intervals.length;a++){
            int index = a-1;
            while(index>=0){
                if(use[index]){
                    index--;
                    continue;
                }
                if(intervals[a][0]<intervals[index][1]){
                    if(intervals[a][1]<=intervals[index][1]){
                        use[index] = true;
                        index--;
                    }else{
                        use[a] = true;
                        break;
                    }
                }else{
                    break;
                }
            }
        }
        int num = 0;
        for (boolean i : use){
            if(i){
                num++;
            }
        }
        return num;
    }


    /**
     * 使用右边的限制思路,其实下一个只是关心上一个的种植点 ,  因为头肯定比尾长
     * @param intervals
     * @return
     */
    public int eraseOverlapIntervals2(int[][] intervals) {
        if(intervals.length==0){
            return 0;
        }
        Arrays.sort(intervals,new Comparator<int[]>(){
            public int compare(int[] a,int[] b){
                return a[1]-b[1];
            }
        });
        int cnt = 1;
        int end = intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]>=end){
                end = intervals[i][1];
                cnt++;
            }
        }
        return intervals.length-cnt;
    }
}
