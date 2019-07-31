package kyssion.leetcode.num351_400;

import java.util.*;

public class code373_查找最小K对数字 {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        // 大顶堆逆序
        Queue<int[]> maxHeap = new PriorityQueue<>(k, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return getSum(o2) - getSum(o1);
            }
        });

        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                int[] tmp = new int[]{nums1[i], nums2[j]};
                if (maxHeap.size() < k)
                    maxHeap.add(tmp);
                else {
                    if (getSum(tmp) < getSum(maxHeap.peek())) {
                        maxHeap.poll();
                        maxHeap.add(tmp);
                    }
                }
            }
        }

        List<List<Integer>> res = new LinkedList<>();
        while (!maxHeap.isEmpty()) {
            List<Integer> list = new ArrayList<>();
            int[] i = maxHeap.poll();
            list.add(i[0]);
            list.add(i[1]);
            res.add(list);
        }

        return res;
    }

    public int getSum(int[] o) {
        return o[0] + o[1];
    }

    /**
     * 反思一下,其实有的时候还是感觉不到位, 算法这个东西其实有的时候没有优化空间的,
     * 玄学的做法都是使用数学优化,快速截肢
     * 更多的时候就是减少数量级,或者去除冗余的数据
     * @param nums1
     * @param nums2
     * @param k
     * @return
     */
    public List<int[]> kSmallestPairs2(int[] nums1, int[] nums2, int k) {

        List<int[]> res = new ArrayList();
        PriorityQueue<Tuple> priorityQueue = new PriorityQueue();
        if (nums1 == null || nums1.length == 0 || nums2 == null || nums2.length == 0 || k == 0) {
            return res;
        }

        int m = nums1.length, n = nums2.length;
        for (int j = 0; j < n; j++) {
            priorityQueue.offer(new Tuple(0, j, nums1[0] + nums2[j]));
        }

        for (int i = 0; i < Math.min(k, m * n); i++) {
            Tuple t = priorityQueue.poll();
            res.add(new int[]{nums1[t.x], nums2[t.y]});
            if (t.x == m - 1) {
                continue;
            }
            priorityQueue.offer(new Tuple(t.x + 1, t.y, nums1[t.x + 1] + nums2[t.y]));
        }
        return res;

    }

    class Tuple implements Comparable<Tuple> {
        int x, y, val;

        public Tuple(int x, int y, int val) {
            this.x = x;
            this.y = y;
            this.val = val;
        }

        @Override
        public int compareTo(Tuple t) {
            return this.val - t.val;
        }
    }
}
