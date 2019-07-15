package kyssion.leetcode.num251_300;

public class code287_寻找重复数字 {
    public static void main(String[] args) {
        System.out.println(new code287_寻找重复数字().findDuplicate(
                new int[]{
                        1, 4, 4, 2, 4
                }
        ));
    }

    /**
     * 二分查找缩短区间就行 ,, 这儿思路很独特
     * ps 没过以后修改
     *
     * @param nums
     * @return
     */
    public int findDuplicate(int[] nums) {
        int start = 1;
        int end = nums.length;
        while (start < end) {
            if (start == end - 1) {
                break;
            }
            int midle = (start + end) >> 1;
            int num = 0;
            for (int a = 0; a < nums.length; a++) {
                if (nums[a] >= start && nums[a] <= midle) {
                    num++;
                }
            }
            if (num >= midle - start + 1) {
                start = midle + 1;
            } else {
                end = midle;
            }
        }
        if (start == end - 1) {
            for (int a = 0, b = 0; a < nums.length; a++) {
                if (nums[a] == start) {
                    b++;
                }
                if (b >= 2) {
                    return start;
                }
            }
        }
        return end;
    }
}
