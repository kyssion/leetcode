package kyssion.leetcode.num1_50;

/**
 * 给定两个整数，被除数 dividend 和除数 divisor。将两数相除，要求不使用乘法、除法和 mod 运算符。
 * <p>
 * 返回被除数 dividend 除以除数 divisor 得到的商。
 * <p>
 * 示例 1:
 * <p>
 * 输入: dividend = 10, divisor = 3
 * 输出: 3
 * 示例 2:
 * <p>
 * 输入: dividend = 7, divisor = -3
 * 输出: -2
 * 说明:
 * <p>
 * 被除数和除数均为 32 位有符号整数。
 * 除数不为 0。
 * 假设我们的环境只能存储 32 位有符号整数，其数值范围是 [−231,  231 − 1]。本题中，如果除法结果溢出，则返回 231 − 1。
 */
public class code29_两数相除 {

    public int divide(int dividend, int divisor) {
        long a = (long) dividend / (long) divisor;
        if (a > 2147483647) {
            return 2147483647;
        } else if (a <= -2147483648) {
            return -2147483648;
        } else {
            return (int) a;
        }
    }

    /**
     * 用到的位运算,今晚研究一下
     * @param dividend
     * @param divisor
     * @return
     */
    public int divide2(int dividend, int divisor) {
        if (divisor == 0 || (dividend == Integer.MIN_VALUE && divisor == -1)) {
            return Integer.MAX_VALUE;
        }
        int sign = (dividend < 0) ^ (divisor < 0) ? -1 : 1;
        long divid = Math.abs((long) dividend);
        long divis = Math.abs((long) divisor);
        long res = 0;
        if (divis == 1) {
            return sign == 1 ? (int) divid : (int) -divid;
        }
        while (divid >= divis) {
            long t = divis, p = 1;
            while (divid >= (t << 1)) {
                t = t << 1;
                p = p << 1;
            }
            res += p;
            divid -= t;
        }
        return sign == 1 ? (int) res : (int) -res;
    }

}
