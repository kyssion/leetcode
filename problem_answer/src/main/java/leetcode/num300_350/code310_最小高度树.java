package leetcode.num300_350;

import java.util.ArrayList;
import java.util.List;

public class code310_最小高度树 {

    public static void main(String[] args) {
        System.out.println(new code310_最小高度树().findMinHeightTrees(
                6, new int[][]{{0, 3}, {1, 3}, {2, 3}, {4, 3}, {5, 4}}
        ));
        System.out.println(new code310_最小高度树().findMinHeightTrees(
                4, new int[][]{{1, 0}, {1, 2}, {1, 3}}
        ));
    }

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        int[] speed = new int[n];
        for (int a = 0; a < edges.length; a++) {
            speed[edges[a][0]]++;
            speed[edges[a][1]]++;
        }
        int[] deleteStatue = new int[n];
        int[] before = new int[n];
        int length = 0;
        int length2 = 0;
        while (true) {
            length = 0;
            for (int a = 0; a < speed.length; a++) {
                if (speed[a] == 1) {
                    deleteStatue[length++] = a;
                }
            }
            if (length == 0) {
                break;
            }
            for (int a = 0; a < length; a++) {
                for (int b = 0; b < edges.length; b++) {
                    if (edges[b][0] == deleteStatue[a] && speed[edges[b][1]] != 0) {
                        speed[edges[b][1]]--;
                    } else if (edges[b][1] == deleteStatue[a] && speed[edges[b][0]] != 0) {
                        speed[edges[b][0]]--;
                    }
                }
                speed[deleteStatue[a]] = 0;
            }
            for (int a = 0; a < length; a++) {
                before[a] = deleteStatue[a];
            }
            length2= length;
        }
        List<Integer> ans = new ArrayList<>();
        for (int a = 0; a < length2; a++) {
            ans.add(before[a]);
        }
        return ans;
    }
}
