package kyssion.leetcode.num300_350;

/**
 * 遮体就这样了，等会学学线段树
 */
public class code307_区间检索含更新操作_X {
    class NumArray {
        int [] result;
        public NumArray(int[] nums) {
            result = new int[nums.length];
            for(int i = 0; i<nums.length; i++) {
                result[i] = nums[i];
            }
        }

        public void update(int i, int val) {
            result[i] = val;
        }

        public int sumRange(int i, int j) {
            int results = 0;
            for(int k = i; k<=j; k++) {
                results += result[k];
            }
            return results;
        }
    }
}
