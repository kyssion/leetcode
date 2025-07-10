package leetcode;

import java.util.*;

public class code1353_最多可以参加的会议数目 {
//    public static void main(String[] args) {
//        System.out.println(new code1353_最多可以参加的会议数目().maxValue(
//                new int[][]{
//                        {1,2,4},
//                        {3,4,3},
//                        {2,3,1},
//                },3
//        ));
//    }

    // todo 这题还可以用并查集
    public int maxEvents(int[][] events){
        Arrays.sort(events,(x,y)-> x[0]!=y[0]?x[0]-y[0]:x[1]-y[1]);
        Queue<Integer> queue = new PriorityQueue<>();
        int ans = 0;
        int index= 0;
        for(int i=1;i<=100000;i++){
            while(!queue.isEmpty() && queue.peek()<i){
                queue.poll();
            }
            while(events[index][0]<=i){
                queue.add(events[index][1]);
                index++;
            }
            if(!queue.isEmpty()){
                queue.poll();
                ans++;
            }
        }
        return ans;
    }

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int[][] ans = new int[obstacleGrid.length][obstacleGrid[0].length];
        for(int a=0;a<obstacleGrid.length;a++){
            for(int b=0;b<obstacleGrid[a].length;b++){
                if(a==0){
                    if(obstacleGrid[a][b]==1){
                        ans[a][b] = 0;
                    }else{
                        ans[a][b] = b==0?1:ans[a][b-1];
                    }
                }else{
                    if(obstacleGrid[a][b]==1){
                        ans[a][b] = 0;
                    }else{
                        ans[a][b] = b==0?ans[a-1][b]:ans[a-1][b]+ans[a][b-1];
                    }
                }
            }
        }
        return ans[obstacleGrid.length-1][obstacleGrid[0].length-1];
    }


    public int maxValue(int[][] events, int k) {
        Arrays.sort(events,(x,y)-> x[1]!=y[1]?x[1]-y[1]:x[0]-y[0]);
        int[] before = new int[events.length];
        for(int i=0;i<events.length;i++){
            before[i] = findLittleOne(events,0,i,events[i][0]);
        }
        int[][] dp = new int[k][events.length];
        for(int i=0;i<k;i++){
            for(int j = 0;j<events.length;j++){
                if(i==0){
                    if(j==0){
                        dp[i][j] = events[j][2];
                    }else{
                        dp[i][j] = Math.max(dp[i][j-1],events[j][2]);
                    }
                }else{
                    if(j==0){
                        dp[i][j] = events[j][2];
                    }else{
                        int beforeIndex = before[j];
                        dp[i][j] = Math.max(dp[i][j-1],events[j][2]+(beforeIndex>=0?dp[i-1][beforeIndex]:0));
                    }
                }
            }
        }
        int ans = 0;
        for(int i=0;i<events.length;i++){
            ans = Math.max(ans,dp[k-1][i]);
        }
        return ans;
    }
    public int findLittleOne(int[][] events,int start,int end,int k){
        while(start<end){
            int mid = (start+end)>>1;
            if(events[mid][1]>=k){
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        if(events[start][1]>=k){
            start--;
        }
        return start;
    }
    public int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
        int length = startTime.length;
        if(startTime[0]==0){
            length--;
        }
        if(endTime[endTime.length-1]!=eventTime){
            length++;
        }
        int[] mapData = new int[length];
        int before = 0;
        int index = 0;
        if(startTime[0]==0){
            before = endTime[0];
            index++;
        }
        int mapIndex = 0;
        while(index<startTime.length){
            mapData[mapIndex++] = startTime[index]-before;
            before = endTime[index];
            index++;
        }
        if(endTime[endTime.length-1]!=eventTime){
            mapData[mapIndex] = eventTime-endTime[endTime.length-1];
        }
        int left = 0;
        int right = 0;
        int now =0;
        int ans = 0;
        while(right<mapData.length){
            if(right-left<=k){
                now = now+mapData[right];
            }else{
                left++;
                now = now-mapData[left]+mapData[right];
            }
            ans = Math.max(ans,now);
            right++;
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(new code1353_最多可以参加的会议数目().maxFreeTime(5,new int[]{1,3},new int[]{2,5}));
    }

    public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
        // 保留三位最大最小的
        int[][] maxArr = new int[3][2];
        for (int i=0,before = 0;i<=startTime.length;i++){
            int tryIndex = 0;
            int nowNum =i==startTime.length?eventTime-before: startTime[i]-before;
            int nowIndex = i;
            while(tryIndex<3){
                if(nowNum>maxArr[tryIndex][0]){
                    int nextNum = maxArr[tryIndex][0];
                    int nextIndex = maxArr[tryIndex][1];
                    maxArr[tryIndex][0] = nowNum;
                    maxArr[tryIndex][1] = nowIndex;
                    nowNum = nextNum;
                    nowIndex = nextIndex;
                }
                tryIndex++;
            }
            before = i==startTime.length?0:endTime[i];
        }

        int ans = 0;
        for(int i=0;i<endTime.length;i++){
            int z= endTime[i]-startTime[i];
            int leftZ = i==0? startTime[i]:startTime[i]-endTime[i-1];
            int rightZ = i==endTime.length-1?eventTime-endTime[i]:startTime[i+1]-endTime[i];
            ans = Math.max(ans,leftZ+rightZ);
            for(int j=0;j<3;j++){
                if(maxArr[j][1]==i || maxArr[j][1]==i+1 || maxArr[j][0]<z){
                    continue;
                }
                ans = Math.max(ans,z+leftZ+rightZ);
            }
        }
        return ans;
    }
}
