package leetcode.num451_500;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * 也是一种思维 ,
 */
public class code452_用最少数量的箭引爆气球_K {

    public static void main(String[] args) {
        System.out.println(new code452_用最少数量的箭引爆气球_K().findMinArrowShots(
                new int[][] {
                        {1, 2},
                        {4, 7},
                        {4, 6},
                        {3, 4},
                        {2, 2},
                        {1, 5},
                }
        ));
    }

    /**
     * 使用有限队列
     *
     * @param points
     * @return
     */
    public int findMinArrowShots(int[][] points) {
        if (points.length == 0) {
            return 0;
        }
        PriorityQueue<int[]> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(o -> o[0]));
        priorityQueue.addAll(Arrays.asList(points));
        int[] item = priorityQueue.poll();
        int allL = 1;
        int maxRight = item[1];
        while (!priorityQueue.isEmpty()) {
            item = priorityQueue.poll();
            if (item[0] > maxRight) {
                allL++;
                maxRight = item[1];
            } else {
                if (item[1] < maxRight) {
                    maxRight = item[1];
                }
            }
        }
        return allL;
    }

    /**
     * 从前到后思考 , 考研逻辑性
     * @param points
     * @return
     */
    public int findMinArrowShots2(int[][] points) {
        if (points.length == 0) {
            return 0;
        }
        Arrays.sort(points, (o1, o2) -> o1[1] - o2[1]);
        int maxRight = points[0][1];
        int allL = 1;
        for (int a = 1; a < points.length; a++) {
            if (maxRight < points[a][0]) {
                allL++;
                maxRight = points[a][1];
            } else {
                if (points[a][1] < maxRight) {
                    maxRight = points[a][1];
                }
            }
        }
        return allL;
    }

    /**
     * 从后向前思考更加符合贪心的逻辑
     * 有的时候更应该看清事情的本质
     * @param points
     * @return
     */
    public int findMinArrowShots3(int[][] points) {
        if (points.length==0) {return 0;}
        Arrays.sort(points,(o1, o2) -> o1[1]-o2[1]);
        int count = 1;
        int endNum = points[0][1];
        for (int a=0;a<points.length;a++) {
            if (points[a][0]>endNum){
                count++;
                endNum = points[a][1];
            }
        }
        return count;
    }
    private void sort(int[][] points, int start, int end) {
        if (start >= end) {
            return;
        }
        int left = start;
        int right = end;
        int midle = points[start][0];
        while (left < right) {
            while (left < right && points[right][0] >= midle) {
                right--;
            }
            exchange(points, left, right);
            while (left < right && points[left][0] < midle) {
                left++;
            }
            exchange(points, left, right);
        }
        sort(points, start, left - 1);
        sort(points, left + 1, end);
    }

    private void exchange(int[][] points, int left, int right) {
        int i = points[left][0];
        points[left][0] = points[right][0];
        points[right][0] = i;
        i = points[left][1];
        points[left][1] = points[right][1];
        points[right][1] = i;
    }
}
