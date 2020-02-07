package leetcode.num300_350;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * 爆内存
 */
public class code310_最小高度树 {

    public static void main(String[] args) {
        System.out.println(new code310_最小高度树().findMinHeightTrees(
                6, new int[][] {{0, 3}, {1, 3}, {2, 3}, {4, 3}, {5, 4}}
        ));

        System.out.println(new code310_最小高度树().findMinHeightTrees(
                11, new int[][] {{0, 1}, {0, 2}, {2, 3}, {0, 4}, {2, 5}, {5, 6}, {3, 7}, {6, 8}, {8, 9}, {9, 10}}
        ));

        System.out.println(new code310_最小高度树().findMinHeightTrees(
                4, new int[][] {{1, 0}, {1, 2}, {1, 3}}
        ));
    }

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        int[] speed = new int[n];
        int[][] data = new int[n][n];
        int[] beforeLength = new int[n];
        List<Integer> item = new ArrayList<>();
        
        for (int a = 0; a < edges.length; a++) {
            data[edges[a][0]][beforeLength[edges[a][0]]++] = edges[a][1];
            data[edges[a][1]][beforeLength[edges[a][1]]++] = edges[a][0];
            speed[edges[a][0]] = beforeLength[edges[a][0]];
            speed[edges[a][1]] = beforeLength[edges[a][1]];

        }
        boolean[] isUse = new boolean[n];
        int[] delete = new int[n];
        int length = 0;
        List<Integer> list = new ArrayList<>();
        while (true) {
            length = 0;
            for (int a = 0; a < speed.length; a++) {
                if (speed[a] == 1 || speed[a] == 0 && !isUse[a]) {
                    delete[length++] = a;
                    isUse[a] = true;
                }
            }
            boolean findMax = false;
            for (int a = 0; a < length; a++) {
                for (int b = 0; b < beforeLength[delete[a]]; b++) {
                    if (!isUse[data[delete[a]][b]]) {
                        speed[data[delete[a]][b]]--;
                        findMax = true;
                    }
                }
                speed[delete[a]] = 0;
            }
            if (!findMax) {
                break;
            }
        }
        for (int a = 0; a < length; a++) {
            list.add(delete[a]);
        }
        return list;
    }

    private boolean[][] graph;
    private boolean[] visited;
    private int[] e;
    private Queue<Integer> queue;

    public List<Integer> findMinHeightTrees5(int n, int[][] edges) {

        graph = new boolean[n][n];

        visited = new boolean[n];
        e = new int[n];
        queue = new LinkedList<>();
        //初始化构建图
        for (int i = 0; i < edges.length; i++) {
            graph[edges[i][0]][edges[i][1]] = true;
            graph[edges[i][1]][edges[i][0]] = true;
            e[edges[i][0]]++;
            e[edges[i][1]]++;

        }
        //去除最外层的节点
        while (n > 2) {
            //遍历图,找到最外层节点
            findOuter();
            while (!queue.isEmpty()) {
                Integer v = queue.poll();
                e[v]--;
                n--;
                visited[v] = true;
                for (int i = 0; i < graph[v].length; i++) {
                    if (graph[v][i]) {
                        e[i]--;
                        graph[v][i] = false;
                        graph[i][v] = false;
                    }
                }
            }
        }
        List<Integer> rt = new ArrayList<>();
        for (int i = 0; i < visited.length; i++) {
            if (!visited[i]) {
                rt.add(i);
            }
        }
        return rt;
    }

    public void findOuter() {
        for (int i = 0; i < e.length; i++) {
            if (e[i] == 1) {
                queue.add(i);
            }
        }
    }

    public List<Integer> findMinHeightTrees2(int n, int[][] edges) {
        List<Integer> ans = new ArrayList<>();
        if (n == 1) {
            ans.add(0);
            return ans;
        }
        //每个点的度
        int[] degree = new int[n];
        //每个点的对应的连接点
        List<List<Integer>> map = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            map.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            degree[edge[0]]++;
            degree[edge[1]]++;
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            //初始化存放度为1的点
            if (degree[i] == 1) {
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            ans = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int cur = queue.poll();
                ans.add(cur);
                List<Integer> nexts = map.get(cur);
                for (Integer next : nexts) {
                    degree[next]--;
                    if (degree[next] == 1) {
                        queue.offer(next);
                    }
                }
            }
        }
        return ans;
    }

    public List<Integer> findMinHeightTrees3(int n, int[][] edges) {
        LinkedList<Integer> que = new LinkedList<>();
        if (n == 1) {
            que.add(0);
            return que;
        }

        int[] count = new int[n];
        int[] nbhs = new int[n];
        for (int[] edge : edges) {
            int s = edge[0], e = edge[1];
            count[s]++;
            count[e]++;
            nbhs[s] ^= e;
            nbhs[e] ^= s;
        }
        for (int i = 0; i < n; i++) {
            if (count[i] == 1) {
                que.offer(i);
            }
        }

        while (n > 2) {
            int size = que.size();
            n -= size;
            while (size > 0) {
                size--;
                int start = que.poll();
                int end = nbhs[start];
                nbhs[end] ^= start;
                count[end]--;
                if (count[end] == 1) {
                    que.offer(end);
                }
            }
        }
        return que;
    }

}
