package leetcode.num300_350;

import java.util.ArrayList;
import java.util.List;

/**
 * 类似 逆序对这道经典的题目  用的归并排序
 */
public class code315_计算右侧小于当前元素的个数 {

    public static void main(String[] args) {
        System.out.println(new code315_计算右侧小于当前元素的个数().countSmaller(new int[] {
                        5, 2, 6, 1
                }
        ));
        //2 5 1 6
        //
    }

    int[] ans;
    int[] ways;

    public List<Integer> countSmaller(int[] nums) {
        ans = new int[nums.length];
        ways = new int[nums.length];
        for (int a = 0; a < ways.length; a++) {
            ways[a] = a;
        }
        countsamller(nums, 0, nums.length - 1);
        List<Integer> item = new ArrayList<>();
        for (int a : ans) {
            item.add(a);
        }
        return item;
    }

    private void countsamller(int[] nums, int start, int end) {
        if (start >= end) {
            return;
        }
        int midle = (start + end) >> 1;
        countsamller(nums, start, midle);
        countsamller(nums, midle + 1, end);
        int left = start;
        int right = midle + 1;
        int[] newCole = new int[end - start + 1];
        int[] newWay = new int[end - start + 1];
        int index = 0;
        while (left <= midle && right <= end) {
            if (nums[left] > nums[right]) {
                ans[ways[left]] += end - right + 1;
                newCole[index] = nums[left];
                newWay[index] = ways[left];
                index++;
                left++;
            } else {
                newCole[index] = nums[right];
                newWay[index] = ways[right];
                right++;
                index++;
            }
        }
        while (left <= midle) {
            newCole[index] = nums[left];
            newWay[index] = ways[left];
            left++;
            index++;
        }
        while (right <= end) {
            newCole[index] = nums[right];
            newWay[index] = ways[right];
            index++;
            right++;
        }
        index = 0;
        while (start <= end) {
            nums[start] = newCole[index];
            ways[start] = newWay[index];
            start++;
            index++;
        }
    }
}
