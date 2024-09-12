package leetcode_new;

import leetcode.util.ShowUtil;

import java.util.Arrays;

public class code2576_求出最多标记下标 {
    public static void main(String[] args) {
        System.out.println(new code2576_求出最多标记下标().maxNumOfMarkedIndices(new int[]{5,43,3,100,4,5,6,76}));
    }
    // [3,5,2,4,3,2,3,4,5,6,87,6,5,4,3,4,5,7,5,4,34,3,4,5,6,5,43,3,100,4,5,6,76]
    // [5,7,5,4,34,3,4,5,6,5,43,3,100,4,5,6,76]
    // [5,43,3,100,4,5,6,76]
    // [[3, 4, 5, 5, 6, 31, 76, 100]]
    // [2,4,5,9]
    // todo 注意要从 1/2 处开始
    // 想到一个算法cha
    public int maxNumOfMarkedIndices(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        boolean[] isFind = new boolean[nums.length];
        for (int right=nums.length/2, left =0; right < nums.length && left<nums.length;right++) {
            if (nums[right]>=nums[left]*2) {
                ans+=2;
                isFind[right] = true;
                left++;
                while(left<nums.length && isFind[left]){
                    left++;
                }
            }
        }
        return ans;
    }

    // 还能优化 , 如果从1/2 开始来算的话.
    public int maxNumOfMarkedIndices2(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int i = 0 ;
        for (int j = (n + 1 ) / 2  ; j < n ;j++) {
            if (nums[i] * 2  <= nums[j]) {
                i++;
            }
        }
        return i * 2 ;
    }

    // todo 这里其实有动态规划的解法的, 但是暂时不考虑了
}
