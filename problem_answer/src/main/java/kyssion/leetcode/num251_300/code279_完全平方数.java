package kyssion.leetcode.num251_300;

public class code279_完全平方数 {

    public static void main(String[] args) {
        System.out.println(new code279_完全平方数().numSquares(123543));
    }


    /**
     * 思路一 没有通过
     * <p>
     * speedx = 1*z^2+f(n-z^2)||2*z^2+f(n-2*z^2)||3^z+f(n-3^z^2)
     *
     * @param n
     * @return
     */
    public int numSquares(int n) {
        return Math.min(numSquares1(n), numSquares2(n));
    }

    public int numSquares1(int n) {
        if (n < 4) {
            return n;
        }
        int[] item = new int[1000];
        item[0] = n;
        int start = 0;
        int speedIndex = 1;
        int speed = 0;
        while (true) {
            speed++;
            int speedIndex2 = speedIndex;
            while (start < speedIndex) {
                int a = item[start];
                if (a < 4) {
                    item[speedIndex2++] = a - 1;
                } else {
                    int a1 = (int) Math.floor(Math.sqrt(a));
                    if (a1 * a1 == a) {
                        return speed;
                    } else {
                        item[speedIndex2++] = a - a1 * a1;
                    }
                    int a2 = (int) Math.floor(Math.sqrt(a / 2));
                    if (a2 * a2 * 2 == a) {
                        return speed + 1;
                    } else {
                        item[speedIndex2++] = a - a2 * a2;
                    }
                    int a3 = (int) Math.floor(Math.sqrt(a / 3));
                    if (a3 * a3 * 3 == a) {
                        return speed + 2;
                    } else {
                        item[speedIndex2++] = a - a3 * a3;
                    }
                }
                start++;
            }
            speedIndex = speedIndex2;
        }
    }

    public int numSquares2(int n) {
        if (n < 4) {
            return n;
        }
        int[] item = new int[1000];
        item[0] = n;
        int start = 0;
        int speedIndex = 1;
        int speed = 0;
        while (true) {
            speed++;
            int speedIndex2 = speedIndex;
            while (start < speedIndex) {
                int a = item[start];
                int qa = (int) Math.floor(Math.sqrt(a));
                int ma = qa * qa;
                if (ma == a) {
                    return speed;
                } else if (a < 4) {
                    item[speedIndex2++] = a - 1;
                } else {
                    item[speedIndex2++] = a - ma;
                    if (qa - 1 > 0) {
                        item[speedIndex2++] = a - (qa - 1) * (qa - 1);
                    }
                    if (qa - 2 > 0) {
                        item[speedIndex2++] = a - (qa - 2) * (qa - 2);

                    }
                    if (qa - 3 > 0) {
                        item[speedIndex2++] = a - (qa - 3) * (qa - 3);
                    }
                }
                start++;
            }
            speedIndex = speedIndex2;
        }
    }


    /**
     * 这个是数论的四平方和定理
     * 头大， 我们找到是4 是一个非常特殊的点，就是我之前的写法
     * <p>
     * 四平方和定理：
     * <p>
     * Lagrange 四平方定理： 任何一个正整数都可以表示成不超过四个整数的平方之和。（万能的拉格朗日Orz）
     * <p>
     * 即：结果只有1,2,3,4，四种可能。
     * <p>
     * 也就是说我们可以先判断这个数是否满足，如果是，那就ans=4；
     *
     * @param n
     * @return
     */
    public int numSquares6(int n) {
        if (n < 2) return 1;
        while (n % 4 == 0) n /= 4;
        if (n % 8 == 7) return 4;

        //for 循环遍历判断 两个数和一个数的情况
        for (int a = 0; a * a <= n; a++) {
            int sq = a*a;
            int b = (int) Math.sqrt(n - sq);
            if (b * b + sq == n) {
                return a > 0 && b > 0 ? 2 : 1;
            }
        }

        return 3;
    }

    public int numSquares5(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int min = Integer.MAX_VALUE;
            for (int j = 1; j * j <= i; j++) {
                min = Math.min(min, dp[i - j * j]);
            }
            dp[i] = min + 1;
        }
        return dp[n];
    }
}
