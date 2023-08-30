package leetcode.num51_100;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * 给出一个区间的集合，请合并所有重叠的区间。
 * <p>
 * 示例 1:
 * <p>
 * 输入: [[1,3],[2,6],[8,10],[15,18]]
 * 输出: [[1,6],[8,10],[15,18]]
 * 解释: 区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6].
 * 示例 2:
 * <p>
 * 输入: [[1,4],[4,5]]
 * 输出: [[1,5]]
 * 解释: 区间 [1,4] 和 [4,5] 可被视为重叠区间。
 */
public class code56_合并区间 {


    public int[][] merge(int[][] intervals) {

        if (intervals.length == 0 || intervals[0].length != 2) {
            return intervals;
        }

        Arrays.sort(intervals, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                if (o1[0] < o2[0]) {
                    return -1;
                } else if (o1[0] == o2[0]) {
                    return o1[1] - o2[1];
                } else {
                    return 1;
                }
            }
        });

        int index = 0;
        int left = intervals[0][0];
        int right = intervals[0][1];
        for (int a = 0; a < intervals.length; a++) {
            if (intervals[a][0] <= right && intervals[a][1] > right) {
                right = intervals[a][1];
            } else if (intervals[a][0] > right) {
                intervals[index][0] = left;
                intervals[index][1] = right;
                left = intervals[a][0];
                right = intervals[a][1];
                index++;
            }
        }
        intervals[index][0] = left;
        intervals[index][1] = right;
        int[][] item = new int[index + 1][2];
        for (int a = 0; a <= index; a++) {
            item[a][0] = intervals[a][0];
            item[a][1] = intervals[a][1];
        }
        return item;
    }

    /**
     * todo 一个记号 - 类似括号匹配
     * 这里记一下思路吧,就是把所有的左边和右边全部都压平到一个数轴上
     * 然后只要定义一个边界就行了,如果左侧的边界超过了右侧的边界,就表示这个闭环已经形成了
     * @param intervals
     * @return
     */
    public int[][] merge2(int[][] intervals) {
        int m = intervals.length;
        if (m == 0 || m == 1)
            return intervals;
        int[][] temp = new int[m][2];
        // 分别将左右区间拿出来，进行排序
        int[] left = new int[m];
        int[] right = new int[m];
        for (int i = 0; i < intervals.length; i++) {
            left[i] = intervals[i][0];
            right[i] = intervals[i][1];
        }
        Arrays.sort(left);
        Arrays.sort(right);
        int pre = 0;
        for (int i = 0, start = 0; i < m; i++) {
            if (i == m - 1 || left[i + 1] > right[i]) {
                temp[pre][0] = left[start];
                temp[pre][1] = right[i];
                pre++;
                start = i + 1;
            }
        }
        int[][] ans = new int[pre][2];
        for (int i = 0; i < pre; i++) {
            ans[i][0] = temp[i][0];
            ans[i][1] = temp[i][1];
        }
        return ans;
    }
    public static void main(String[] args) {
//        System.out.println(Arrays.deepToString(new code56_合并区间().merge4(
//                new int[][]{
//                        {1, 1},
//                        {1, 2},
//                        {1, 3},
//                        {1, 4},
//                        {1, 5},
//                        {1, 6},
//                }
//        )));
        System.out.println(Arrays.deepToString(new code56_合并区间().merge4(
                new int[][]{
                        {1, 3},
                        {2, 6},
                        {8, 10},
                        {15, 18}
                }
        )));
        System.out.println(Arrays.deepToString(new code56_合并区间().merge4(
                new int[][]{
                        {1, 4},
                        {0, 5},
                }
        )));
    }

    public int[][] merge3(int[][] intervals) {
        Arrays.sort(intervals, (int[] a, int[] b) ->{
            return a[1]==b[1]?a[0]-b[0]:a[0]==b[0]?a[1]-b[1]:a[0]-b[0];
        });
        List<Integer[]> ans = new ArrayList<>();
        int before = intervals[0][0];
        int end = intervals[0][1];
        for (int a=1;a<intervals.length;a++){
            if(intervals[a][0]>end){
                ans.add(new Integer[]{before, end});
                before = intervals[a][0];
                end = intervals[a][1];
            }else{
                end = Math.max(end , intervals[a][1]);
            }
        }
        ans.add(new Integer[]{before, end});
        int[][] ansArr = new int[ans.size()][2];
        for (int a=0;a<ans.size();a++){
            ansArr[a][0] = ans.get(a)[0];
            ansArr[a][1] = ans.get(a)[1];
        }
        return ansArr;
    }

    // 使用括号匹配的思路， 把数据亚平到数据中
    public int[][] merge4(int[][] intervals) {
        int m = intervals.length;
        if (m == 0 || m == 1)
            return intervals;
        int[][] temp = new int[m][2];
        // 分别将左右区间拿出来，进行排序
        int[] left = new int[m];
        int[] right = new int[m];
        for (int i = 0; i < intervals.length; i++) {
            left[i] = intervals[i][0];
            right[i] = intervals[i][1];
        }
        Arrays.sort(left);
        Arrays.sort(right);
        int pre = 0;

        int[][] ans = new int[pre][2];
        for (int i = 0; i < pre; i++) {
            ans[i][0] = temp[i][0];
            ans[i][1] = temp[i][1];
        }
        return ans;
    }
}
