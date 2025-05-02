package leetcode.num801_850;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class code826_安排工作以达到最大收益 {
    public static void main(String[] args) {
        System.out.println(new code826_安排工作以达到最大收益().maxProfitAssignment(
                new int[]{66,1 ,28,73,53,35,45,60,100,44,59,94,27,88,7 ,18,83,18,72,63},
                new int[]{66,20,84,81,56,40,37,82,53 ,45,43,96,67,27,12,54,98,19,47,77},
                new int[]{61,33,68,38,63,45,1,10,53,23,66,70,14,51,94,18,28,78,100,16}
        ));
    }

    public int maxProfitAssignmentV2(int[] difficulty, int[] profit, int[] worker) {

        Integer[] diff = new Integer[difficulty.length];
        for (int i = 0; i < diff.length; i++) {
            diff[i] = i;
        }
        // 关键是这里 todo 这里使用排序的方法 , 记录了从小打大的下表
        Arrays.sort(diff, (i, j) -> difficulty[i] - difficulty[j]);
        Arrays.sort(worker);
        int max_pro = 0;
        int left = 0;
        int ans = 0;
        for (int i = 0; i < worker.length; i++) {
            while (left < diff.length && difficulty[diff[left]] <= worker[i]) {
                max_pro = Math.max(max_pro, profit[diff[left]]);
                left++;
            }
            ans += max_pro;

        }
        return ans;

    }
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        int[] map = new int[10001];
        int[] i = new int[]{66,1 ,28,73,53,35,45,60,100,44,59,94,27,88,7 ,18,83,18,72,63};
        Arrays.sort(i);
        for (int a=0;a<difficulty.length;a++){
            map[difficulty[a]] = Math.max(profit[a], map[difficulty[a]]);
        }
        for (int a=0,before=0;a<map.length;a++){
            if(map[a]<before){
                map[a] = before;
            }else{
                before = map[a];
            }
        }
        int ans =0;
        for (int a=0;a<worker.length;a++){
            ans  = ans+map[worker[a]];
        }
        return ans;
    }
}
