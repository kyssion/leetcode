package leetcode;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

public class code1353_最多可以参加的会议数目 {
    public static void main(String[] args) {
        System.out.println(new code1353_最多可以参加的会议数目().maxValue(
                new int[][]{
                        {1,2,4},
                        {3,4,3},
                        {2,3,1},
                },3
        ));
    }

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
}
