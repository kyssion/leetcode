package kyssion.leetcode.code351_400;

public class code357_计算各个数字位置不同的个数 {
    public static void main(String[] args) {
        System.out.println(new code357_计算各个数字位置不同的个数().countNumbersWithUniqueDigits(
                3
        ));
    }
    public int countNumbersWithUniqueDigits(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int a = 1; a <= n; a++) {
            int speed = 9;
            int item = 9;
            int index = a;
            while (index > 1) {
                item = item * (speed--);
                index--;
            }
            dp[a] += item+dp[a-1];
        }
        return dp[n];
    }
}
