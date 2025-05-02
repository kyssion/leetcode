package leetcode;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class code2071_你可以安排最多的任务数目 {
    public static void main(String[] args) {
        //5,6,7,8,9,10,11,12,13,14
        //1,2,3,4,5,6 ,7 ,8 ,9 ,10
        System.out.println( new code2071_你可以安排最多的任务数目().maxTaskAssign(
                new int[]{5,6,7,8,9,10,11,12,13,14}, new int[]{1,2,3,4,5,6,7,8,9,10}, 5,4
        ));
    }


    // todo 后面遇到再说 , 像这种找答案的问题, 有一种思路是假设K值然后逼近他 . 最近学会了两个思路 一个是数学公式转化 , 一个是这个逼近
    public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
        int n = tasks.length, m = workers.length;
        Arrays.sort(tasks);
        Arrays.sort(workers);
        int left = 1, right = Math.min(m, n), ans = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (check(tasks, workers, pills, strength, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    // 检查是否可以在mid个任务中使用pills和strength
    private boolean check(int[] tasks, int[] workers, int pills, int strength, int mid) {
        int p = pills;
        int m = workers.length;
        Deque<Integer> ws = new ArrayDeque<>();
        int ptr = m - 1;
        // 从大到小枚举每一个任务
        for (int i = mid - 1; i >= 0; --i) {
            while (ptr >= m - mid && workers[ptr] + strength >= tasks[i]) {
                ws.addFirst(workers[ptr]);
                --ptr;
            }
            if (ws.isEmpty()) {
                return false;
            } else if (ws.getLast() >= tasks[i]) {
                // 如果双端队列中最大的元素大于等于 tasks[i]
                ws.pollLast();
            } else {
                if (p == 0) {
                    return false;
                }
                --p;
                ws.pollFirst();
            }
        }
        return true;
    }


    // 算法 ,  一种思路 完成k个任务的方法是
    public int maxTaskAssignV2(int[] tasks, int[] workers, int pills, int strength) {
        Arrays.sort(tasks);
        Arrays.sort(workers);
        int ans = 0;
        int[] workersTasks = new int[workers.length];
        boolean[] workersUse = new boolean[workers.length];
        boolean[] workersUsePills = new boolean[workers.length];
        int wI = 0;
        int taskI = 0;
        int workersI = 0;

        int index1 = 0; // 表示不使用药物的搜索范围
        int index2 = 0; // 表示使用药物的范围

        // 贪心, 尽可能的利用好药 , 方法就是让最小的值吃药去完成最大的任务
        while(true){
            while(index1<workers.length&&workers[index1]<tasks[taskI]){
                index1++;
            }
            if(index1<workers.length){
                ans++;
                workersTasks[wI] = taskI;
                workersUse[wI] = true;
                workersUsePills[wI] = false;
                continue;
            }
            // 嗑药
            if(pills==0){
                break;
            }
            pills--;

        }
        return ans;
    }


    public int maxTaskAssignError(int[] tasks, int[] workers, int pills, int strength) {
        Arrays.sort(tasks);
        Arrays.sort(workers);
        int ans = 0;
        // 贪心, 尽可能的利用好药 , 方法就是让最小的值吃药去完成最大的任务
        int w = 0;
        int t = 0;
        int[] stask = new int[tasks.length];
        int index = 0;
        while(w<workers.length&&pills>0){
            int nowMax = workers[w]+strength;
            // 找到比吃药大的最小值
            while(t<tasks.length&&(tasks[t]==-1||tasks[t]<=nowMax)){
                stask[index++] = t;
                t++;
            }
            if(index==0){ // 最小值都比期望的最大值大可以忽略了
                continue;
            }else{
                tasks[stask[--index]] = -1;
                pills--;
                ans++;
                workers[w]=-1;
            }
            w++;
        }
        w = workers.length-1;
        t = tasks.length-1;
        while(t>=0&&w>=0){
            if(workers[w]==-1){
                w--;
                continue;
            }
            if(tasks[t]==-1){
                t--;
                continue;
            }
            if(workers[w]>=tasks[t]){
                ans++;
                w--;
                t--;
            }else{
                t--;
            }
        }
        return ans;
    }
}
