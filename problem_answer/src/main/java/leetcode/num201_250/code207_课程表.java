package leetcode.num201_250;

public class code207_课程表 {
    private boolean[] isCan;

    public static void main(String[] args) {
        System.out.println(new code207_课程表().canFinish(12, new int[][]{
                {1, 2}, {2, 3}, {3, 4}, {4, 5}, {4, 6}, {4, 7}, {0, 1}, {0, 2},{7,0}
        }));
    }

    // 拓扑排序
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] item = new int[numCourses];
        boolean[] learned = new boolean[numCourses];
        for (int a = 0; a < prerequisites.length; a++) {
            item[prerequisites[a][0]]++;
        }
        while (numCourses > 0) {
            boolean findNeed = false;
            for (int a = 0; a < item.length; a++) {
                if (!learned[a] && item[a] == 0) {
                    learned[a] = true;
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
                return false;
            }
        }
        return true;
    }
}
