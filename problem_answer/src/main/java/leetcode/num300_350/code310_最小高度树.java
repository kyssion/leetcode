package leetcode.num300_350;

import java.util.ArrayList;
import java.util.List;

public class code310_最小高度树 {

    public static void main(String[] args) {
        System.out.println(new code310_最小高度树().findMinHeightTrees(
                6, new int[][] {{0, 3}, {1, 3}, {2, 3}, {4, 3}, {5, 4}}
        ));
    }

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        int[] speed = new int[n];
        for (int a = 0; a < edges.length; a++) {
            speed[edges[a][0]]++;
            speed[edges[a][1]]++;
        }
        int[] deleteStatue = new int[n];
        int length = 0;
        while (true) {
            length = 0;
            for (int a = 0; a < speed.length; a++) {
                if (speed[a] == 1) {
                    deleteStatue[length++] = a;
                }
            }
            for (int a = 0; a < edges.length; a++) {
                for (int b = 0; b < deleteStatue.length; b++) {
                    if (edges[a][0] == speed[b]) {

                    } else if (edges[a][1] == speed[b]) {

                    }
                }
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int a = 0; a < length; a++) {
            ans.add(deleteStatue[a]);
        }
        return ans;
    }
}
