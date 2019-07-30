package kyssion.leetcode.num351_400;

public class code371_两整数之和 {

    /**
     * 二进制玄学解法
     * @param a
     * @param b
     * @return
     */
    public int getSum(int a, int b) {
        return b == 0 ? a : getSum(a ^ b, (a & b) << 1);
    }

    public int getSum2(int a, int b) {
        while(b != 0 ) {
            int sum = a ^ b;
            int carry = (a & b) << 1;
            a = sum;
            b = carry;
        }
        return a;
    }
}
