package kyssion.leetcode.num351_400;

/**
 *
 */
public class code372_超级次方 {

    // 递归公式解 (a*b)%c = ((a%c) * (b%c)) %c
    public int SuperPow(int a, int[] b) {
        a = a % 1337;
        int result = Fun(a, b, b.length);
        return result;
    }

    public int Fun(int a, int[] b, int len) {
        int res = 1;
        if (len > 1) {
            int pre = Fun(a, b, len - 1);
            for (int i = 0; i < 10; i++) {
                res = res * pre;
                res = res % 1337;
            }
        }
        int rest = 1;
        int count = b[len - 1];
        for (int i = 0; i < count; i++) {
            rest = rest * a;
            rest = rest % 1337;
        }
        res = res * rest;
        res = res % 1337;
        return res;
    }

    //模运算公式 (a + b) % p = (a % p + b % p) % p (a - b) % p = (a % p - b % p) % p (a * b) % p = (a % p * b % p) % p a ^ b % p = ((a % p)^b) % p
    public int superPow(int a, int[] b) {
        int time = 0;
        int sum = 1;
        for (int i = 0; i < b.length; i++) {
            time = time * 10 + b[i];
            time %= 1140;
        }
        a %= 1337;
        for (int i = 0; i < time; i++) {
            sum = (sum * a) % 1337;
        }
        return sum;
    }
}
