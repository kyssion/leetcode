package leetcode;

public class code3439_重新安排会议得到最多空余时间I {
    public static void main(String[] args) {
        new code3439_重新安排会议得到最多空余时间I()
                .maxFreeTime(21, 1, new int[]{7,10,16}, new int[]{10,14,18});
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
        int right = 1;
        int now =mapData[0];
        int ans = mapData[0];
        while(right<mapData.length){
            if(right-left<=k){
                now = now+mapData[right];
            }else{
                now = now-mapData[left++]+mapData[right];
            }
            ans = Math.max(ans,now);
            right++;
        }
        return ans;
    }
}
