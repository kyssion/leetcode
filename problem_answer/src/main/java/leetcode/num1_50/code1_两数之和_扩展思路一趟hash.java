package leetcode.num1_50;


import leetcode.util.ShowUtil;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定一个整数数组 nums 和一个目标值 target，请你在该数组中找出和为目标值的那 两个 整数，并返回他们的数组下标。
 * <p>
 * 你可以假设每种输入只会对应一个答案。但是，你不能重复利用这个数组中同样的元素。
 * <p>
 * 示例:
 * <p>
 * 给定 nums = [2, 7, 11, 15], target = 9
 * <p>
 * 因为 nums[0] + nums[1] = 2 + 7 = 9
 * 所以返回 [0, 1]
 * <p>
 * 思路很简单 指定的值为X 一个数为a 那么 我们需要的数 肯定就是X-a 考虑到数组的遍历结构,我们只需要使用map记录是否出现过x-a就行了
 */

//TODO 在数组情况下 缓存数据格式
public class code1_两数之和_扩展思路一趟hash {

    public static void main(String[] args) {
        int[] sss = new code1_两数之和_扩展思路一趟hash().twoSum3(new int[]{1, 4, 1, 4}, 5);
        ShowUtil.showArr(sss);
    }

    /**
     * 解法1 很简单,双层循环解决
     *
     * @param nums
     * @param target
     * @return
     */
    public int[] twoSum1(int[] nums, int target) {
        for (int a = 0; a < nums.length; a++) {
            for (int b = 0; b < nums.length; b++) {
                if (b == a) {
                    continue;
                }
                if (nums[a] + nums[b] == target) {
                    return new int[]{a, b};
                }
            }
        }
        return new int[]{};
    }

    /**
     * 解法2 使用hashmap优化性能 这里注意可能和第一感觉不一样 因为数组从前遍历的所以
     * 可以直接使用数组的下标来去重(题目中有限制,不能同一个数字)---
     * !!!!之所以能进行去重
     * 是因为我们现在的数据是从前向后进行遍历的
     *
     * @param nums
     * @param target
     * @return
     */
    public int[] twoSum2(int[] nums, int target) {
        HashMap<Integer, Integer> hashMap = new HashMap<>();

        for (int a = 0; a < nums.length; a++) {
            hashMap.put(nums[a], a);
        }
        int[] need = new int[2];
        for (int a = 0; a < nums.length; a++) {
            int end = target - nums[a];
            if (hashMap.get(end) != null && hashMap.get(end) > a) {
                need[0] = a;
                need[1] = hashMap.get(end);
                return need;
            }
        }
        return need;
    }


    /**
     * 一遍hash算法配合
     * --使用的先生成hash然后进行优化其实一遍就可以   还是利用了先后的顺序来进行了优化
     * &
     */

    public int[] twoSum3(int[] nums, int target) {
        //其实使用set也可以实现的
        //map的key是结果, value是当前的值
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int a = 0; a < nums.length; a++) {
            if (map.containsKey(nums[a])) {
                return new int[]{map.get(nums[a]), a};
            } else {
                int index = target - nums[a];
                map.put(index, a);
            }
        }
        throw new IllegalArgumentException("No two sum solution");
    }

    /**
     * todo hash 的key 可以支持的方法
     *
     * @param nums
     * @param target
     * @return
     */
    public int[] twoSumV1(int[] nums, int target) {
        Map<Integer, Integer> mapItem = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (mapItem.containsKey(target - nums[i])) {
                return new int[]{
                        mapItem.get(target - nums[i]), i
                };
            }
            mapItem.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }

    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> toNum = new HashMap<>();
        for (int a = 0; a < nums.length; a++) {
            if (toNum.containsKey(target - nums[a])) {
                return new int[]{
                        toNum.get(target - nums[a]), a
                };
            }
            toNum.put(nums[a], a);
        }
        return null;
    }

}
