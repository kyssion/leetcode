package leetcode.num201_250;

public class code210_课程表2 {
    // 拓扑排序 打表优化
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] item = new int[numCourses];
        boolean[] learned = new boolean[numCourses];
        int[] ans = new int[numCourses];
        int index = 0;
        for (int a = 0; a < prerequisites.length; a++) {
            item[prerequisites[a][0]]++;
        }
        while (numCourses > 0) {
            boolean findNeed = false;
            for (int a = 0; a < item.length; a++) {
                if (!learned[a] && item[a] == 0) {
                    learned[a] = true;
                    ans[index++] = a;
                    numCourses--;
                    findNeed = true;
                    for (int b = 0; b < prerequisites.length; b++) {
                        if (prerequisites[b][1] == a) {
                            item[prerequisites[b][0]]--;
                        }
                    }
                }
            }
            if (!findNeed) {
                return new int[0];
            }
        }
        return ans;
    }
}
