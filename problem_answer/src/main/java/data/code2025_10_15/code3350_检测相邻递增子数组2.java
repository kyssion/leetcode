package data.code2025_10_15;

import leetcode.util.BuildUtil;

import java.util.List;
import java.util.Objects;

public class code3350_检测相邻递增子数组2 {
    public static void main(String[] args) {
        System.out.println(new code3350_检测相邻递增子数组2().maxIncreasingSubarrays(
                BuildUtil.createIntegerList(
                        new int[]{
                                2,5,7,8,9,2,3,4,3,1
                        }
                )
        ));
    }
    public int maxIncreasingSubarrays(List<Integer> nums) {
        Integer[] arr = nums.toArray(new Integer[0]);
        int ans = 1;
        for (int a = 0,before=Integer.MIN_VALUE; a < nums.size(); a++){
            if(arr[a]>before){
                before = arr[a];
                arr[a] = a==0?1:arr[a-1]+1;
            }else{
                before = arr[a];
                arr[a] = 1;
            }
            ans = Math.max(ans,arr[a]/2);
            if(a-arr[a]>=0&& arr[a - arr[a]]>=arr[a]){
                ans = Math.max(ans,arr[a]);
            }
        }
        return ans;
    }
}
