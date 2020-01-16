package leetcode.num351_400;

import java.util.PriorityQueue;

//TODO
public class code378_有序矩阵中第K小的元素 {

    public static void main(String[] args) {
        System.out.println(new code378_有序矩阵中第K小的元素().kthSmallest3(
                new int[][] {
                        {0, 1,1},
                        {1, 1,1},
                        {1, 1,2}
                }, 2
        ));
    }


    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        for (int a = 0; a < matrix.length; a++) {
            for (int b = 0; b < matrix[a].length; b++) {
                priorityQueue.add(matrix[a][b]);
            }
        }
        int a = 0;
        int ans = 0;
        while (a < k && !priorityQueue.isEmpty()) {
            ans = priorityQueue.poll();
            a++;
        }
        return ans;
    }

    public int kthSmallest2(int[][] matrix, int k) {
        int L = matrix.length;
        int R = matrix[0].length;
        int startL = k / R;
        int[] Rlength = new int[matrix.length];
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((o1, o2) -> matrix[o2][Rlength[o2] - 1] - matrix[o1][Rlength[o1] - 1]);
        for (int a = 0; a < startL; a++) {
            Rlength[a] = R;
            priorityQueue.add(a);
        }
        Rlength[startL] = k - startL * R;
        priorityQueue.add(startL);

        for (int a = startL; a < L; a++) {
            int nextStart = a == startL ? k - startL * R : 0;
            while (nextStart < R) {
                int maxR = priorityQueue.peek();
                if (maxR == a) {
                    break;
                }
                int now = matrix[a][nextStart];
                int maxItem = matrix[maxR][Rlength[maxR] - 1];
                if (now > maxItem) {
                    break;
                } else {
                    Rlength[maxR]--;
                    priorityQueue.poll();
                    priorityQueue.add(maxR);
                    priorityQueue.remove(a);
                    Rlength[a]++;
                    priorityQueue.add(a);
                }
            }
        }
        return priorityQueue.peek();
    }

    private void rebuild(int[] maxData, int length) {

    }

    //////

    /**
     * 竟然还能这么做 , 思路真的好经典, 二分的核心思想就是任何东西都是可分的
     * 想法  每一行 ,  每一列 ,  任意一个条件
     * @param matrix
     * @param k
     * @return
     */
    public int kthSmallest3(int[][] matrix, int k) {
        int row = matrix.length;
        int col = matrix[0].length;
        int left = matrix[0][0];
        int right = matrix[row - 1][col - 1];
        while (left < right) {
            // 每次循环都保证第K小的数在start~end之间，当start==end，第k小的数就是start
            int mid = (left + right) / 2;
            // 找二维矩阵中<=mid的元素总个数
            int count = findNotBiggerThanMid(matrix, mid, row, col);
            if (count < k) {
                // 第k小的数在右半部分，且不包含mid
                left = mid + 1;
            } else {
                // 第k小的数在左半部分，可能包含mid
                right = mid;
            }
        }
        return right;
    }

    private int findNotBiggerThanMid(int[][] matrix, int mid, int row, int col) {
        // 以列为单位找，找到每一列最后一个<=mid的数即知道每一列有多少个数<=mid
        int i = row - 1;
        int j = 0;
        int count = 0;
        while (i >= 0 && j < col) {
            if (matrix[i][j] <= mid) {
                // 第j列有i+1个元素<=mid
                count += i + 1;
                j++;
            } else {
                // 第j列目前的数大于mid，需要继续在当前列往上找
                i--;
            }
        }
        return count;
    }
}
