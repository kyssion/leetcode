package leetcode;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class code3489_零数组变换4 {
    public static void main(String[] args) {
        System.out.println(new code3489_零数组变换4().minZeroArray(
                new int[]{
                        2,0,2
                },
                new int[][]{
                        {0,2,1},
                        {0,2,1},
                        {1,1,3}
                }
        ));
    }
    public int minZeroArray(int[] nums, int[][] queries) {
        PriorityQueue<int[]> queue = new PriorityQueue<>((a,b)->a[1]-b[1]);
        int index = 0;
        for(int a=0;a<nums.length;a++){
            while(!queue.isEmpty()&&queue.peek()[1]<a){
                queue.poll();
            }
            while(index<queries.length&&queries[index][0]<=a&& !check(queue,nums[a])){
                queue.add(queries[index]);
                index++;
            }
        }
        return index;
    }

    private boolean check(PriorityQueue<int[]> queue, int num) {
        if(num==0){
            return true;
        }
        Set<Integer> ans = new HashSet<>();
        for (int[] i :queue) {
            Set<Integer> temp = new HashSet<>();
            for(int item : ans){
                int value = item+i[2];
                if(value==num){
                    return true;
                }
                temp.add(value);
            }
            temp.add(i[2]);
            ans = temp;
        }
        return false;
    }
}
