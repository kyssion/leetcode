package kyssion.leetcode.code351_400;

import static java.lang.Math.pow;

public class code367_完全平方数 {
    public boolean isPerfectSquare(int num) {
        int i = 1;
        long n = i * i;
        while (n <= num) {
            if (n == num)
                return true;
            else {
                i++;
                n = (long) pow(i, 2);
            }
        }
        return false;
    }

    /**
     * 二分查找法最快
     * @param m
     * @return
     */
    public boolean isPerfectSquare2(int m) {
        if (m == 0 || m == 1) return true;
        long start = 0;
        long end = m/2;
        while (start <= end) {
            if (start == end) {
                if (m == start*start) return true;
                return false;
            }
            long tmp = (start + end)/2;
            if (tmp*tmp == m) {
                return true;
            } else if (tmp*tmp < m) {
                start = tmp + 1;
            } else {
                end = tmp - 1;
            }
        }
        return false;
    }

    /**
     * 利用 1+3+5+7+9+…+(2n-1)=n^2，即完全平方数肯定是前n个连续奇数的和
     * @param num
     * @return
     */
    public boolean isPerfectSquare3(int num) {
        int i = 1;
        while (num > 0) {
            num -= i;
            i += 2;
        }
        return num == 0;
    }
}
