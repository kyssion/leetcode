package kyssion.leetcode.num351_400;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class code368_最大除整整数集合 {

    public static void main(String[] args) {
        List<Integer>list = new code368_最大除整整数集合().largestDivisibleSubset(
                new int[]{

                }
        );
    }

    /**
     * 速度比较慢
     * @param nums
     * @return
     */
    public List<Integer> largestDivisibleSubset(int[] nums) {
        if(nums.length==0){
            return new ArrayList<>();
        }
        Arrays.sort(nums);
        int[][] dpMax = new int[nums.length][2];
        int max = 0;
        for (int a = 0; a < nums.length; a++) {
            for (int b = a; b >= 0; b--) {
                if (b == a) {
                    dpMax[a][0] = 1;
                    dpMax[a][1] = a;
                } else {
                    if (nums[a] % nums[b] == 0 && dpMax[b][0] + 1 > dpMax[a][0]) {
                        dpMax[a][0] = dpMax[b][0] + 1;
                        dpMax[a][1] = b;
                    }
                }
            }
            if (dpMax[max][0] < dpMax[a][0]) {
                max = a;
            }
        }
        List<Integer> list = new ArrayList<>();
        while (max != dpMax[max][1]){
            list.add(nums[max]);
            max = dpMax[max][1];
        };
        list.add(nums[max]);
        int start = 0;
        int end = list.size() - 1;
        while (start < end) {
            int a = list.get(start);
            list.set(start, list.get(end));
            list.set(end, a);
            start++;
            end--;
        }
        return list;
    }

    /**
     * 用链表来进行优化
     * @param nums
     * @return
     */
    public List<Integer> largestDivisibleSubset2(int[] nums) {
        LinkedList<Integer> result = new LinkedList<Integer>();
        int len = nums.length;
        if( len == 0 ) return result;
        int[] pre = new int[len];
        int[] count = new int[len];
        int max = 0;
        int maxIndex = 0;
        Arrays.fill(pre,-1);
        Arrays.sort(nums);

        for (int i = 1; i < len; i++) {
            for (int j = i-1; j >= 0; j--)
                if (nums[i] % nums[j] == 0){
                    pre[i] = count[i] <= count[j] ? j : pre[i] ;
                    count[i] = count[i] <= count[j] ? count[j] + 1 : count[i];
                }
            if(max < count[i]+1){
                max = count[i]+1;
                maxIndex = i;
            }
        }
        int index = maxIndex;
        while(index != -1){
            result.addFirst(nums[index]);
            index = pre[index];
        }
        return result;
    }
}
