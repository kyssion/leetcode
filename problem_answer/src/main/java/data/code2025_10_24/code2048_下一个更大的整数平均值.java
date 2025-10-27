package data.code2025_10_24;

import java.util.*;

public class code2048_下一个更大的整数平均值 {
    public static void main(String[] args) {
//        System.out.println(new code2048_下一个更大的整数平均值().minMeetingRooms(new int[][]{
//                {0,30},{5,10},{15,20}
//        }));
        System.out.println(new code2048_下一个更大的整数平均值().totalMoney(20));
    }
    public int nextBeautifulNumber(int n) {
        List<Integer> num = getPNum();
        for(int i = 0;i<num.size();i++){
            if(num.get(i)>n){
                return num.get(i);
            }
        }
        return 1;
    }

    public int totalMoney(int n) {
        int time = n/7;
        int end = n%7;
        return time*28+7*(time)*(time-1)/2+(time+1+time+end)*(end)/2;
    }

    public int minMeetingRooms(int[][] intervals) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int ans = 0;
        Arrays.sort(intervals, (a,b)->a[0]-b[0]);
        for (int i = 0; i < intervals.length; i++) {
            if(pq.isEmpty() ||pq.peek()>intervals[i][0]) {
                pq.add(intervals[i][1]);
                ans++;
            }else{
                pq.poll();
                pq.add(intervals[i][1]);
            }
        }
        return ans;
    }

    private List<Integer> getPNum() {
       List<Integer> ans = new ArrayList<>();
       int[] numMap = new int[10];
       for (int i= 1;i<=9;i++){
           getAns(i,0,numMap,ans);
       }
       Collections.sort(ans);
        return ans;
    }

    private void getAns(int sum, int beforeIndex, int[] numMap, List<Integer> ans) {
        if(sum==0){
            buildArr(0,numMap,ans);
            return;
        }
        for (int i = beforeIndex+1;i<=9;i++){
            if(i<=sum){
                numMap[i]=i;
                getAns(sum-i,i, numMap, ans);
                numMap[i]=0;
                continue;
            }
            break;
        }
    }

    private void buildArr(int beforeNum , int[] numMap, List<Integer> ans) {
        boolean isFind=false;
        for(int i=0;i<numMap.length;i++){
            if(numMap[i]!=0){
                int p = beforeNum;
                isFind = true;
                numMap[i]--;
                buildArr(p*10+i,numMap,ans);
                numMap[i]++;
            }
        }
        if(!isFind){
            ans.add(beforeNum);
        }
    }

}
