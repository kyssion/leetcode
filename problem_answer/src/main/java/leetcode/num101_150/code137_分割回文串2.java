package leetcode.num101_150;

import java.util.Arrays;

/**
 * 总结 对代码流程的优化 ,  其实有的时候不单单是思路的优化 , 而是代码运行过程中的一些过程点其实没有必要像算法思维那样直接
 */
public class code137_分割回文串2 {

    /**
     * 这样的话，用 dp[i] 表示字符串 s[0,i]，也就是从开头到 i 的字符串的最小切割次数。
     *
     * 求 dp[i] 的话，假设 s[j,i] 是回文串。
     *
     * 那么 dp[i] = Min(min,dp[j - 1]).
     *
     * 然后考虑所有的 j，也就是 j = i, j = i - 1, j = i - 2, j = i - 3.... ，其中 j < i ，找出最小的即可。
     *
     * 之前代码用过 dp 变量了，所以用 min 变量表示上边的 dp。
     *
     * 作者：windliang
     * 链接：https://leetcode-cn.com/problems/palindrome-partitioning-ii/solution/xiang-xi-tong-su-de-si-lu-fen-xi-duo-jie-fa-by-3-8/
     * 来源：力扣（LeetCode）
     * 著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。
     * @param s
     * @return
     */
    public int minCut3(String s) {
        boolean[][] dp = new boolean[s.length()][s.length()];
        int length = s.length();
        for (int len = 1; len <= length; len++) {
            for (int i = 0; i <= s.length() - len; i++) {
                int j = i + len - 1;
                dp[i][j] = s.charAt(i) == s.charAt(j) && (len < 3 || dp[i + 1][j - 1]);
            }
        }
        int[] min = new int[s.length()];
        min[0] = 0;
        for (int i = 1; i < s.length(); i++) {
            int temp = Integer.MAX_VALUE; //找出最小的
            for (int j = 0; j <= i; j++) {
                if (dp[j][i]) {
                    //从开头就匹配，不需要切割
                    if (j == 0) {
                        temp = 0;
                        break;
                        //正常的情况
                    } else {
                        temp = Math.min(temp, min[j - 1] + 1);
                    }
                }
            }
            min[i] = temp;

        }
        return min[s.length() - 1];
    }

    /**
     * 同样也是动态规划的思路，用 dp[i] 表示字符串 s[0,i]，也就是从开头到 i 的字符串的最小切割次数。相比于之前更新 dp 的方式，这里的话把之前存储每个子串是否是回文串的空间省去了。
     *
     * 基本思想就是遍历每个字符，以当前字符为中心向两边扩展，判断扩展出来的是否回文串，比如下边的例子。
     *
     * 0 1 2 3 4 5 6
     * c f d a d f e
     *       ^
     *       c
     * 现在以 a 为中心向两边扩展，此时第 2 个和第 4 个字符相等，我们就可以更新
     * dp[4] = Min(dp[4],dp[1] + 1);
     * 也就是在当前回文串前边切一刀
     *
     * 然后以 a 为中心继续向两边扩展，此时第 1 个和第 5 个字符相等，我们就可以更新
     * dp[5] = Min(dp[5],dp[0] + 1);
     * 也就是在当前回文串前边切一刀
     *
     * 然后继续扩展，直到当前不再是回文串，把中心往后移动，考虑以 d 为中心，继续更新 dp
     * 当然上边是回文串为奇数的情况，我们还需要考虑以当前字符为中心的偶数的情况，是一样的道理。
     *
     * 作者：windliang
     * 链接：https://leetcode-cn.com/problems/palindrome-partitioning-ii/solution/xiang-xi-tong-su-de-si-lu-fen-xi-duo-jie-fa-by-3-8/
     * 来源：力扣（LeetCode）
     * 著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。
     * @param s
     * @return
     */
    public int minCut(String s) {
        int[] dp = new int[s.length()];
        int n = s.length();
        //假设没有任何的回文串，初始化 dp
        for (int i = 0; i < n; i++) {
            dp[i] = i;
        }

        // 考虑每个中心
        for (int i = 0; i < s.length(); i++) {
            // j 表示某一个方向扩展的个数
            int j = 0;
            // 考虑奇数的情况
            while (true) {
                if (i - j < 0 || i + j > n - 1) {
                    break;
                }
                if (s.charAt(i - j) == s.charAt(i + j)) {
                    if (i - j == 0) {
                        dp[i + j] = 0;
                    } else {
                        dp[i + j] = Math.min(dp[i + j], dp[i - j - 1] + 1);
                    }

                } else {
                    break;
                }
                j++;
            }

            // j 表示某一个方向扩展的个数
            j = 1;
            // 考虑偶数的情况
            while (true) {
                if (i - j + 1 < 0 || i + j > n - 1) {
                    break;
                }
                if (s.charAt(i - j + 1) == s.charAt(i + j)) {
                    if (i - j + 1 == 0) {
                        dp[i + j] = 0;
                    } else {
                        dp[i + j] = Math.min(dp[i + j], dp[i - j + 1 - 1] + 1);
                    }

                } else {
                    break;
                }
                j++;
            }

        }
        return dp[n - 1];
    }

    public int minCut2(String s) {
        if(s == null || s.length() <= 1)
            return 0;
        int len = s.length();
        int dp[] = new int[len];
        Arrays.fill(dp, len-1);
        for(int i = 0; i < len; i++){
            // 注意偶数长度与奇数长度回文串的特点
            mincutHelper(s , i , i , dp);  // 奇数回文串以1个字符为中心
            mincutHelper(s, i , i+1 , dp); // 偶数回文串以2个字符为中心
        }
        return dp[len-1];
    }
    private void mincutHelper(String s, int i, int j, int[] dp){
        int len = s.length();
        while(i >= 0 && j < len && s.charAt(i) == s.charAt(j)){
            dp[j] = Math.min(dp[j] , (i==0?-1:dp[i-1])+1);
            i--;
            j++;
        }
    }
}
