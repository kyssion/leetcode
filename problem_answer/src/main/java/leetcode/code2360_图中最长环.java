package leetcode;

import java.util.Arrays;

public class code2360_图中最长环 {
    public static void main(String[] args) {
        System.out.println(new code2360_图中最长环().longestCycle(new int[]{1,2,0,4,5,6,7,8,2}));
    }

    // todo 这题的核心点其实是要想一个办法优化事件, 我们只是需要差值所以具体
    public int longestCycleV3(int[] edges) {
        int n = edges.length;
        int[] label = new int[n];
        int current_label = 0, ans = -1;
        for (int i = 0; i < n; ++i) {
            if (label[i] != 0) {
                continue;
            }
            // todo 就是这里很巧妙的通过时间的多少来判断了是否是新的还是老的
            int pos = i, start_label = current_label;
            while (pos != -1) {
                ++current_label;
                // 如果遇到了已经遍历过的节点
                if (label[pos] != 0) {
                    // 如果该节点是这一次 i 循环中遍历的，说明找到了新的环，更新答案
                    if (label[pos] > start_label) {
                        ans = Math.max(ans, current_label - label[pos]);
                    }
                    break;
                }
                label[pos] = current_label;
                pos = edges[pos];
            }
        }
        return ans;
    }

    public int longestCycle(int[] edges) {
        int ans = -1;
        int[] findMap = new int[edges.length];
        int[] indexMap = new int[edges.length];
        int index = 0;
        for (int i = 0; i < edges.length; i++) {
            if(edges[i] == -1) {
                continue;
            }
            int nextIndex = i ;
            int speed = 0;
            while(nextIndex != -1) {
                if(findMap[nextIndex] != 0&& findMap[nextIndex] < speed) {
                    ans = Math.max(ans,speed - findMap[nextIndex]+1);
                    break;
                }
                speed++;
                indexMap[index++] = nextIndex;
                findMap[nextIndex] = speed;
                int beforeIndex = nextIndex;
                nextIndex = edges[nextIndex];
                edges[beforeIndex] = -1;
            }
            while(index>0){
                findMap[indexMap[index--]] = 0;
            }
        }
        return ans;
    }


    // 没懂为啥会超时 ...
    public int longestCycleV2(int[] edges) {
        int ans = -1;
        for (int i = 0; i < edges.length; i++) {
            ans = Math.max(ans, findItem(i, edges));
        }
        return ans;
    }
    public  int findItem(int i, int[] edges) {
        int nextIndex = edges[i];
        if(nextIndex == -1) return -1;
        int[] indexMap = new int[edges.length];
        int speed = 1;
        edges[i] = -1;
        indexMap[i] = speed;
        while(nextIndex != -1) {
            if(indexMap[nextIndex] != 0) {
                return speed - indexMap[nextIndex]+1;
            }
            speed++;
            indexMap[nextIndex] = speed;
            int beforeIndex = nextIndex;
            nextIndex = edges[nextIndex];
            edges[beforeIndex] = -1;
        }
        return -1;
    }
}
