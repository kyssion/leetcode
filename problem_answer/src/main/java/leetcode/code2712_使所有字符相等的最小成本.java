package leetcode;

public class code2712_使所有字符相等的最小成本 {
    public static void main(String[] args) {
        System.out.println(new code2712_使所有字符相等的最小成本().minimumCost("01"));
    }

    // 神奇算法 - 其实思维很简单, 就是简单想想,我依次要把他们变得一样 , 需要怎么做呢 ... 当然是一个一个反转啊, 反转有两种方法, 要不往前反转, 要不往后反转 . 刷题成定性思维了.
    public long minimumCostV2(String S) {
        char[] s = S.toCharArray();
        int n = s.length;
        long ans = 0;
        for (int i = 1; i < n; i++) {
            if (s[i - 1] != s[i]) {
                ans += Math.min(i, n - i);
            }
        }
        return ans;
    }

    // 动态规划
    public long minimumCost(String s) {
        long[][] left = new long[s.length()][2]; // 从左到右 0 变成0 的成本 , 1 变成1 的成本
        long a0 = 0;
        long a1 = 0;
        for (int i = 0; i < s.length(); i++) {
            if (i == 0){
                if (s.charAt(i) == '0'){
                    left[0][0] = 0;
                    left[0][1] = 1;
                }else{
                    left[0][0] = 1;
                    left[0][1] = 0;
                }
            }else{
                if (s.charAt(i) == '1'){
                    left[i][0] = i+1+left[i-1][1];
                    left[i][1] = left[i-1][1];
                }else{
                    left[i][0] = left[i-1][0];
                    left[i][1] = i+1+left[i-1][0];
                }
            }
        }
        long ans = Math.min(left[s.length()-1][0], left[s.length()-1][1]);
        for(int i = s.length() - 1; i >= 0; i--){
            if (s.charAt(i) == '0'){
                a1 = a0 + s.length()-i;
            }else{
                a0 = s.length()-i + a1;
            }
            if(i>=1){
                ans = Math.min(ans, Math.min(a1+left[i-1][1], a0+left[i-1][0]));
            }
        }

        return Math.min(ans,Math.min(a1,a0));
    }
}
