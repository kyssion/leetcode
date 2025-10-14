package data.code2025_10_14;

import leetcode.util.BuildUtil;
import leetcode.util.ListNode;

import java.util.List;

public class code3349_检测相邻递增子数组1 {
    public static void main(String[] args) {
        System.out.println(new code3349_检测相邻递增子数组1().hasIncreasingSubarrays(
                BuildUtil.createIntegerList(
                        new int[]{
                                2,5,7,8,9,2,3,4,3,1
                        }
                ),3
        ));
    }
    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        Integer[] arr = nums.toArray(new Integer[0]);
        for (int a = 0,before=Integer.MIN_VALUE; a < nums.size(); a++){
            if(arr[a]>before){
                before = arr[a];
                arr[a] = a==0?1:arr[a-1]+1;
            }else{
                before = arr[a];
                arr[a] = 1;
            }

        }
        return false;
    }

}
