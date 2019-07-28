package kyssion.leetcode.num300_350;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class code347_前K大元素 {

    public static void main(String[] args) {
        List<Integer> list = new code347_前K大元素().topKFrequent(
                new int[]{
                        1, 2, 3, 4, 5
                }, 3
        );
    }

    public List<Integer> topKFrequent(int[] nums, int k) {
        Queue<Integer> status = new PriorityQueue<>(k);
        for (int a = 0; a < nums.length; a++) {
            if (status.isEmpty() || a + 1 <= k) {
                status.add(nums[a]);
            }else{
                if(status.peek()<nums[a]){
                    status.poll();
                    status.add(nums[a]);
                }
            }
        }
        List<Integer> list = new ArrayList<>();
        while (!status.isEmpty()) {
            list.add(status.poll());
        }
        return list;
    }

}
