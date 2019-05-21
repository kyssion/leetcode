package kyssion.leetcode.num1_50;

/**
 * 判断一个整数是否是回文数。回文数是指正序（从左向右）和倒序（从右向左）读都是一样的整数。
 * <p>
 * 示例 1:
 * <p>
 * 输入: 121
 * 输出: true
 * 示例 2:
 * <p>
 * 输入: -121
 * 输出: false
 * 解释: 从左向右读, 为 -121 。 从右向左读, 为 121- 。因此它不是一个回文数。
 * 示例 3:
 * <p>
 * 输入: 10
 * 输出: false
 * 解释: 从右向左读, 为 01 。因此它不是一个回文数。
 */
public class code9_回文数 {

    public static void main(String[] args) {
        System.out.println(new code9_回文数().isPalindrome(123421));
    }

    /**
     * 其实这道题没有设么好说的,数字拼接和变化的方法记住就好了,有点类似7,8题
     * @param x
     * @return
     */
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        int oldItem = x;
        int newItem = 0;
        while (x != 0) {
            newItem = newItem * 10 + x % 10;
            x = x / 10;
        }
        return oldItem == newItem;
    }

}
