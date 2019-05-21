package kyssion.leetcode.num1_50;

/**
 * 给定一个排序数组和一个目标值，在数组中找到目标值，并返回其索引。如果目标值不存在于数组中，返回它将会被按顺序插入的位置。
 * <p>
 * 你可以假设数组中无重复元素。
 * <p>
 * 示例 1:
 * <p>
 * 输入: [1,3,5,6], 5
 * 输出: 2
 * 示例 2:
 * <p>
 * 输入: [1,3,5,6], 2
 * 输出: 1
 * 示例 3:
 * <p>
 * 输入: [1,3,5,6], 7
 * 输出: 4
 * 示例 4:
 * <p>
 * 输入: [1,3,5,6], 0
 * 输出: 0
 */
public class code35_搜索插入位置 {
    public static void main(String[] args) {

    }

    /**
     * 高级写法,二分查找优化,使用渐进的方式获得响应的left和right的值
     * @param nums
     * @param target
     * @return
     */
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        int midle;
        boolean change;
        while (true) {
            midle = (left + right) >> 1;
            if (nums[midle] == target) {
                return midle;
            } else if (nums[midle] > target) {
                right = midle - 1;
                if (left > right) {
                    return left;
                }
            } else {
                left = midle + 1;
                if (left > right) {
                    return right+1;
                }
            }
        }
    }
}
