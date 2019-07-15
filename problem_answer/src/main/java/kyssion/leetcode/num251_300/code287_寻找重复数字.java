package kyssion.leetcode.num251_300;

import java.util.Timer;

public class code287_寻找重复数字 {
    public static void main(String[] args) {
        System.out.println(new code287_寻找重复数字().findDuplicate(
                new int[]{
                        1,2,3,4,3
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
        return ans(nums, 1, nums.length - 1);
    }

    private int ans(int[] nums, int start, int end) {
        if (start > end) {
            return 0;
        }
        if (start == end) {
            int speed = 0;
            for (int a : nums) {
                if (a >= start && a <= end) {
                    speed++;
                }
                if (speed >= 2) {
                    return start;
                }
            }
            return 0;
        } else {
            int midle = (start + end) >> 1;
            int left = ans(nums, start, midle);
            if(left!=0){
                return left;
            }
            return ans(nums, midle + 1, end);
        }
    }

    /**
     * 快慢指针法
     * 0 1 2 3 4 5
     * 1 4 3 4 5 2
     * 这个题的思路和判断循环结开始位置的思路是一样的一开始没想到真的好失误
     * @param nums
     * @return
     */
    public int findDuplicate2(int[] nums) {
        if(nums.length <=1){
            return -1;
        }
        int slow = nums[0];
        int fast = nums[nums[0]];
        while(slow != fast){
            slow = nums[slow];
            fast = nums[nums[fast]];
        }
        slow = 0;
        while(fast != slow){
            slow = nums[slow];
            fast = nums[fast];
        }
        return fast;
    }
}
