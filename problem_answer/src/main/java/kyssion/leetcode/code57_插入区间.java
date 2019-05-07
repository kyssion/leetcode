package kyssion.leetcode;

/**
 * 给出一个无重叠的 ，按照区间起始端点排序的区间列表。
 * <p>
 * 在列表中插入一个新的区间，你需要确保列表中的区间仍然有序且不重叠（如果有必要的话，可以合并区间）。
 * <p>
 * 示例 1:
 * <p>
 * 输入: intervals = [[1,3],[6,9]], newInterval = [2,5]
 * 输出: [[1,5],[6,9]]
 * 示例 2:
 * <p>
 * 输入: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
 * 输出: [[1,2],[3,10],[12,16]]
 * 解释: 这是因为新的区间 [4,8] 与 [3,5],[6,7],[8,10] 重叠。
 */
public class code57_插入区间 {
    public static void main(String[] args) {
        System.out.println(new code57_插入区间().insert(
                new int[][]{
                        {1, 2},
                        {3, 5},
                        {6, 7},
                        {8, 10},
                        {12, 16}},
                new int[]{
                        4, 9
                }
        ));
    }

    public int[][] insert(int[][] intervals, int[] newInterval) {
        int left = find(intervals, newInterval[0]);
        int right = find(intervals, newInterval[1]);
        return intervals;
    }

    private int find(int[][] intervals, int item) {
        int left = 0;
        int right = intervals.length - 1;
        int[] iii = null;
        while (left <= right) {
            int midle = (left + right) >> 1;
            iii = intervals[midle];
            if (iii[0] <= item && iii[1] >= item) {
                return midle;
            }

            if (iii[0] > item) {
                right = midle - 1;
            } else {
                left = midle + 1;
            }
        }
        if (intervals[left][0] > item) {
            return left;
        } else {
            return left + 1;
        }
    }
}
