package kyssion.leetcode.num51_100;

public class code97_交错字符串 {

    public static void main(String[] args) {
        System.out.println(new code97_交错字符串()
                .isInterleave("a", "b", "aba"));
    }

    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.equals("") || s2.equals("")) {
            return s3.equals(s1) || s3.equals(s2);
        }

        if (s3.length() != s1.length() + s2.length()) {
            return false;
        }

        boolean[][] dp = new boolean[s1.length() + 1][s2.length() + 1];
        char[] chars1 = s1.toCharArray();
        char[] chars2 = s2.toCharArray();
        char[] chars3 = s3.toCharArray();
        ansOne(1, chars1, 0, chars2, 1, chars3, dp);
        ansTwo(0, chars1, 1, chars2, 1, chars3, dp);
        return dp[chars1.length][chars2.length];
    }

    private void ansOne(int i, char[] chars1, int j, char[] chars2, int p, char[] chars3, boolean[][] dp) {
        if (i <= chars1.length && p <= chars3.length && chars1[i - 1] == chars3[p - 1]) {
            dp[i][j] = true;
            ansOne(i + 1, chars1, j, chars2, p + 1, chars3, dp);
            ansTwo(i, chars1, j + 1, chars2, p + 1, chars3, dp);
        }
    }

    private void ansTwo(int i, char[] chars1, int j, char[] chars2, int p, char[] chars3, boolean[][] dp) {
        if (j <= chars2.length && p <= chars3.length && chars2[j - 1] == chars3[p - 1]) {
            dp[i][j] = true;
            ansOne(i + 1, chars1, j, chars2, p + 1, chars3, dp);
            ansTwo(i, chars1, j + 1, chars2, p + 1, chars3, dp);
        }
    }

}
