package leetcode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class code3362_零数组变换3 {
    public static void main(String[] args) {
//        System.out.println( new code3362_零数组变换3().maxRemoval(
//                new int[]{
//                        1,1,1,1
//                },
//                new int[][]{
//                        {1,3},
//                        {0,2},
//                        {1,3},
//                        {1,2}
//                }
//        ));
//        System.out.println(new code3362_零数组变换3().maxRemoval(
//                new int[]{
//                        0,0,0,1,1,0
//                },
//                new int[][]{
//                        {0,2},
//                        {3,4},
//                        {2,3}
//                }
//        ));
        System.out.println(new code3362_零数组变换3().maxRemoval(
                new int[]{
                        0,3,2
                },
                new int[][]{
                        {2,2},
                        {1,1},
                        {0,2},
                        {1,1},
                        {0,2}
                }
        ));
    }
    public int maxRemoval(int[] nums, int[][] queries) {
        int[] step = new int[nums.length+1];
        Arrays.sort(queries, Comparator.comparingInt(a -> a[0]));
        PriorityQueue<int[]> studentQueue = new PriorityQueue<>(queries.length,(a,b)-> b[1]-a[1]);
        int index = 0;
        int useNum = 0;
        for (int a=0, p=0;a<nums.length;a++){
            p = p+step[a];
            if(nums[a]<=p){
                continue;
            }
            while(index<queries.length&& queries[index][0]<=a){
                studentQueue.add(queries[index]);
                index++;
            }
            while(!studentQueue.isEmpty() && nums[a]>p){
                int[] item = studentQueue.poll();
                int left = item[0];
                int right = item[1];
                if(a>=left && a<=right){
                    p++;
                    step[left]++;
                    step[right+1]--;
                    useNum++;
                }
            }
            if(nums[a]>p){
                return -1;
            }
        }
        return queries.length-useNum;
    }
}
