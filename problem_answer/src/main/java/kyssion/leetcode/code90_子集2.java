package kyssion.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class code90_子集2 {
    public static void main(String[] args) {
        new code90_子集2().subsetsWithDup(
                new int[]{1,2,2}
        );
    }

    /**
     * sort + 循环遍历
     *
     * @param nums
     * @return
     */
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> listList = new ArrayList<>();
        if (nums.length <= 0) {
            return listList;
        }
        Arrays.sort(nums);
        listList.add(new ArrayList<>());
        int before = 0;
        for (int a = 0; a < nums.length; a++) {
            if (a == 0 || nums[a] == nums[a - 1]) {
                addAll(listList, before, nums[a]);
                before++;
            } else {
                before = listList.size();
                addAll(listList, 0, nums[a]);
            }
        }
        return listList;
    }

    private void addAll(List<List<Integer>> lists, int start, int num) {
        int length = lists.size();
        for (int a = start; a < length; a++) {
            List<Integer> item = new ArrayList<>(lists.get(a));
            item.add(num);
            lists.add(item);
        }
    }
}
