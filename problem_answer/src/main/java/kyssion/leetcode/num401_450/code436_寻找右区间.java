package kyssion.leetcode.num401_450;

import java.util.*;

public class code436_寻找右区间 {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new code436_寻找右区间().findRightInterval(
                new int[][]{{1, 4}, {2, 3}, {3, 4},{4,5},{5,6}}
        )));
    }

    /**
     * 其实这道题可以使用map来实现的,我先使用map来实现
     * @param intervals
     * @return
     */

    public int[] findRightInterval(int[][] intervals) {
        int[][] indexArr = new int[intervals.length][2];
        for (int a=0;a<intervals.length;a++){
            indexArr[a][0] = intervals[a][0];
            indexArr[a][1] = a;
        }

        Arrays.sort(indexArr, Comparator.comparingInt(left -> left[0]));
        int[] ans = new int[intervals.length];
        for (int a=0;a<intervals.length;a++){
            ans[a] =getIndex(indexArr,intervals[a][1]);
        }
        return ans;
    }

    private int getIndex(int[][] intervals, int i) {
        int left = 0;
        int right =  intervals.length;
        while(left<right){
            int midle = (left+right)>>1;
            if(intervals[midle][0]>i){
                right = midle-1;
            }else if(intervals[midle][0]<i){
                left = midle+1;
            }else{
                return intervals[midle][1];
            }
        }
        if(left>=intervals.length||left<0){
            return -1;
        }else{
            return intervals[left][0]>=i?intervals[left][1]:intervals[left][1]+1;
        }
    }



    public int[] findRightInterval2(int[][] intervals) {
        List<int[]> list=new ArrayList<>();
        for (int i=0;i<intervals.length;i++) {
            list.add(new int[]{intervals[i][0],intervals[i][1],i});
        }
        list.sort(Comparator.comparingInt(o -> o[0]));
        int[] res=new int[intervals.length];
        for (int i=0;i<intervals.length;i++) {
            res[i]=find(intervals[i][1],list);
        }
        return res;
    }

    private static int find(int key, List<int[]> list) {
        int left=0,right=list.size()-1;
        while (left<right) {
            int mid=(left+right)/2;
            if(list.get(mid)[0]<key)
            {
                left=mid+1;
            }
            else right=mid;
        }
        if(list.get(left)[0]<key)return -1;
        return list.get(left)[2];
    }
}
