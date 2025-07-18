package leetcode;

import leetcode.util.ListNode;
import leetcode.util.TreeNode;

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


    // todo 这个思维要记录一下， 从前往后打标 ， 然后从后往前 ，两次记录然后最后算最终值
    class Solution {
        public int maxFreeTime(int eventTime, int[] startTime, int[] endTime) {
            int n = startTime.length;
            boolean[] q = new boolean[n];
            for (int i = 0, t1 = 0, t2 = 0; i < n; i++) {
                if (endTime[i] - startTime[i] <= t1) {
                    q[i] = true;
                }
                t1 = Math.max(t1, startTime[i] - (i == 0 ? 0 : endTime[i - 1]));

                if (endTime[n - i - 1] - startTime[n - i - 1] <= t2) {
                    q[n - i - 1] = true;
                }
                t2 = Math.max(t2, (i == 0 ? eventTime : startTime[n - i]) - endTime[n - i - 1]);
            }

            int res = 0;
            for (int i = 0; i < n; i++) {
                int left = i == 0 ? 0 : endTime[i - 1];
                int right = i == n - 1 ? eventTime : startTime[i + 1];
                if (q[i]) {
                    res = Math.max(res, right - left);
                } else {
                    res = Math.max(res, right - left - (endTime[i] - startTime[i]));
                }
            }
            return res;
        }
    }


    public int countDays(int days, int[][] meetings) {
        int ans = 0;
        Arrays.sort(meetings, (a,b)->a[0]==b[0]?a[1]-b[1]:a[0]-b[0]);
        int right = 0;
        for(int i=0;i<meetings.length;i++){
            if(meetings[i][0]>right){
                ans =ans + meetings[i][0]-right-1;
                right = meetings[i][1];
            }else{
                right = Math.max(right,meetings[i][1]);
            }
        }
        ans = ans + days-right;
        return ans;
    }


    private void fill(List<List<Integer>> leftArr, List<List<Integer>> rightArr, int i) {

    }
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);
        int ans = 0;
        for(int i=trainers.length-1,j=players.length-1;i>=0;i++){
            while(j>=0&&players[j]>trainers[i]){
                j--;
            }
            if(j>=0){
                ans++;
                j--;
            }
        }
        return ans;
    }
    public boolean isValid(String word) {
        if(word.length()<3){
            return false;
        }
        int y = 0;
        int f = 0;
        for(char i : word.toCharArray()){
            if(!(i<='9'&&i>='0'||i<='Z'&&i>='A'||i<='z'&&i>='a')){
                return false;
            }
            if(i=='a'||i=='e'||i=='i'||i=='o'||i=='u'||i=='A'||i=='E'||i=='I'||i=='O'||i=='U'){
                y++;
            }else{
                f++;
            }
        }
        return y>0&&f>0;
    }


    public int maximumLength2(int[] nums, int k) {
        int[][] yBefore = new int[nums.length][k];
        int ans =0;
        for (int i=0;i<nums.length;i++){
            for(int j=0;j<k;j++){
                yBefore[i][j] = 1;
            }
            for(int j = 0;j<i;j++){
                int y = (nums[i]+nums[j])%k;
                yBefore[i][y] = Math.max(yBefore[i][y],yBefore[j][y]+1);
                ans = Math.max(ans,yBefore[i][y]);
            }
        }
        return ans;
    }

    // 可以通过同于方法来解决
    public int maximumLength(int[] nums, int k) {
        int[][] kItem = new int[k][k]; // 第一维 表示 这个数值和k的摸 ， 第二维 表示 序列的长度
        int ans =0;
        for(int i=0;i<nums.length;i++){
            int mod = nums[i]%k;
            for(int j=0;j<k;j++){
                int index = j>mod?j-mod:k-mod+j;
                kItem[mod][j] = Math.max(kItem[mod][j],kItem[index][j]+1);
                ans = Math.max(ans,kItem[mod][j]);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(new code1353_最多可以参加的会议数目().lengthOfLongestSubsequence(ListNode.toArr(new Integer[]{1,2,3,4,5}),9));
    }

    public int lengthOfLongestSubsequence(List<Integer> nums, int target) {
        int[] ans = new int[target+1];
        for(int i=0;i<nums.size();i++){
            int[] newAns = new int[target+1];
            int num = nums.get(i);
            for(int j=0;j<=target;j++){
                if(num>j){
                    newAns[j] = ans[j];
                    continue;
                }
                if(j==num){
                    newAns[j] =Math.max(ans[j],1);
                    continue;
                }
                int find = j-num;
                newAns[j] = Math.max(ans[j],ans[find]==0?0:ans[find]+1);
            }
            ans = newAns;
        }
        return ans[target]==0?-1:ans[target];
    }
}
