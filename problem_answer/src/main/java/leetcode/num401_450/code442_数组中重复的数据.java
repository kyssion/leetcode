package leetcode.num401_450;

import java.util.ArrayList;
import java.util.List;

public class code442_数组中重复的数据 {

    public static void main(String[] args) {
        new code442_数组中重复的数据().findDuplicates(
                new int[]{

                }
        );
    }

    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int index = 0;
        while (index < nums.length) {
            int item = nums[index];
            if (item - 1 == index || item == 0) {
                index++;
            } else {
                if (nums[item - 1] == 0 || nums[item - 1] != nums[index]) {
                    exchange(nums, item - 1, index);
                } else {
                    ans.add(item);
                    nums[index]=0;
                    index++; }
            }
        }
        return ans;
    }

    private void exchange(int[] nums, int i1, int i2) {
        int a = nums[i1];
        nums[i1] = nums[i2];
        nums[i2] = a;
    }

    public List<Integer> findDuplicates2(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>();
        for (int num : nums) {
            if (nums[Math.abs(num) - 1] > 0) {
                nums[Math.abs(num) - 1] *= -1;
            } else {
                ans.add(Math.abs(num));
            }
        }
        return ans;
    }


    public List<Integer> findDuplicates3(int[] nums) {
        int len = nums.length;
        List<Integer> res = new ArrayList<>();
        // 特判
        if (len == 0) {
            return res;
        }

        for (int i = 0; i < len; i++) {
            // 1 应该在索引 0 上，2 应该在索引 1 上
            while (nums[i] != nums[nums[i] - 1]) {
                swap(nums, i, nums[i] - 1);
            }
        }

        for (int i = 0; i < len; i++) {
            if (nums[i] != i + 1) {
                res.add(nums[i]);
            }
        }
        return res;
    }


    private void swap(int[] nums, int index1, int index2) {
        nums[index1] = nums[index1] ^ nums[index2];
        nums[index2] = nums[index1] ^ nums[index2];
        nums[index1] = nums[index1] ^ nums[index2];
    }



}
